# 📦 PackageService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/PackageService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/PackageService.java) ↗


## 📋 职责

包查询代访。

## 🔑 公开 API / 方法

```java
public void binderDied()
public PackageInfo getPackageInfo(String packageName, int flags, int userId)
public ApplicationInfo getApplicationInfo(String packageName, int flags, int userId)
public ParcelableListSlice<PackageInfo> getInstalledPackagesFromAllUsers(int flags, boolean filterNoProcess)
public Pair<Set<String>, Integer> fetchProcessesWithUid(Application app)
public boolean isPackageAvailable(String packageName, int userId, boolean ignoreHidden)
public abstract void send(Intent intent)
public int send(int code, Intent intent, String resolvedType, IIntentReceiver finishedReceiver, String requiredPermission, Bundle options)
public void send(int code, Intent intent, String resolvedType, IBinder whitelistToken, IIntentReceiver finishedReceiver, String requiredPermission, Bundle options)
public IntentSender getIntentSender()
public boolean uninstallPackage(VersionedPackage versionedPackage, int userId)
public void send(Intent intent)
public int installExistingPackageAsUser(String packageName, int userId)
public ParcelableListSlice<ResolveInfo> queryIntentActivities(Intent intent, String resolvedType, int flags, int userId)
public Intent getLaunchIntentForPackage(String packageName)
public void clearApplicationProfileData(String packageName)
public boolean performDexOptMode(String packageName)
public static final int PER_USER_RANGE =
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
