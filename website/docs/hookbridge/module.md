# 🔧 模块实现

逐文件讲 HookBridge 设备侧模块。源码在 `module-hookbridge/src/main/java/org/lsposed/hookbridge/`。

## 📁 HookBridgeModule.java

模块入口,`extends XposedModule`(现代 libxposed API)。构造签名必须是 `(XposedInterface, ModuleLoadedParam)`(daemon 校验见 `core/.../LSPosedContext.loadModule`)。

```java
public HookBridgeModule(XposedInterface base, ModuleLoadedParam param) {
    super(base, param);
    HookManager.init(this);   // 本模块自身即 XposedInterface
}

@Override
public void onPackageLoaded(PackageLoadedParam param) {
    super.onPackageLoaded(param);
    if (!param.isFirstPackage()) return;   // 只在主包启动一次,避免子进程重复
    HookManager.get().onPackageLoaded(param.getPackageName(), param.getClassLoader());
}
```

入口清单:`src/main/resources/META-INF/xposed/java_init.list`(daemon 读此识别现代模块)。

## 📁 HookManager.java

运行时核心,每进程单例。

### 轮询
```java
private static final long POLL_INTERVAL_MS = 800L;
// daemon 线程 HookBridge-Poll,死循环 pollCommands + sleep
```

### 命令处理
- `pollCommands`:`readRemoteFile(COMMANDS_FILE)` → 解析 JSON → 遍历 commands。
- 每条命令按 `id` 去重(`executedCommandIds.add(id)`),按 `package` 过滤(`*` 或本进程)。
- `executeCommand`:按 `op` 分派 `add_hook`/`remove_hook`/`set_return`/`clear_return`。

### hook 安装
```java
// addHook
var clazz = Class.forName(className, false, cl);
// 解析 params(支持基本类型 + 数组 int[])
executable = "<init>".equals(methodName)
    ? clazz.getDeclaredConstructor(paramTypes)
    : findMethod(clazz, methodName, paramTypes);  // 沿父类链找
executable.setAccessible(true);
unhooker = api.hook((Method) executable, UniversalHooker.class);
hooks.put(hookId, unhooker);
memberToId.put(executable, hookId);
```

### hookId 格式
`h_<className>#<methodName>(<param1>,<param2>)`,如 `h_com.target.Foo#check(java.lang.String,int)`。

### 返回值覆盖
```java
// onBefore
if (returnOverrides.containsKey(hookId)) {
    Object coerced = coerce(raw, returnTypeOf(member));  // 按返回类型强转 JSON 值
    callback.returnAndSkip(coerced);                     // 跳过原方法
}
```
`coerce` 支持基本类型、String/CharSequence,其它类型尽力直接返回。

### 事件上报
`onAfter` 用 `ValueDump` 序列化 `this`/`args`/`result`/`throwable`,经 `Log.i(TAG, json)` 打 `call` 事件。

## 📁 UniversalHooker.java

所有 hook 复用的 `@XposedHooker`:

```java
@XposedHooker
public final class UniversalHooker implements XposedInterface.Hooker {
    @BeforeInvocation public static void before(BeforeHookCallback callback) {
        try { HookManager.onBefore(callback); } catch (Throwable ignored) {}
    }
    @AfterInvocation  public static void after(AfterHookCallback callback) {
        try { HookManager.onAfter(callback); } catch (Throwable ignored) {}
    }
}
```

异常吞掉避免影响目标 app。

## 📁 ValueDump.java

安全 JSON 序列化。详见 [事件格式](./events.md)。要点:

- `MAX_DEPTH=3`、`MAX_STRING=512`、`MAX_ITEMS=32`、`MAX_FIELDS=32`。
- `IdentityHashMap` 循环引用保护。
- 默认**不**调业务 `toString()`,仅反射一层字段(本类+直接父类实例字段)。
- 仅枚举/File/Uri/Date/UUID/BigInteger/BigDecimal/ComponentName/Class 等安全类型 toString。
- `NaN`/`Infinity` 转字符串(org.json 不接受)。

## 📚 延伸

- [📜 命令协议](./protocol.md)
- [📊 事件格式](./events.md)
- [📡 通信通道](./channels.md)

## 📊 一次 hook 命令的完整生命周期(mermaid)

```mermaid
stateDiagram-v2
    [*] --> Written: PC 写 commands.json (add_hook)
    Written --> Polled: 轮询线程 800ms 读取
    Polled --> Deduped: executedCommandIds.add(id) 成功
    Deduped --> Filtered: package 匹配本进程
    Filtered --> Resolving: Class.forName + findMethod
    Resolving --> Installed: api.hook(method, UniversalHooker.class)
    Installed --> Acked: reportOk(ack 事件)
    Acked --> Waiting: 目标方法尚未被调用
    Waiting --> Triggered: 目标方法被调用
    Triggered --> before: UniversalHooker.before
    before --> CheckOverride: 查 returnOverrides
    CheckOverride --> Skipped: 有覆盖 → returnAndSkip
    CheckOverride --> after: 无覆盖 → 执行原方法
    after --> Reported: ValueDump 序列化 → Log.i (call 事件)
    Skipped --> Reported
    Reported --> Waiting
```

## 🔧 反射定位方法细节(`addHook`)

```java
// 1. 解析参数类型(支持基本类型 + 数组 int[])
Class<?>[] paramTypes = new Class<?>[paramTypeNames.size()];
for (int i = 0; i < paramTypeNames.size(); i++) {
    paramTypes[i] = resolveType(paramTypeNames.get(i), cl);  // 处理 int[]、多维数组
}

// 2. 定位:构造器或方法(沿父类链查找)
Executable executable;
if ("<init>".equals(methodName)) {
    executable = clazz.getDeclaredConstructor(paramTypes);
} else {
    executable = findMethod(clazz, methodName, paramTypes);  // 遍历 superclass
}
executable.setAccessible(true);

// 3. 安装
XposedInterface.MethodUnhooker<?> unhooker =
    (executable instanceof Method)
        ? api.hook((Method) executable, UniversalHooker.class)
        : api.hook((Constructor<?>) executable, UniversalHooker.class);
```

`findMethod` 沿 `getSuperclass()` 链向上查找,匹配 `getDeclaredMethod(name, paramTypes)`,支持 hook 继承自父类的方法。

## 📦 ValueDump 序列化决策树(mermaid)

```mermaid
flowchart TD
    Start[dump(Object)] --> NullCheck{null?}
    NullCheck -->|是| Null[JSONObject.NULL]
    NullCheck -->|否| PrimCheck{基本包装/CharSequence?}
    PrimCheck -->|是| Prim[原值/截断字符串]
    PrimCheck -->|否| SafeCheck{已知安全类型?<br/>枚举/File/Uri/Date/UUID...}
    SafeCheck -->|是| Safe[toString 截断]
    SafeCheck -->|否| CycleCheck{seen 中?<br/>循环引用}
    CycleCheck -->|是| Cycle[&lt;cycle:类型&gt;]
    CycleCheck -->|否| DepthCheck{depth &gt;= 3?}
    DepthCheck -->|是| Depth[&lt;类型&gt;]
    DepthCheck -->|否| TypeCheck{数组/Collection/Map?}
    TypeCheck -->|是| Coll[JSONArray/JSONObject<br/>最多 32 项]
    TypeCheck -->|否| Obj[反射字段:<br/>__class__ + 实例字段<br/>本类+直接父类,最多 32]
```
