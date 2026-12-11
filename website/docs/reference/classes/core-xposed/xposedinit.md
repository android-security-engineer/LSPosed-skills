# 始化 XposedInit

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/XposedInit.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/XposedInit.java) ↗


## 📋 职责

Xposed 初始化:startsSystemServer/loadLegacyModules。

## 📖 类说明

Load all so from an APK by reading &lt;code&gt;assets/native_init&lt;/code&gt;. It will only store the so names but not doing anything.

## 🔑 公开 API / 方法

```java
public void hookResources()
protected void beforeHookedMethod(MethodHookParam<?> param)
protected void afterHookedMethod(MethodHookParam<?> param)
public Map<String, Optional<String>> getLoadedModules()
public void loadLegacyModules()
public void loadModules(ActivityThread at)
public static boolean startsSystemServer =
public static AtomicBoolean resourceInit =
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
