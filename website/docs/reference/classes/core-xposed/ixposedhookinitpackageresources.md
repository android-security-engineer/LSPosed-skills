# 🎨 IXposedHookInitPackageResources

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/IXposedHookInitPackageResources.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/IXposedHookInitPackageResources.java) ↗


## 📋 职责

资源 hook 入口接口。

## 📖 类说明

Get notified when the resources for an app are initialized. In {@link #handleInitPackageResources}, resource replacements can be created. &lt;p&gt;This interface should be implemented by the module's main class. Xposed will take care of registering it as a callback automatically.

## 🔑 公开 API / 方法

```java
public void handleInitPackageResources(InitPackageResourcesParam resparam)
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
