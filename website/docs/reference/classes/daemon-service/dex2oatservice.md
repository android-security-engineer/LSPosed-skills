# ⚙️ Dex2OatService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/Dex2OatService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/Dex2OatService.java) ↗


## 📋 职责

调用自定义 dex2oat 控制 AOT。

## 🔑 公开 API / 方法

```java
public void onEvent(int i, @Nullable String s)
public void stopWatching()
public void start()
public void run()
public int getCompatibility()
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
