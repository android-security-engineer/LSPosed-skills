# 🧠 ServiceManager

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/ServiceManager.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/ServiceManager.java) ↗


## 📋 职责

启动并持有各服务,等系统服务就绪。

## 🔑 公开 API / 方法

```java
public Dex2OatService getDex2OatService()
public ExecutorService getExecutorService()
public IServiceManager getSystemServiceManager()
public void start(String[] args)
public void onSystemServerRestarted()
public void onResponseFromBridgeService(boolean response)
public void onSystemServerDied()
public LSPApplicationService getApplicationService()
public LSPApplicationService requestApplicationService(int uid, int pid, String processName, IBinder heartBeat)
public LSPManagerService getManagerService()
public LogcatService getLogcatService()
public boolean systemServerRequested()
public File toGlobalNamespace(File file)
public File toGlobalNamespace(String path)
public boolean existsInGlobalNamespace(File file)
public boolean existsInGlobalNamespace(String path)
protected boolean onTransact(int code, @NonNull Parcel data, @Nullable Parcel reply, int flags)
public static final String TAG =
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
