# 📄 FileResult

> 包名:`de.robv.android.xposed.services`

> 源文件: [`core/src/main/java/de/robv/android/xposed/services/FileResult.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/services/FileResult.java) ↗


## 📋 职责

文件操作结果。

## 📖 类说明

Holder for the result of a {@link BaseService#readFile} or  {@link BaseService#statFile} call.

## 🔑 公开 API / 方法

```java
public String toString()
public final byte[] content
public final InputStream stream
public final long size
public final long mtime
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
