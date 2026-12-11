# 🌉 LSPosedService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LSPosedService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LSPosedService.java) ↗


## 📋 职责

ILSPosedService 实现。

## 🔑 公开 API / 方法

```java
public ILSPApplicationService requestApplicationService(int uid, int pid, String processName, IBinder heartBeat)
public void performReceive(Intent intent, int resultCode, String data, Bundle extras, boolean ordered, boolean sticky, int sendingUser)
public void onUidActive(int uid)
public void onUidCachedChanged(int uid, boolean cached)
public void onUidIdle(int uid, boolean disabled)
public void onUidGone(int uid, boolean disabled)
public void dispatchSystemServerContext(IBinder appThread, IBinder activityToken, String api)
public boolean preStartManager(String pkgName, Intent intent)
public static final String ACTION_USER_REMOVED =
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
