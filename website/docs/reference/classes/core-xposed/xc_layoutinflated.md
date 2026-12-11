# 📐 XC_LayoutInflated

> 包名:`de.robv.android.xposed.callbacks`

> 源文件: [`core/src/main/java/de/robv/android/xposed/callbacks/XC_LayoutInflated.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/callbacks/XC_LayoutInflated.java) ↗


## 📋 职责

布局 inflate 回调。

## 📖 类说明

Callback for hooking layouts. Such callbacks can be passed to {@link XResources#hookLayout} and its variants.

## 🔑 公开 API / 方法

```java
public int compareTo(XC_LayoutInflated other)
protected void call(Param param)
public abstract void handleLayoutInflated(LayoutInflatedParam liparam)
public int getId()
public XC_LayoutInflated getCallback()
public void unhook()
public View view
public ResourceNames resNames
public String variant
public XResources res
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
