# 📦 LSPModuleService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LSPModuleService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LSPModuleService.java) ↗


## 📋 职责

模块服务。

## 🔑 公开 API / 方法

```java
public int getAPIVersion()
public String getFrameworkName()
public String getFrameworkVersion()
public long getFrameworkVersionCode()
public int getFrameworkPrivilege()
public List<String> getScope()
public void requestScope(String packageName, IXposedScopeCallback callback)
public String removeScope(String packageName)
public Bundle requestRemotePreferences(String group)
public void updateRemotePreferences(String group, Bundle diff)
public void deleteRemotePreferences(String group)
public String[] listRemoteFiles()
public ParcelFileDescriptor openRemoteFile(String path)
public boolean deleteRemoteFile(String path)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
