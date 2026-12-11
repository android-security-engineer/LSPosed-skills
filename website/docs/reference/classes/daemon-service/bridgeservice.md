# 🌉 BridgeService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/BridgeService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/BridgeService.java) ↗


## 📋 职责

与注入进程 binder 通信。

## 🔑 公开 API / 方法

```java
public void binderDied()
public void send(LSPosedService service, Listener listener)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
