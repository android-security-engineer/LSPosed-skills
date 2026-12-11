# 🧠 LSPSystemServerService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LSPSystemServerService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LSPSystemServerService.java) ↗


## 📋 职责

ILSPSystemServerService 实现。

## 🔑 公开 API / 方法

```java
public boolean systemServerRequested()
public void putBinderForSystemServer()
public void onRegistration(String name, IBinder binder)
public IBinder asBinder()
public ILSPApplicationService requestApplicationService(int uid, int pid, String processName, IBinder heartBeat)
public boolean onTransact(int code, Parcel data, Parcel reply, int flags)
public void linkToDeath()
public void binderDied()
public void maybeRetryInject()
public static final String PROXY_SERVICE_NAME =
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
