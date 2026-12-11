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

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * 把任意运行时对象安全地序列化成 org.json 可承载的值(String / Number / Boolean /
 * JSONObject / JSONArray / JSONObject.NULL),供事件上报。
 *
 * 设计要点:
 * - 深度上限 + 集合/字段截断,避免事件过大刷爆 logcat;
 * - IdentityHashMap 做循环引用保护;
 * - 默认不主动调用业务对象的 toString()(可能有副作用),仅反射一层字段;
 *   仅对少量已知不可变值类型(枚举、File、Uri、Date、UUID、BigInteger/BigDecimal)调 toString。
 */
final class ValueDump {

    private static final int MAX_DEPTH = 3;
    private static final int MAX_STRING = 512;
    private static final int MAX_ITEMS = 32;
    private static final int MAX_FIELDS = 32;

    private ValueDump() {
    }

    /** 顶层入口:返回可直接放入 JSONArray/JSONObject 的值。 */
    static Object dump(Object o) {
        return dump(o, 0, new IdentityHashMap<>());
    }

    private static Object dump(Object o, int depth, IdentityHashMap<Object, Boolean> seen) {
        if (o == null) {
            return JSONObject.NULL;
        }

        // 基本包装类型
        if (o instanceof Boolean) {
            return o;
        }
        if (o instanceof Character) {
            return String.valueOf(o);
        }
        if (o instanceof Number) {
            var n = (Number) o;
            // org.json 不接受 NaN / Infinity,回退成字符串
            if (o instanceof Double || o instanceof Float) {
                double d = n.doubleValue();
                if (Double.isNaN(d) || Double.isInfinite(d)) {
                    return String.valueOf(d);
                }
            }
            return n;
        }
        if (o instanceof CharSequence) {
            return truncate(o.toString());
        }

        // 已知安全的不可变值类型:直接 toString
        if (isSafeToStringType(o)) {
            return truncate(o.toString());
        }

        // 循环引用保护(仅对复合结构生效)
        if (seen.containsKey(o)) {
            return "<cycle:" + typeName(o) + ">";
        }

        if (depth >= MAX_DEPTH) {
            return "<" + typeName(o) + ">";
        }

        seen.put(o, Boolean.TRUE);
        try {
            if (o.getClass().isArray()) {
                return dumpArray(o, depth, seen);
            }
            if (o instanceof Collection) {
                return dumpCollection((Collection<?>) o, depth, seen);
            }
            if (o instanceof Map) {
                return dumpMap((Map<?, ?>) o, depth, seen);
            }
            return dumpObject(o, depth, seen);
        } finally {
            seen.remove(o);
        }
    }

    private static JSONArray dumpArray(Object arr, int depth, IdentityHashMap<Object, Boolean> seen) {
        var out = new JSONArray();
        int len = Array.getLength(arr);
        int n = Math.min(len, MAX_ITEMS);
        for (int i = 0; i < n; i++) {
            out.put(dump(Array.get(arr, i), depth + 1, seen));
        }
        if (len > n) {
            out.put("... " + (len - n) + " more (total " + len + ")");
        }
        return out;
    }

    private static JSONArray dumpCollection(Collection<?> c, int depth, IdentityHashMap<Object, Boolean> seen) {
        var out = new JSONArray();
        int i = 0;
        try {
            for (var item : c) {
                if (i >= MAX_ITEMS) {
                    out.put("... more (total " + c.size() + ")");
                    break;
                }
                out.put(dump(item, depth + 1, seen));
                i++;
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    private static JSONObject dumpMap(Map<?, ?> m, int depth, IdentityHashMap<Object, Boolean> seen) {
        var out = new JSONObject();
        int i = 0;
        try {
            for (var e : m.entrySet()) {
                if (i >= MAX_ITEMS) {
                    out.put("...", "more (total " + m.size() + ")");
                    break;
                }
                out.put(String.valueOf(e.getKey()), dump(e.getValue(), depth + 1, seen));
                i++;
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    private static Object dumpObject(Object o, int depth, IdentityHashMap<Object, Boolean> seen) {
        var out = new JSONObject();
        try {
            out.put("__class__", typeName(o));
        } catch (Throwable ignored) {
        }
        int count = 0;
        // 本类 + 直接父类的实例字段
        for (var clazz = o.getClass(); clazz != null && clazz != Object.class; clazz = clazz.getSuperclass()) {
            for (Field f : clazz.getDeclaredFields()) {
                if (count >= MAX_FIELDS) {
                    break;
                }
                int mod = f.getModifiers();
                if (Modifier.isStatic(mod) || f.isSynthetic()) {
                    continue;
                }
                try {
                    f.setAccessible(true);
                    var v = f.get(o);
                    out.put(f.getName(), dump(v, depth + 1, seen));
                    count++;
                } catch (Throwable ignored) {
                }
            }
            // 只下探一层父类
            if (clazz != o.getClass()) {
                break;
            }
        }
        return out;
    }

    private static boolean isSafeToStringType(Object o) {
        if (o instanceof Enum) {
            return true;
        }
        var name = o.getClass().getName();
        switch (name) {
            case "java.io.File":
            case "java.util.UUID":
            case "java.util.Date":
            case "java.math.BigInteger":
            case "java.math.BigDecimal":
            case "android.net.Uri":
            case "android.content.ComponentName":
            case "java.lang.Class":
                return true;
            default:
                return false;
        }
    }

    private static String truncate(String s) {
        if (s.length() <= MAX_STRING) {
            return s;
        }
        return s.substring(0, MAX_STRING) + "...(" + s.length() + ")";
    }

    private static String typeName(Object o) {
        return o.getClass().getName();
    }
}
