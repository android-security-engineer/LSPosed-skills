/*
 * This file is part of LSPosed.
 *
 * LSPosed is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LSPosed is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LSPosed.  If not, see <https://www.gnu.org/licenses/>.
 *
 * Copyright (C) 2021 - 2024 LSPosed Contributors
 */

package org.lsposed.hookbridge;

import android.os.ParcelFileDescriptor;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

import io.github.libxposed.api.XposedInterface;

/**
 * HookBridge 的运行时核心。每个被注入的目标 app 进程各持有一份单例。
 *
 * 职责:
 * - 轮询模块自己的 remote 文件 {@code commands.json}(经 daemon 的 openRemoteFile,只读、
 *   绕过 app 沙箱读取 /data/adb/lspd/modules/&lt;userId&gt;/org.lsposed.hookbridge/files/);
 * - 按命令中的 target package 过滤,只执行发给本进程的命令,并按命令 id 去重;
 * - 反射定位方法/构造器 → {@code api.hook(method, UniversalHooker.class)} 动态安装;
 * - 命中时把 args/this/result/throwable 序列化成 JSON,经 {@code Log.i("HookBridge", ...)}
 *   回传(logcat 是模块进程内唯一免权限的对外事件流)。
 */
final class HookManager {

    static final String TAG = "HookBridge";
    static final String COMMANDS_FILE = "commands.json";
    private static final long POLL_INTERVAL_MS = 800L;

    // set_return 覆盖值为 JSON null 时的哨兵(ConcurrentHashMap 不允许 null value)
    private static final Object NULL_SENTINEL = new Object();

    private static volatile HookManager INSTANCE;

    private final XposedInterface api;

    private volatile String myPackage;
    private volatile ClassLoader targetClassLoader;
    private final AtomicBoolean pollStarted = new AtomicBoolean(false);

    private final Map<String, XposedInterface.MethodUnhooker<?>> hooks = new ConcurrentHashMap<>();
    private final Map<Member, String> memberToId = new ConcurrentHashMap<>();
    private final Map<String, Object> returnOverrides = new ConcurrentHashMap<>();
    private final Set<String> executedCommandIds = ConcurrentHashMap.newKeySet();

    private HookManager(XposedInterface api) {
        this.api = api;
    }

    static void init(XposedInterface api) {
        if (INSTANCE == null) {
            INSTANCE = new HookManager(api);
        }
    }

    static HookManager get() {
        return INSTANCE;
    }

    // ---- 生命周期 -------------------------------------------------------------

    void onPackageLoaded(String packageName, ClassLoader classLoader) {
        this.myPackage = packageName;
        this.targetClassLoader = classLoader;
        Log.i(TAG, json(evt -> {
            evt.put("event", "package_loaded");
            evt.put("package", packageName);
            evt.put("ts", System.currentTimeMillis());
        }));
        startPolling();
    }

    private void startPolling() {
        if (!pollStarted.compareAndSet(false, true)) {
            return;
        }
        var t = new Thread(() -> {
            //noinspection InfiniteLoopStatement
            while (true) {
                try {
                    pollCommands();
                } catch (Throwable ignored) {
                }
                try {
                    Thread.sleep(POLL_INTERVAL_MS);
                } catch (InterruptedException e) {
                    return;
                }
            }
        }, "HookBridge-Poll");
        t.setDaemon(true);
        t.start();
    }

    // ---- 命令通道 -------------------------------------------------------------

    private void pollCommands() {
        String content = readRemoteFile(COMMANDS_FILE);
        if (content == null || content.isEmpty()) {
            return;
        }
        JSONObject root;
        try {
            root = new JSONObject(content);
        } catch (Throwable e) {
            return;
        }
        var commands = root.optJSONArray("commands");
        if (commands == null) {
            return;
        }
        for (int i = 0; i < commands.length(); i++) {
            var cmd = commands.optJSONObject(i);
            if (cmd == null) {
                continue;
            }
            String id = cmd.optString("id", null);
            if (id == null || !executedCommandIds.add(id)) {
                continue; // 无 id 或已执行过
            }
            // package 过滤:发给本进程或 "*"
            String target = cmd.optString("package", "*");
            if (!"*".equals(target) && !target.equals(myPackage)) {
                continue;
            }
            executeCommand(cmd);
        }
    }

