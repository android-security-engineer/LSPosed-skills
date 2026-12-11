# 🧩 LSPInjectedModuleService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LSPInjectedModuleService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LSPInjectedModuleService.java) ↗


## 📋 职责

ILSPInjectedModuleService 实现。

## 🔑 公开 API / 方法

```java
public int getFrameworkPrivilege()
public Bundle requestRemotePreferences(String group, IRemotePreferenceCallback callback)
public ParcelFileDescriptor openRemoteFile(String path)
public String[] getRemoteFileList()
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
