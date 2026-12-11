# 🌉 Binder 通信

`services/` 子模块定义跨进程 AIDL 契约,是 daemon / core / Manager 之间的协议。

## 📜 两套 AIDL

### manager-service(manager ↔ daemon)

[`services/manager-service/src/main/aidl/org/lsposed/lspd/ILSPManagerService.aidl`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/services/manager-service/src/main/aidl/org/lsposed/lspd/ILSPManagerService.aidl) ↗

Manager GUI 调用的后端接口:读/改模块列表、scope、配置、日志、仓库等。模型:`Application.aidl`、`UserInfo.aidl`。

### daemon-service(注入进程 ↔ daemon)

`services/daemon-service/src/main/aidl/org/lsposed/lspd/service/`:

| 接口 | 用途 |
|------|------|
| `ILSPosedService` | 注入进程入口,获取应用服务 |
| `ILSPApplicationService` | 应用进程服务:取模块、远程偏好、openRemoteFile 等 |
| `ILSPSystemServerService` | system_server 专用服务 |
| `ILSPInjectedModuleService` | 注入模块与 daemon 通信 |

模型:`Module.aidl`、`PreLoadedApk.aidl`。

## 📡 特权通道:openRemoteFile

`ILSPApplicationService.openRemoteFile(name)` 让受沙箱约束的注入进程**只读**读取 daemon 特权目录文件。HookBridge 即靠它读 `commands.json`。详见 [通信通道](../hookbridge/channels.md)。

## 🔄 修改跨进程行为

通常要同时改三处:AIDL 定义 → daemon 侧实现 → core/Manager 侧调用方。

## 📚 延伸

- [📜 services 模块](../modules/services.md)
- [👻 daemon 模块](../modules/daemon.md)
- [📡 HookBridge 通信通道](../hookbridge/channels.md)

## 📊 AIDL 契约关系(mermaid)

```mermaid
flowchart LR
    subgraph Manager["Manager app (org.lsposed.manager)"]
        MH[ILSPManagerService 客户端]
    end
    subgraph Daemon["daemon (org.lsposed.daemon)"]
        MS[LSPManagerService]
        PS[LSPosedService]
        AS[LSPApplicationService]
        SSS[LSPSystemServerService]
        IMS[LSPInjectedModuleService]
    end
    subgraph Injected["注入进程 (core)"]
        AC[ApplicationServiceClient]
        XC[XposedBridge]
    end
    MH -->|ILSPManagerService| MS
    AC -->|ILSPosedService| PS
    AC -->|ILSPApplicationService| AS
    AC -->|ILSPSystemServerService| SSS
    XC -->|ILSPInjectedModuleService| IMS
    AS -.->|openRemoteFile 只读| AC
```

## 📡 openRemoteFile 调用链

注入进程(`core/ApplicationServiceClient.java`)经 `ILSPApplicationService.openRemoteFile(name)` 请求 → daemon 代为读取 `/data/adb/lspd/modules/<userId>/<pkg>/files/<name>` → 返回 `ParcelFileDescriptor` → 注入进程从 fd 流式读取。

```mermaid
sequenceDiagram
    participant App as 注入进程 core
    participant D as daemon
    participant FS as /data/adb/lspd/...
    App->>D: openRemoteFile("commands.json")
    D->>FS: open(特权目录, root 上下文)
    FS-->>D: fd
    D-->>App: ParcelFileDescriptor(fd)
    App->>App: AutoCloseInputStream 读取
```

## 🔐 Binder 鉴权细节

- daemon 的 `ServiceManager` 在添加服务前校验调用方身份。
- 注入进程以 `com.android.shell`(uid 2000)身份建立 binder,daemon 识别此 uid 才提供 `ILSPApplicationService`。
- Manager 以 `org.lsposed.manager` 包名 + uid 校验,只有 Manager 能拿到 `ILSPManagerService` 的写接口。
- `ConfigManager.scopeRequestBlocked` 可拉黑模块的主动 scope 请求。

## 🔄 修改跨进程协议的完整改动面

新增一个跨进程方法通常需同时改:

1. `services/<x>-service/.../<Iface>.aidl` —— 声明方法 + 必要的模型 AIDL。
2. daemon 侧 `LSP<Service>Service.java` —— 实现方法。
3. core/app 侧调用方(`ApplicationServiceClient` 或 Manager)—— 调用新方法。
4. 若新增模型,`services/.../models/*.aidl` 同步。
