# 🌱 Zygote 注入

## 🥚 Zygote 是什么

Android 所有应用进程和 `system_server` 都由 **zygote** 进程 `fork` 出来。zygote 预加载了公共类和资源,fork 出的子进程共享这些已初始化的状态,启动极快。

关键含义:**只要在 zygote 里装上 hook,fork 出的每个进程都自带这些 hook**。

## 🎣 LSPosed 的注入点

`magisk-loader` 的 native 代码挂钩 zygote 的 fork 回调:

- `OnNativeForkSystemServerPre` / `OnNativeForkSystemServerPost` —— system_server fork 前后。
- `OnNativeForkAndSpecializePre` / `OnNativeForkAndSpecializePost` —— 应用进程 fork 前后。

在这些回调里:

1. 初始化 LSPlant。
2. 加载 `core` 的 dex(经 `InMemoryDexClassLoader`)。
3. 调 Java 入口 `Startup.initXposed` / `bootstrapXposed` 安装引导 hook。
4. 经 Binder 向 daemon 请求本进程该加载哪些模块。

详见 [magisk-loader 模块](../modules/magisk-loader.md) 与 [启动数据流](../architecture/dataflow.md)。

## 🧩 两条注入路径

LSPosed 支持两种把代码塞进 zygote 的方式:

- **Riru** —— 通过替换/注入 lib 进 zygote(需装 Riru 模块)。
- **Zygisk** —— Magisk 内置的注入机制。

二者只是"怎么进 zygote"不同,进去之后的逻辑共用 `magisk_loader.cpp`。见 [Riru vs Zygisk](./riru-vs-zygisk.md)。

## 📚 延伸

- [🧱 Riru vs Zygisk](./riru-vs-zygisk.md)
- [🔄 启动数据流](../architecture/dataflow.md)
- [🧲 magisk-loader 模块](../modules/magisk-loader.md)

## 📊 注入时序(mermaid)

```mermaid
sequenceDiagram
    participant M as Magisk
    participant Z as Zygote
    participant ML as magisk-loader
    participant SS as system_server
    participant App as App 进程
    M->>Z: 注入 magisk-loader native
    Z->>ML: OnNativeForkSystemServerPre
    ML->>SS: fork
    ML->>ML: OnNativeForkSystemServerPost<br/>LoadDex + LSPlant + Java入口
    Z->>ML: OnNativeForkAndSpecializePre
    ML->>App: fork
    ML->>ML: OnNativeForkAndSpecializePost<br/>加载 core + 模块
```

## 📊 zygote fork 与注入点(mermaid)

```mermaid
flowchart TB
    Init[init 进程] --> Z[Zygote 进程<br/>预加载公共类]
    Z -->|注入入口| ML[magisk-loader native<br/>已由 Magisk/Riru/Zygisk 加载]
    ML --> ForkSS[fork system_server]
    ML --> ForkApp[fork app:N]
    ForkSS -->|Pre/Post 回调| SS[system_server<br/>加载 core + system 模块]
    ForkApp -->|Pre/Post 回调| App[app 进程<br/>加载 core + 该 scope 模块]
    SS --> Apps[所有 app 进程<br/>由 system_server fork]
```

## 🔧 四个 fork 回调时机

| 回调 | 时机 | 典型动作 |
|------|------|----------|
| `OnNativeForkSystemServerPre` | system_server fork 前 | `Service.InitService`、`setAllowUnload` |
| `OnNativeForkSystemServerPost` | system_server fork 后 | 请求 binder、LoadDex、Init LSPlant、跳 Java |
| `OnNativeForkAndSpecializePre` | app fork 前 | 准备 |
| `OnNativeForkAndSpecializePost` | app specialize 后 | 同样加载 core、跳 Java 入口 |

`skip_` 标志(由 UID 过滤决定)在 Pre 阶段设置,Post 阶段据此决定是否真正注入。
