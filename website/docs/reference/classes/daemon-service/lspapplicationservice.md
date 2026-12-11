# 📱 LSPApplicationService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LSPApplicationService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LSPApplicationService.java) ↗


## 📋 职责

ILSPApplicationService 实现,openRemoteFile 等。

## 🔑 公开 API / 方法

```java
public void binderDied()
public String toString()
public boolean onTransact(int code, Parcel data, Parcel reply, int flags)
public boolean registerHeartBeat(int uid, int pid, String processName, IBinder heartBeat)
public List<Module> getLegacyModulesList()
public List<Module> getModulesList()
public String getPrefsPath(String packageName)
public ParcelFileDescriptor requestInjectedManagerBinder(List<IBinder> binder)
public boolean hasRegister(int uid, int pid)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
