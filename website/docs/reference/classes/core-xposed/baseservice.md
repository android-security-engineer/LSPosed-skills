# 🔧 BaseService

> 包名:`de.robv.android.xposed.services`

> 源文件: [`core/src/main/java/de/robv/android/xposed/services/BaseService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/services/BaseService.java) ↗


## 📋 职责

文件服务基类。

## 📖 类说明

General definition of a file access service provided by the Xposed framework. &lt;p&gt;References to a concrete subclass should generally be retrieved from {@link SELinuxHelper}.

## 🔑 公开 API / 方法

```java
public boolean hasDirectFileAccess()
public abstract boolean checkFileAccess(String filename, int mode)
public boolean checkFileExists(String filename)
public abstract FileResult statFile(String filename)
public long getFileSize(String filename)
public long getFileModificationTime(String filename)
public abstract byte[] readFile(String filename)
public abstract FileResult readFile(String filename, long previousSize, long previousTime)
public abstract FileResult readFile(String filename, int offset, int length,
                                        long previousSize, long previousTime)
public InputStream getFileInputStream(String filename)
public FileResult getFileInputStream(String filename, long previousSize, long previousTime)
public static final int R_OK =
public static final int W_OK =
public static final int X_OK =
public static final int F_OK =
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
