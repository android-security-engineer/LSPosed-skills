# 🌉 HookBridge

> 包名:`org.lsposed.lspd.nativebridge`

> 源文件: [`core/src/main/java/org/lsposed/lspd/nativebridge/HookBridge.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/nativebridge/HookBridge.java) ↗


## 📋 职责

hook bridge JNI 桥。

## 🔑 公开 API / 方法

```java
public native boolean hookMethod(boolean useModernApi, Executable hookMethod, Class<?> hooker, int priority, Object callback)
public native boolean unhookMethod(boolean useModernApi, Executable hookMethod, Object callback)
public native boolean deoptimizeMethod(Executable method)
public native <T> T allocateObject(Class<T> clazz)
public native Object invokeOriginalMethod(Executable method, Object thisObject, Object... args)
public native <T> Object invokeSpecialMethod(Executable method, char[] shorty, Class<T> clazz, Object thisObject, Object... args)
public native boolean instanceOf(Object obj, Class<?> clazz)
public native boolean setTrusted(Object cookie)
public native Object[][] callbackSnapshot(Class<?> hooker_callback, Executable method)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
