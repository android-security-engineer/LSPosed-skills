# 🔁 XC_MethodReplacement

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/XC_MethodReplacement.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/XC_MethodReplacement.java) ↗


## 📋 职责

完全替换方法实现。

## 📖 类说明

A special case of {@link XC_MethodHook} which completely replaces the original method.

## 🔑 公开 API / 方法

```java
protected void beforeHookedMethod(MethodHookParam param)
protected void afterHookedMethod(MethodHookParam param)
protected abstract Object replaceHookedMethod(MethodHookParam param)
protected Object replaceHookedMethod(MethodHookParam param)
public XC_MethodReplacement returnConstant(final Object result)
public XC_MethodReplacement returnConstant(int priority, final Object result)
public static final XC_MethodReplacement DO_NOTHING =
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
