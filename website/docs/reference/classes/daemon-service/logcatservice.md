# 📜 LogcatService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/LogcatService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/LogcatService.java) ↗


## 📋 职责

日志收集/提供。

## 🔑 公开 API / 方法

```java
public void run()
public boolean isRunning()
public void start()
public void startVerbose()
public void stopVerbose()
public void refresh(boolean isVerboseLog)
public File getVerboseLog()
public File getModulesLog()
public void checkLogFile()
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
