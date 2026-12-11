# 📁 ConfigFileManager

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/ConfigFileManager.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/ConfigFileManager.java) ↗


## 📋 职责

模块文件/入口清单加载。

## 🔑 公开 API / 方法

```java
public void transfer(InputStream in, OutputStream out)
public Resources getResources()
public FileVisitResult visitFile(Path file, BasicFileAttributes attrs)
public FileVisitResult postVisitDirectory(Path dir, IOException e)
public boolean chattr0(Path path)
protected void finalize()
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
