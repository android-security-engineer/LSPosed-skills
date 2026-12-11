# 🌱 IXposedHookZygoteInit

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/IXposedHookZygoteInit.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/IXposedHookZygoteInit.java) ↗


## 📋 职责

zygote 初始化入口接口。

## 📖 类说明

Hook the initialization of Zygote process(es), from which all the apps are forked. &lt;p&gt;Implement this interface in your module's main class in order to be notified when Android is starting up. In {@link IXposedHookZygoteInit}, you can modify objects and place hooks that should be applied for every app. Only the Android framework/system classes are available at that point in time. Use {@code null} a

## 🔑 公开 API / 方法

```java
public String modulePath
public boolean startsSystemServer
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
