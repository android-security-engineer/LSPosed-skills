# 🗄️ ConfigManager

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/ConfigManager.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/ConfigManager.java) ↗


## 📋 职责

模块/作用域/配置,SQLite 持久化。

## 🔑 公开 API / 方法

```java
public boolean equals(@Nullable Object o)
public int hashCode()
public boolean shouldSkipSystemServer()
public List<Module> getModulesForSystemServer()
public void updateManager(boolean uninstalled)
public void updateModulePrefs(String moduleName, int userId, String group, String key, Object value)
public void updateModulePrefs(String moduleName, int userId, String group, Map<String, Object> values)
public void deleteModulePrefs(String moduleName, int userId, String group)
public HashMap<String, Object> getModulePrefs(String moduleName, int userId, String group)
public List<Module> getModulesForProcess(String processName, int uid)
public boolean shouldSkipProcess(ProcessScope scope)
public boolean isUidHooked(int uid)
public List<Application> getModuleScope(String packageName)
public String getModuleApkPath(ApplicationInfo info)
public boolean updateModuleApkPath(String packageName, String apkPath, boolean force)
public boolean setModuleScope(String packageName, List<Application> scopes)
public boolean setModuleScope(String packageName, String scopePackageName, int userId)
public boolean removeModuleScope(String packageName, String scopePackageName, int userId)
public String[] enabledModules()
public boolean removeModule(String packageName)
public boolean disableModule(String packageName)
public boolean enableModule(String packageName)
public void updateCache()
public void updateAppCache()
public void setVerboseLog(boolean on)
public boolean verboseLog()
public void setDexObfuscate(boolean on)
public boolean scopeRequestBlocked(String packageName)
public void blockScopeRequest(String packageName)
public void removeBlockedScopeRequest(String packageName)
public boolean enableStatusNotification()
public void setEnableStatusNotification(boolean enable)
public ParcelFileDescriptor getManagerApk()
public ParcelFileDescriptor getModulesLog()
public ParcelFileDescriptor getVerboseLog()
public boolean clearLogs(boolean verbose)
public boolean isManager(int uid)
public boolean isManagerInstalled()
public String getPrefsPath(String packageName, int uid)
public Module getModule(int uid)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
