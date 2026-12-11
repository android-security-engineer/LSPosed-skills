# 🧩 多进程模型

LSPosed 横跨多个进程,每个进程跑着不同的代码,各司其职。

## 📋 参与进程

| 进程 | 跑什么 | 谁加载 |
|------|--------|--------|
| **zygote** | magisk-loader native(注入入口) | Magisk/Riru/Zygisk |
| **system_server** | core 运行时 + system_server 模块 | magisk-loader fork 后加载 |
| **每个 app 进程** | core 运行时 + 该 app scope 内模块 | magisk-loader fork 后加载 |
| **daemon**(`org.lsposed.daemon`) | ConfigManager 等服务大脑 | 独立启动,特权进程 |
| **Manager**(`org.lsposed.manager`) | GUI | 用户启动 |

## 🧱 进程边界与隔离

- 📦 **core 在每个被注入进程内独立一份** —— 单例/静态变量进程内隔离,一个 app 的 hook 不影响另一个。
- 👻 **daemon 是唯一特权中枢** —— 持有 Magisk 特权目录访问、SQLite 配置、dex2oat 控制。
- 📱 **Manager 无特权** —— 只是一个普通 app,经 Binder 向 daemon 请求改配置。
- 🛡️ **沙箱约束** —— app 进程内的代码受该 app 的 UID/SELinux 沙箱限制(这正是 HookBridge 不能开 socket 的根因,见 [通信通道](../hookbridge/channels.md))。

## 🔗 进程间协作

经 `services/` 的 AIDL:

- 注入进程 ↔ daemon:`ILSPApplicationService` / `ILSPSystemServerService` / `ILSPosedService`。
- Manager ↔ daemon:`ILSPManagerService`。

详见 [Binder 通信](./binder.md)。

## 📚 延伸

- [🌉 Binder 通信](./binder.md)
- [👻 daemon 模块](../modules/daemon.md)
- [🛡️ 安全模型](./security.md)

## 📊 进程内单例隔离(mermaid)

```mermaid
flowchart LR
    subgraph App1["com.target 进程 (uid=A)"]
        HM1[HookManager 单例 1]
        H1[已安装 hook 集合 1]
    end
    subgraph App2["com.other 进程 (uid=B)"]
        HM2[HookManager 单例 2]
        H2[已安装 hook 集合 2]
    end
    Cmds[(共享 commands.json)] -->|按 package 字段分发| HM1
    Cmds -->|按 package 字段分发| HM2
    Log[(logcat)] <-. Log.i .- HM1
    Log <-. Log.i .- HM2
```

每个被注入进程内 `HookManager` 各持一份单例,静态变量进程内隔离——一个 app 的 hook 安装/返回值覆盖**不会**影响另一个 app,即使它们读同一个 `commands.json`(靠 `package` 字段区分)。
