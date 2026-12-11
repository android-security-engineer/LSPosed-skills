# 🗺️ HookBridge 架构设计

## 📈 整体架构

```
AI Agent (MCP client, 如 Claude Code)
  │  MCP 工具: add_hook / read_events / set_return ...
  ▼
mcp-hookbridge server (Python, 调 adb 子进程)
  │  命令下发: root adb 写                     ▲ 事件回传: adb logcat -s HookBridge:I
  │  /data/adb/lspd/modules/0/                 │ (模块用 Log.i 打 JSON 事件)
  │  org.lsposed.hookbridge/files/commands.json│
  ▼                                            │
设备: daemon(特权, openRemoteFile 只读代读) ──► 目标 app 进程内的 HookBridge 模块
```

## 🧩 设备侧组件

| 类 | 职责 |
|----|------|
| `HookBridgeModule` | 模块入口(`extends XposedModule`),`onPackageLoaded` 启动命令轮询 |
| `HookManager` | 运行时核心,每进程单例:轮询、反射定位方法、`api.hook`、事件上报 |
| `UniversalHooker` | 所有 hook 复用的 `@XposedHooker`,转发回调给 HookManager |
| `ValueDump` | 安全 JSON 序列化(深度/截断/循环保护) |

详见 [模块实现](./module.md)。

## 🧵 线程与数据结构(HookManager)

- **轮询线程**:daemon 线程 `HookBridge-Poll`,每 `800ms` 调 `pollCommands()`。
- `hooks`:`hookId → MethodUnhooker`(已安装 hook,用于移除)。
- `memberToId`:`Member → hookId`(回调里反查 hookId)。
- `returnOverrides`:`hookId → 覆盖值`(JSON null 用 `NULL_SENTINEL` 哨兵,因 ConcurrentHashMap 不许 null)。
- `executedCommandIds`:`Set<String>`(命令 id 去重,避免重复执行)。

## 🔄 一次 hook 的生命周期

1. PC 写 `commands.json`(含 `add_hook` 命令)。
2. 轮询线程读取 → 按 `package` 过滤 + `id` 去重 → `executeCommand`。
3. 反射 `Class.forName` + `findMethod`/`getDeclaredConstructor` → `api.hook(executable, UniversalHooker.class)`。
4. 记 `hooks`/`memberToId` → `reportOk`(ack 事件)。
5. 目标方法被调用 → `UniversalHooker.before`/`after` → `HookManager.onBefore/onAfter`。
6. `onBefore`:查 `returnOverrides`,有则 `callback.returnAndSkip(coerced)` 跳过原方法。
7. `onAfter`:`ValueDump.dump` 序列化 this/args/result → `Log.i` 上报 `call` 事件。

## 📚 延伸

- [🔧 模块实现](./module.md)
- [📡 通信通道](./channels.md)
- [📜 命令协议](./protocol.md)

## 📊 类关系(mermaid)

```mermaid
classDiagram
    class XposedModule
    class HookBridgeModule {
        +onPackageLoaded(PackageLoadedParam)
    }
    class HookManager {
        -Map hooks
        -Map memberToId
        -Map returnOverrides
        -Set executedCommandIds
        +onPackageLoaded(String, ClassLoader)
        +pollCommands()
        +executeCommand(JSONObject)
        +onBefore(callback)
        +onAfter(callback)
        -addHook(class, method, params)
        -removeHook(hookId)
        -setReturn(hookId, value)
    }
    class UniversalHooker {
        <<@XposedHooker>>
        +before(BeforeHookCallback)$
        +after(AfterHookCallback)$
    }
    class ValueDump {
        +dump(Object)$
        -MAX_DEPTH=3
        -MAX_STRING=512
        -MAX_ITEMS=32
    }
    XposedModule <|-- HookBridgeModule
    HookBridgeModule --> HookManager : init / get
    HookManager ..> UniversalHooker : api.hook(method, UniversalHooker.class)
    UniversalHooker ..> HookManager : onBefore/onAfter 转发
    HookManager ..> ValueDump : 序列化事件
```

## 🧵 并发模型

- `INSTANCE`:`volatile`,进程内单例。
- `pollStarted`:`AtomicBoolean` `compareAndSet(false,true)`,保证轮询线程只启动一次。
- `hooks` / `memberToId` / `returnOverrides` / `executedCommandIds`:均 `ConcurrentHashMap` / `newKeySet()`,轮询线程写、hooker 线程读,无锁并发安全。
- `NULL_SENTINEL`:`ConcurrentHashMap` 不允许 null value,set_return 的 JSON null 用此哨兵替代。
- 轮询线程 `HookBridge-Poll` 设为 daemon,随进程退出。

## 🧮 hookId 推导

```java
static String hookId(String className, String methodName, List<String> params) {
    return "h_" + className + "#" + methodName + "(" + String.join(",", params) + ")";
}
```

示例:`h_com.target.Foo#check(java.lang.String,int)`。`add_hook` 后 `ack` 事件带回此 id,后续 `remove_hook` / `set_return` 用它引用。

## 🧠 coerce 类型转换矩阵

`onBefore` 用 `coerce(raw, returnType)` 把 JSON 值强转成方法返回类型:

| 返回类型 | 输入 JSON | 转换 |
|----------|-----------|------|
| `boolean`/`Boolean` | `true`/`"true"` | `Boolean.parseBoolean` |
| `int`/`Integer` | Number | `n.intValue()` |
| `long`/`Float`/... | Number | 对应 `xxxValue()` |
| `char` | Number | `(char) n.intValue()` |
| `String`/`CharSequence` | 任意 | `String.valueOf(v)` |
| `void` | — | `null` |
| 其它引用类型 | — | 尽力直接返回(可能被框架类型校验拒绝) |

详见 [返回值覆盖与类型强转](../topics/return-override.md)。
