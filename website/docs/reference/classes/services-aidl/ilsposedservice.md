# 📜 ILSPosedService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPosedService.aidl`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/services/daemon-service/src/main/aidl/org/lsposed/lspd/service/ILSPosedService.aidl) ↗


## 📋 职责

注入进程入口接口。

## 🔑 公开 API / 方法

```aidl
ILSPApplicationService requestApplicationService(int uid, int pid, String processName, IBinder heartBeat)
oneway void dispatchSystemServerContext(in IBinder activityThread, in IBinder activityToken, String api)
boolean preStartManager(String pkgName, in Intent intent)
```

## 🔗 相关

- [📜 services 模块](../../../modules/services.md)
- [🌉 Binder 通信](../../../architecture/binder.md)
