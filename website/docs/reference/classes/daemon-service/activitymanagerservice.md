# 📋 ActivityManagerService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/ActivityManagerService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/ActivityManagerService.java) ↗


## 📋 职责

Activity/进程代访。

## 🔑 公开 API / 方法

```java
public void binderDied()
public IActivityManager getActivityManager()
public int broadcastIntentWithFeature(String callingFeatureId,
                                                 Intent intent, String resolvedType, IIntentReceiver resultTo, int resultCode,
                                                 String resultData, Bundle map, String[] requiredPermissions,
                                                 int appOp, Bundle options, boolean serialized, boolean sticky, int userId)
public void forceStopPackage(String packageName, int userId)
public boolean startUserInBackground(int userId)
public Intent registerReceiver(String callerPackage,
                                          String callingFeatureId, IIntentReceiver receiver, IntentFilter filter,
                                          String requiredPermission, int userId, int flags)
public void finishReceiver(IBinder intentReceiver, IBinder applicationThread, int resultCode,
                                      String resultData, Bundle resultExtras, boolean resultAbort,
                                      int flags)
public int bindService(Intent service,
                                  String resolvedType, IServiceConnection connection, int flags,
                                  String callingPackage, int userId)
public boolean unbindService(IServiceConnection connection)
public int startActivityAsUserWithFeature(String callingPackage,
                                                     String callingFeatureId, Intent intent, String resolvedType,
                                                     IBinder resultTo, String resultWho, int requestCode, int flags,
                                                     ProfilerInfo profilerInfo, Bundle options, int userId)
public void onSystemServerContext(IApplicationThread thread, IBinder token)
public boolean switchUser(int userid)
public UserInfo getCurrentUser()
public Configuration getConfiguration()
public IContentProvider getContentProvider(String auth, int userId)
public void registerUidObserver(IUidObserver observer, int which, int cutpoint, String callingPackage)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
