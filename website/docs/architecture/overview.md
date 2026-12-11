# 🏗️ 架构总览

LSPosed 是一个**多进程系统**。理解各模块的边界,比理解单个文件更重要。

## 🗺️ 鸟瞰图

```
        ┌─────────────────────────────────────────────┐
        │              Magisk (Riru / Zygisk)            │
        │   注入 zygote,加载 magisk-loader native        │
        └───────────────────────┬─────────────────────┘
                                │ fork
                  ┌─────────────┴──────────────┐
                  ▼                            ▼
        ┌─────────────────┐          ┌─────────────────┐
        │  system_server  │          │   app 进程       │
        │  (core 运行时)  │          │  (core 运行时)  │
        └────────┬────────┘          └────────┬────────┘
                 │  Binder (services AIDL)    │
                 ▼                            ▼
        ┌─────────────────────────────────────────────┐
        │              daemon (特权守护进程)            │
        │  ConfigManager / Dex2OatService / Logcat... │
        └───────────────────────┬─────────────────────┘
                                │ Binder ILSPManagerService
                                ▼
        ┌─────────────────────────────────────────────┐
        │           app (LSPosed Manager GUI)          │
        └─────────────────────────────────────────────┘
```

## 🧩 模块职责一句话

| 模块 | 职责 |
|------|------|
| [magisk-loader](../modules/magisk-loader.md) | native 入口,zygote fork 时挂钩,加载 core dex |
| [core](../modules/core.md) | 注入每个进程的 Xposed 运行时(Java+JNI) |
| [daemon](../modules/daemon.md) | 特权守护进程,配置/作用域/dex2oat/日志 |
| [services](../modules/services.md) | 跨进程 AIDL 契约 |
| [app](../modules/app.md) | LSPosed Manager GUI |
| [dex2oat](../modules/dex2oat.md) | 自定义 dex2oat,控制 AOT |
| [hiddenapi](../modules/hiddenapi.md) | 隐藏 API 桩 + 桥接 |
| [external](../modules/external.md) | lsplant/dobby/fmt/cxx submodule |

## 🚀 启动顺序概览

1. Magisk 注入 zygote → 加载 magisk-loader native。
2. zygote fork system_server / app → 触发 `OnNativeFork*` 回调。
3. native 初始化 LSPlant、加载 core dex。
4. 调 Java 入口 `Startup.initXposed` / `bootstrapXposed`。
5. 进程内 core 经 Binder 向 daemon 请求本进程模块与作用域。
6. 加载并运行 Xposed 模块。

详见 [启动数据流](./dataflow.md)。

## 📚 延伸

- [🔄 启动数据流](./dataflow.md)
- [🧩 多进程模型](./multiprocess.md)
- [🛡️ 安全模型](./security.md)
- [🌉 Binder 通信](./binder.md)

## 📊 组件关系(mermaid)

```mermaid
flowchart TB
    subgraph Magisk["Magisk (Riru/Zygisk)"]
        Z[Zygote]
    end
    ML["magisk-loader<br/>(native 入口)"]
    Z -->|fork + 注入| ML
    ML -->|fork 后加载| SS[system_server 进程]
    ML -->|fork 后加载| APP[app 进程]
    SS -.->|core 运行时| CoreSS[core: 引导 hook + 模块]
    APP -.->|core 运行时| CoreApp[core: 引导 hook + 模块]
    CoreSS -->|Binder AIDL| D[(daemon 特权进程)]
    CoreApp -->|Binder AIDL| D
    D -->|SQLite| DB[(ConfigManager<br/>modules/scope/configs)]
    D -->|控制| D2O[dex2oat]
    GUI[Manager app] -->|ILSPManagerService| D
    D -->|openRemoteFile 只读| CoreApp
```

## 🧱 进程隔离边界

| 进程 | UID | 特权 | 跑的代码 |
|------|-----|------|----------|
| zygote | root | 注入入口 | magisk-loader native |
| system_server | system | 中 | core + system_server 模块 |
| app 进程 | 目标 app uid | 受沙箱约束 | core + 该 scope 内模块 |
| daemon | root(shell 2000) | **高**:访问 `/data/adb/lspd/` | ConfigManager 等服务 |
| Manager | manager uid | 低(普通 app) | GUI,委托 daemon |

## 🧮 关键代码规模

| 模块 | Java/Kotlin 文件 | native 文件 |
|------|------------------|------------|
| core | ~50 | ~25 |
| daemon | ~21 | — |
| app | ~49 | — |
| magisk-loader | — | ~11 |
| services | 10 AIDL | — |
| hiddenapi | ~104(stubs)+2(bridge) | — |
| module-hookbridge | 4 | — |
| dex2oat | — | ~3 |

## 🔑 核心常量(根 `build.gradle.kts`)

| 常量 | 值 | 影响 |
|------|----|------|
| `injectedPackageName` | `com.android.shell` | 注入进程对外包名,daemon 鉴权 |
| `injectedPackageUid` | `2000` | shell uid,daemon 据此识别注入进程 |
| `defaultManagerPackageName` | `org.lsposed.manager` | Manager 包名,改配置鉴权 |
| `ANDROID_STL` | `none` | native 不链 libc++,用 cxx submodule |
| ABI | arm64-v8a / armeabi-v7a / x86 / x86_64 | 四架构全覆盖 |
