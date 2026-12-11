# 🎨 ResourcesHook

> 包名:`org.lsposed.lspd.nativebridge`

> 源文件: [`core/src/main/java/org/lsposed/lspd/nativebridge/ResourcesHook.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/nativebridge/ResourcesHook.java) ↗


## 📋 职责

资源 hook JNI 桥。

## 🔑 公开 API / 方法

```java
public native boolean initXResourcesNative()
public native boolean makeInheritable(Class<?> clazz)
public native ClassLoader buildDummyClassLoader(ClassLoader parent, String resourceSuperClass, String typedArraySuperClass)
public native void rewriteXmlReferencesNative(long parserPtr, XResources origRes, Resources repRes)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
