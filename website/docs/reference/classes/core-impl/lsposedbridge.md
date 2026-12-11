# 🌉 LSPosedBridge

> 包名:`org.lsposed.lspd.impl`

> 源文件: [`core/src/main/java/org/lsposed/lspd/impl/LSPosedBridge.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/impl/LSPosedBridge.java) ↗


## 📋 职责

现代 libxposed API 的 Bridge 实现,doHook 校验 Hooker 注解。

## 🔑 公开 API / 方法

```java
public void log(String text)
public void log(Throwable t)
public Object callback(Object[] args)
public void dummyCallback()
public T getOrigin()
public void unhook()
```

## 🔗 相关

- [🌐 libxposed API](../../../development/libxposed-api.md)
- [🧠 core 模块](../../../modules/core.md)
