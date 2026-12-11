# ↩️ XCallback

> 包名:`de.robv.android.xposed.callbacks`

> 源文件: [`core/src/main/java/de/robv/android/xposed/callbacks/XCallback.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/callbacks/XCallback.java) ↗


## 📋 职责

回调基类。

## 📖 类说明

Base class for Xposed callbacks. &lt;p&gt; This class only keeps a priority for ordering multiple callbacks. The actual (abstract) callback methods are added by subclasses.

## 🔑 公开 API / 方法

```java
public Bundle getExtra()
public Object getObjectExtra(String key)
public void setObjectExtra(String key, Object o)
public void callAll(Param param)
protected void call(Param param)
public final int priority
public final XCallback[] callbacks
public static final int PRIORITY_DEFAULT =
public static final int PRIORITY_LOWEST =
public static final int PRIORITY_HIGHEST =
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
