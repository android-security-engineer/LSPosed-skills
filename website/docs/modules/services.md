# 📜 services (AIDL)

定义跨进程 Binder 接口的 AIDL 及模型,是 daemon / core / Manager 之间的**契约**。

## 📂 结构

```
services/
├── manager-service/   # manager ↔ daemon
│   └── src/main/aidl/org/lsposed/lspd/
│       ├── ILSPManagerService.aidl
│       └── models/  Application.aidl, UserInfo.aidl
└── daemon-service/    # 注入进程 ↔ daemon
    └── src/main/aidl/org/lsposed/lspd/service/
        ├── ILSPosedService.aidl
        ├── ILSPApplicationService.aidl
        ├── ILSPSystemServerService.aidl
        ├── ILSPInjectedModuleService.aidl
        ├── IRemotePreferenceCallback.aidl
        └── models/  Module.aidl, PreLoadedApk.aidl
```

## 🧩 manager-service

### `ILSPManagerService`
Manager GUI 后端:增删改查模块、scope、配置、日志、仓库、用户等。模型 `Application`(app 信息)、`UserInfo`(用户)。

## 🧩 daemon-service

| 接口 | 用途 |
|------|------|
| `ILSPosedService` | 注入进程入口,获取应用/系统服务 |
| `ILSPApplicationService` | 应用进程:取模块列表、远程偏好、`openRemoteFile(name)`、`PreLoadedApk` 等 |
| `ILSPSystemServerService` | system_server 专用 |
| `ILSPInjectedModuleService` | 模块↔daemon 通信 |
| `IRemotePreferenceCallback` | 远程偏好变更回调 |

模型:`Module`(模块信息)、`PreLoadedApk`(预加载 dex)。

## 🔄 改跨进程行为

同时改三处:AIDL 定义 → daemon 侧实现(`LSP*Service`)→ core/Manager 调用方。

## 📚 延伸

- [👻 daemon 模块](./daemon.md)
- [🌉 Binder 通信](../architecture/binder.md)

## 📊 AIDL 接口归属(mermaid)

```mermaid
flowchart LR
    subgraph MS["manager-service"]
        ILSPMS[ILSPManagerService]
        App1[Application]
        UI1[UserInfo]
    end
    subgraph DS["daemon-service"]
        ILSPS[ILSPosedService]
        ILSPAS[ILSPApplicationService]
        ILSPSS[ILSPSystemServerService]
        ILSPIMS[ILSPInjectedModuleService]
        IRPC[IRemotePreferenceCallback]
        Mod[Module]
        PLAP[PreLoadedApk]
    end
    GUI[Manager] --> ILSPMS
    Core[注入进程 core] --> ILSPS
    Core --> ILSPAS
    Core --> ILSPSS
    Core --> ILSPIMS
    ILSPAS --> IRPC
```

## 📜 AIDL 方法定位

每个 AIDL 在 GitHub 可直接查看,例如:

- [`ILSPApplicationService.aidl`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPApplicationService.aidl) ↗ —— 含 `openRemoteFile` 等方法签名。
- [`ILSPManagerService.aidl`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/services/manager-service/src/main/aidl/org/lsposed/lspd/ILSPManagerService.aidl) ↗ —— Manager 后端完整接口。
