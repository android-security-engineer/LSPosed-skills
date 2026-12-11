# 🛡️ SELinuxHelper

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/SELinuxHelper.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/SELinuxHelper.java) ↗


## 📋 职责

SELinux 上下文辅助。

## 📖 类说明

A helper to work with (or without) SELinux, abstracting much of its big complexity.

## 🔑 公开 API / 方法

```java
public boolean isSELinuxEnabled()
public boolean isSELinuxEnforced()
public String getContext()
public BaseService getAppDataFileService()
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
