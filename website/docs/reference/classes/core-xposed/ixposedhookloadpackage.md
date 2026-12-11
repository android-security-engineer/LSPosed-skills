# 📦 IXposedHookLoadPackage

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/IXposedHookLoadPackage.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/IXposedHookLoadPackage.java) ↗


## 📋 职责

包加载入口接口。

## 📖 类说明

Get notified when an app ("Android package") is loaded. This is especially useful to hook some app-specific methods. &lt;p&gt;This interface should be implemented by the module's main class. Xposed will take care of registering it as a callback automatically.

## 🔑 公开 API / 方法

```java
public void handleLoadPackage(LoadPackageParam lpparam)
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
