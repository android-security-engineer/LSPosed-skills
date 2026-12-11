# 📜 DexParserBridge

> 包名:`org.lsposed.lspd.nativebridge`

> 源文件: [`core/src/main/java/org/lsposed/lspd/nativebridge/DexParserBridge.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/nativebridge/DexParserBridge.java) ↗


## 📋 职责

dex 解析 JNI 桥。

## 🔑 公开 API / 方法

```java
public native Object openDex(ByteBuffer data, long[] args)
public native void closeDex(long cookie)
public native void visitClass(long cookie, Object visitor, Class<DexParser.FieldVisitor> fieldVisitorClass, Class<DexParser.MethodVisitor> methodVisitorClass, Method classVisitMethod, Method fieldVisitMethod, Method methodVisitMethod, Method methodBodyVisitMethod, Method stopMethod)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
