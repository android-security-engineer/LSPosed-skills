# 👨‍💻 LSPManagerService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LSPManagerService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LSPManagerService.java) ↗


## 📋 职责

ILSPManagerService 实现,Manager 后端。

## 🔑 公开 API / 方法

```java
public void connected(ComponentName name, IBinder service, boolean dead)
public void binderDied()
public void broadcastIntent(Intent inIntent)
public ManagerGuard guardSnapshot()
public boolean isRunningManager(int pid, int uid)
public IBinder asBinder()
public int getXposedApiVersion()
public int getXposedVersionCode()
public String getXposedVersionName()
public String getApi()
public ParcelableListSlice<PackageInfo> getInstalledPackagesFromAllUsers(int flags, boolean filterNoProcess)
public String[] enabledModules()
public boolean enableModule(String packageName)
public boolean setModuleScope(String packageName, List<Application> scope)
public List<Application> getModuleScope(String packageName)
public boolean disableModule(String packageName)
public boolean isVerboseLog()
public void setVerboseLog(boolean enabled)
public ParcelFileDescriptor getVerboseLog()
public ParcelFileDescriptor getModulesLog()
public boolean clearLogs(boolean verbose)
public PackageInfo getPackageInfo(String packageName, int flags, int uid)
public void forceStopPackage(String packageName, int userId)
public void reboot()
public boolean uninstallPackage(String packageName, int userId)
public boolean isSepolicyLoaded()
public List<UserInfo> getUsers()
public int installExistingPackageAsUser(String packageName, int userId)
public boolean systemServerRequested()
public int startActivityAsUserWithFeature(Intent intent, int userId)
public ParcelableListSlice<ResolveInfo> queryIntentActivitiesAsUser(Intent intent, int flags, int userId)
public boolean dex2oatFlagsLoaded()
public void setHiddenIcon(boolean hide)
public void getLogs(ParcelFileDescriptor zipFd)
public void restartFor(Intent intent)
public List<String> getDenyListPackages()
public void flashZip(String zipPath, ParcelFileDescriptor outputStream)
public void clearApplicationProfileData(String packageName)
public boolean enableStatusNotification()
public void setEnableStatusNotification(boolean enable)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
