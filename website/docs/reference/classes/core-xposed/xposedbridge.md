# 🌉 XposedBridge

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/XposedBridge.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/XposedBridge.java) ↗


## 📋 职责

Xposed 核心入口:hookMethod/hookAllMethods/log/initXResources。

## 📖 类说明

This class contains most of Xposed's central logic, such as initialization and callbacks used by the native side. It also includes methods to add new hooks.

## 🔑 公开 API / 方法

```java
public void initXResources()
public int getXposedVersion()
public static void log(String text)
public static void log(Throwable t)
public void deoptimizeMethod(Member deoptimizedMethod)
public void unhookMethod(Member hookMethod, XC_MethodHook callback)
public void hookLoadPackage(XC_LoadPackage callback)
public void hookInitPackageResources(XC_InitPackageResources callback)
public Object invokeOriginalMethod(Member method, Object thisObject, Object[] args)
public boolean add(E e)
public boolean remove(E e)
public Object[] getSnapshot()
public <T> T[] getSnapshot(T[] a)
public void clear()
public void handleBefore()
public void handleAfter()
public static final ClassLoader BOOTCLASSLOADER =
public static final String TAG =
public static int XPOSED_BRIDGE_VERSION
public static final CopyOnWriteArraySet<XC_LoadPackage> sLoadedPackageCallbacks =
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
