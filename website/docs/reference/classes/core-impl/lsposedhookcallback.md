# 🎣 LSPosedHookCallback

> 包名:`org.lsposed.lspd.impl`

> 源文件: [`core/src/main/java/org/lsposed/lspd/impl/LSPosedHookCallback.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/impl/LSPosedHookCallback.java) ↗


## 📋 职责

hook 回调封装。

## 🔑 公开 API / 方法

```java
public Member getMember()
public Object getThisObject()
public Object[] getArgs()
public void returnAndSkip(@Nullable Object result)
public void throwAndSkip(@Nullable Throwable throwable)
public Object getResult()
public Throwable getThrowable()
public boolean isSkipped()
public void setResult(@Nullable Object result)
public void setThrowable(@Nullable Throwable throwable)
public Member method
public Object thisObject
public Object[] args
public Object result
public Throwable throwable
public boolean isSkipped
```

## 🔗 相关

- [🌐 libxposed API](../../../development/libxposed-api.md)
- [🧠 core 模块](../../../modules/core.md)
