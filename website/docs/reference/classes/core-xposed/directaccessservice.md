# 📁 DirectAccessService

> 包名:`de.robv.android.xposed.services`

> 源文件: [`core/src/main/java/de/robv/android/xposed/services/DirectAccessService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/services/DirectAccessService.java) ↗


## 📋 职责

直接访问文件服务。

## 🔑 公开 API / 方法

```java
public boolean hasDirectFileAccess()
public boolean checkFileAccess(String filename, int mode)
public boolean checkFileExists(String filename)
public FileResult statFile(String filename)
public byte[] readFile(String filename)
public FileResult readFile(String filename, long previousSize, long previousTime)
public FileResult readFile(String filename, int offset, int length, long previousSize, long previousTime)
public InputStream getFileInputStream(String filename)
public FileResult getFileInputStream(String filename, long previousSize, long previousTime)
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
