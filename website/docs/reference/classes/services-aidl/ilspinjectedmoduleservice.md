# 📜 ILSPInjectedModuleService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPInjectedModuleService.aidl`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPInjectedModuleService.aidl) ↗


## 📋 职责

注入模块服务接口。

## 🔑 公开 API / 方法

```aidl
int getFrameworkPrivilege()
Bundle requestRemotePreferences(String group, IRemotePreferenceCallback callback)
ParcelFileDescriptor openRemoteFile(String path)
String[] getRemoteFileList()
```

## 🔗 相关

- [📜 services 模块](../../../modules/services.md)
- [🌉 Binder 通信](../../../architecture/binder.md)