    private void executeCommand(JSONObject cmd) {
        String op = cmd.optString("op", "");
        try {
            switch (op) {
                case "add_hook":
                    addHook(cmd.getString("class"),
                            cmd.optString("method", "<init>"),
                            toStringList(cmd.optJSONArray("params")));
                    break;
                case "remove_hook":
                    removeHook(cmd.getString("hookId"));
                    break;
                case "set_return":
                    setReturn(cmd.getString("hookId"),
                            cmd.has("value") ? cmd.get("value") : JSONObject.NULL);
                    break;
                case "clear_return":
                    returnOverrides.remove(cmd.getString("hookId"));
                    reportOk("clear_return", cmd.optString("hookId", null));
                    break;
                default:
                    reportError(op, "unknown op");
            }
        } catch (Throwable e) {
            reportError(op, String.valueOf(e));
        }
    }

    // ---- hook 安装 / 移除 -----------------------------------------------------

    private void addHook(String className, String methodName, List<String> paramTypeNames) throws Throwable {
        var cl = targetClassLoader != null ? targetClassLoader : getClass().getClassLoader();
        var clazz = Class.forName(className, false, cl);
        var paramTypes = new Class<?>[paramTypeNames.size()];
        for (int i = 0; i < paramTypeNames.size(); i++) {
            paramTypes[i] = resolveType(paramTypeNames.get(i), cl);
        }

        Executable executable;
        if ("<init>".equals(methodName)) {
            executable = clazz.getDeclaredConstructor(paramTypes);
        } else {
            executable = findMethod(clazz, methodName, paramTypes);
        }
        executable.setAccessible(true);

        String hookId = hookId(className, methodName, paramTypeNames);
        if (hooks.containsKey(hookId)) {
            reportOk("add_hook", hookId); // 幂等
            return;
        }

        XposedInterface.MethodUnhooker<?> unhooker;
        if (executable instanceof Method) {
            unhooker = api.hook((Method) executable, UniversalHooker.class);
        } else {
            unhooker = api.hook((Constructor<?>) executable, UniversalHooker.class);
        }
        hooks.put(hookId, unhooker);
        memberToId.put(executable, hookId);
        reportOk("add_hook", hookId);
    }

    private void removeHook(String hookId) {
        var unhooker = hooks.remove(hookId);
        if (unhooker != null) {
            memberToId.remove(unhooker.getOrigin());
            returnOverrides.remove(hookId);
            try {
                unhooker.unhook();
            } catch (Throwable ignored) {
            }
        }
        reportOk("remove_hook", hookId);
    }

    private void setReturn(String hookId, Object value) {
        returnOverrides.put(hookId, value == JSONObject.NULL || value == null ? NULL_SENTINEL : value);
        reportOk("set_return", hookId);
    }

    // ---- Hooker 回调(由 UniversalHooker 转发)---------------------------------

    static void onBefore(XposedInterface.BeforeHookCallback callback) {
        var self = INSTANCE;
        if (self == null) {
            return;
        }
        var member = callback.getMember();
        var hookId = self.memberToId.get(member);
        if (hookId == null) {
            return;
        }
        if (self.returnOverrides.containsKey(hookId)) {
            Object raw = self.returnOverrides.get(hookId);
            Object coerced = coerce(raw == NULL_SENTINEL ? null : raw, returnTypeOf(member));
            callback.returnAndSkip(coerced);
        }
    }

    static void onAfter(XposedInterface.AfterHookCallback callback) {
        var self = INSTANCE;
        if (self == null) {
            return;
        }
        var member = callback.getMember();
        var hookId = self.memberToId.get(member);
        if (hookId == null) {
            return;
        }
        String line = self.json(evt -> {
            evt.put("event", "call");
            evt.put("hookId", hookId);
            evt.put("package", self.myPackage);
            evt.put("ts", System.currentTimeMillis());
            evt.put("tid", Thread.currentThread().getId());
            evt.put("this", ValueDump.dump(callback.getThisObject()));
            var args = new JSONArray();
            for (Object a : callback.getArgs()) {
                args.put(ValueDump.dump(a));
            }
            evt.put("args", args);
            var throwable = callback.getThrowable();
            if (throwable != null) {
                var t = new JSONObject();
                t.put("class", throwable.getClass().getName());
                t.put("message", String.valueOf(throwable.getMessage()));
                evt.put("throwable", t);
            } else {
                evt.put("result", ValueDump.dump(callback.getResult()));
            }
        });
        Log.i(TAG, line);
    }

    // ---- 反射工具 -------------------------------------------------------------

