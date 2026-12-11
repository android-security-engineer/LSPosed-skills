# 🎯 作用域(Scope)

## 📖 概念

**作用域**指一个 Xposed 模块被注入到哪些进程。LSPosed 不会把模块塞进所有进程——只在你勾选的 app 进程(以及 system_server,若勾选)内加载该模块。

这是**安全 + 性能**双重考虑:

- 🛡️ **安全**:模块只在你授权的进程里跑,不会污染无关 app。
- ⚡ **性能**:未被 scope 覆盖的进程不加载模块 dex,零开销。

## 🗂️ scope 的两种目标

- **应用进程**:普通 app,如 `com.target.app`。
- **system_server**:框架进程,模块可 hook 系统服务(窗口、包管理、Activity 等)。勾选 "Android 系统" / "system" 即生效。

## ⚙️ 实现原理

daemon 的 `ConfigManager` 用 SQLite 表 `scope` 持久化 `(模块, app_pkg_name, enabled)` 关系。注入进程通过 Binder 向 daemon 查询"本进程应加载哪些模块",daemon 按 `(packageName, uid)` 返回模块列表。详见 [daemon 模块](../modules/daemon.md)。

## 🎯 推荐作用域

| 模块用途 | 推荐 scope |
|----------|-----------|
| 改某个 app 行为 | 仅勾选该 app |
| 改系统级 UI/服务 | 勾选 system_server(+ 具体 app) |
| 全局工具 | 按需勾选,尽量小 |

## ⚠️ 注意

- scope 改动只对**新启动**的进程生效,需强停目标 app。
- 给 system_server 加载模块有风险:模块崩溃会导致系统重启。
- HookBridge 模块的 scope 即"AI 要分析哪些 app",见 [HookBridge 安全提示](../hookbridge/security.md)。

## 📚 相关

- [👻 daemon 模块](../modules/daemon.md)
- [🛡️ 安全模型](../architecture/security.md)

## 📊 scope 查询时序(mermaid)

```mermaid
sequenceDiagram
    participant App as app 进程 core
    participant AH as AttachHooker
    participant AS as ILSPApplicationService
    participant D as daemon
    participant CM as ConfigManager
    App->>AH: ActivityThread.attach 触发
    AH->>AS: 请求本进程模块
    AS->>D: 查 (packageName, uid)
    D->>CM: cachedScope 查 ProcessScope
    CM-->>D: List<Module>
    D-->>AS: 模块列表
    AS-->>App: 模块 + apk 路径
    App->>App: 加载每个模块 dex
    App->>App: handleLoadPackage
```

## 🗄️ scope 表语义

`scope` 表一行 = `(module_mid, app_pkg_name, enabled)`,表示"模块 X 在进程 app 上启用"。`app_pkg_name = "system"` 特指 system_server。`ConfigManager.getModulesForSystemServer` 查 `app_pkg_name='system'` 的启用模块。
