# 📦 XC_LoadPackage

> 包名:`de.robv.android.xposed.callbacks`

> 源文件: [`core/src/main/java/de/robv/android/xposed/callbacks/XC_LoadPackage.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/callbacks/XC_LoadPackage.java) ↗


## 📋 职责

包加载回调 + LoadPackageParam。

## 📖 类说明

This class is only used for internal purposes, except for the {@link LoadPackageParam} subclass.

## 🔑 公开 API / 方法

```java
protected void call(Param param)
public String packageName
public String processName
public ClassLoader classLoader
public ApplicationInfo appInfo
public boolean isFirstApplication
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
