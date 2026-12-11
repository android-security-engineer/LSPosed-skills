# 📡 openRemoteFile 特权通道

`ILSPApplicationService.openRemoteFile(name)` 让受沙箱约束的注入进程**只读**读取 daemon 特权目录文件。

## 🎯 用途

- HookBridge 读 `commands.json`。
- 模块读自己的远程文件。

daemon 代为读取 Magisk 特权目录(`/data/adb/lspd/modules/...`),模块进程即使无任何权限也能拿到内容。是只读的,不能写回。

## 📚 相关
- [📡 HookBridge 通信通道](../hookbridge/channels.md)
- [🌉 Binder 通信](../architecture/binder.md)

## 📊 openRemoteFile 读取链(mermaid)

```mermaid
sequenceDiagram
    participant Mod as HookManager(目标进程内)
    participant API as XposedInterface
    participant AS as LSPApplicationService(daemon)
    participant FS as /data/adb/lspd/.../
    Mod->>API: openRemoteFile("commands.json")
    API->>AS: binder 调用
    AS->>FS: open(特权目录,root 上下文)
    FS-->>AS: FileDescriptor
    AS-->>API: ParcelFileDescriptor
    API-->>Mod: pfd
    Mod->>Mod: AutoCloseInputStream 读取
    Note over Mod,FS: 只读!不能写回。事件走 logcat。
```
