# 🎣 XC_MethodHook

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/XC_MethodHook.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/XC_MethodHook.java) ↗


## 📋 职责

before/after 方法钩子基类。

## 📖 类说明

Callback class for method hooks. &lt;p&gt;Usually, anonymous subclasses of this class are created which override {@link #beforeHookedMethod} and/or {@link #afterHookedMethod}.

## 🔑 公开 API / 方法

```java
protected void beforeHookedMethod(MethodHookParam<?> param)
public void callBeforeHookedMethod(MethodHookParam<?> param)
protected void afterHookedMethod(MethodHookParam<?> param)
public void callAfterHookedMethod(MethodHookParam<?> param)
public Object getResult()
public void setResult(Object result)
public Throwable getThrowable()
public boolean hasThrowable()
public void setThrowable(Throwable throwable)
public Object getResultOrThrowable()
public Member getHookedMethod()
public XC_MethodHook getCallback()
public void unhook()
public Member method
public Object thisObject
public Object[] args
public Object result =
public Throwable throwable =
public boolean returnEarly =
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
