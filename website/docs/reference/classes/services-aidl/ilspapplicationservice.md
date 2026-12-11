# 📜 ILSPApplicationService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPApplicationService.aidl`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPApplicationService.aidl) ↗


## 📋 职责

应用服务接口(openRemoteFile)。

## 🔑 公开 API / 方法

```aidl
List<Module> getLegacyModulesList()
List<Module> getModulesList()
String getPrefsPath(String packageName)
ParcelFileDescriptor requestInjectedManagerBinder(out List<IBinder> binder)
```

## 🔗 相关

- [📜 services 模块](../../../modules/services.md)
- [🌉 Binder 通信](../../../architecture/binder.md)