    private static Method findMethod(Class<?> clazz, String name, Class<?>[] paramTypes) throws NoSuchMethodException {
        for (var c = clazz; c != null; c = c.getSuperclass()) {
            try {
                return c.getDeclaredMethod(name, paramTypes);
            } catch (NoSuchMethodException ignored) {
            }
        }
        throw new NoSuchMethodException(clazz.getName() + "#" + name);
    }

    private static Class<?> resolveType(String name, ClassLoader cl) throws ClassNotFoundException {
        int dims = 0;
        String base = name.trim();
        while (base.endsWith("[]")) {
            dims++;
            base = base.substring(0, base.length() - 2).trim();
        }
        Class<?> type;
        switch (base) {
            case "int":     type = int.class; break;
            case "long":    type = long.class; break;
            case "short":   type = short.class; break;
            case "byte":    type = byte.class; break;
            case "char":    type = char.class; break;
            case "boolean": type = boolean.class; break;
            case "float":   type = float.class; break;
            case "double":  type = double.class; break;
            case "void":    type = void.class; break;
            default:        type = Class.forName(base, false, cl);
        }
        for (int i = 0; i < dims; i++) {
            type = Array.newInstance(type, 0).getClass();
        }
        return type;
    }

    private static Class<?> returnTypeOf(Member member) {
        return member instanceof Method ? ((Method) member).getReturnType() : void.class;
    }

    /** 把 JSON 取出的值强转成匹配返回类型的 Java 值。 */
    private static Object coerce(Object v, Class<?> returnType) {
        if (returnType == void.class) {
            return null;
        }
        if (v == null) {
            return null;
        }
        if (returnType == boolean.class || returnType == Boolean.class) {
            if (v instanceof Boolean) return v;
            return Boolean.parseBoolean(String.valueOf(v));
        }
        if (v instanceof Number) {
            var n = (Number) v;
            if (returnType == int.class || returnType == Integer.class) return n.intValue();
            if (returnType == long.class || returnType == Long.class) return n.longValue();
            if (returnType == short.class || returnType == Short.class) return n.shortValue();
            if (returnType == byte.class || returnType == Byte.class) return n.byteValue();
            if (returnType == float.class || returnType == Float.class) return n.floatValue();
            if (returnType == double.class || returnType == Double.class) return n.doubleValue();
            if (returnType == char.class || returnType == Character.class) return (char) n.intValue();
        }
        if (returnType == String.class || returnType == CharSequence.class) {
            return String.valueOf(v);
        }
        // 其它类型:尽力直接返回(可能被框架的类型校验拒绝)
        return v;
    }

    // ---- remote 文件读取 ------------------------------------------------------

    private String readRemoteFile(String name) {
        try {
            ParcelFileDescriptor pfd = api.openRemoteFile(name);
            try (var in = new ParcelFileDescriptor.AutoCloseInputStream(pfd)) {
                var bos = new ByteArrayOutputStream();
                var buf = new byte[8192];
                int r;
                while ((r = in.read(buf)) >= 0) {
                    bos.write(buf, 0, r);
                }
                return bos.toString("UTF-8");
            }
        } catch (FileNotFoundException e) {
            return null; // 文件尚未创建,正常
        } catch (Throwable e) {
            return null;
        }
    }

    // ---- 事件序列化 -----------------------------------------------------------

    private interface JsonBuilder {
        void build(JSONObject o) throws Exception;
    }

    private String json(JsonBuilder builder) {
        var o = new JSONObject();
        try {
            builder.build(o);
        } catch (Throwable ignored) {
        }
        return o.toString();
    }

    private void reportOk(String op, String hookId) {
        Log.i(TAG, json(evt -> {
            evt.put("event", "ack");
            evt.put("op", op);
            if (hookId != null) evt.put("hookId", hookId);
            evt.put("package", myPackage);
            evt.put("ts", System.currentTimeMillis());
        }));
    }

    private void reportError(String op, String message) {
        Log.i(TAG, json(evt -> {
            evt.put("event", "error");
            evt.put("op", op);
            evt.put("message", message);
            evt.put("package", myPackage);
            evt.put("ts", System.currentTimeMillis());
        }));
    }

    private static List<String> toStringList(JSONArray arr) {
        var list = new ArrayList<String>();
        if (arr != null) {
            for (int i = 0; i < arr.length(); i++) {
                list.add(arr.optString(i));
            }
        }
        return list;
    }

    private static String hookId(String className, String methodName, List<String> params) {
        return "h_" + className + "#" + methodName + "(" + String.join(",", params) + ")";
    }
}
