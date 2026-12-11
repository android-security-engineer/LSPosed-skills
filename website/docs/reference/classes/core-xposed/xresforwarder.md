# ➡️ XResForwarder

> 包名:`android.content.res`

> 源文件: [`core/src/main/java/android/content/res/XResForwarder.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/android/content/res/XResForwarder.java) ↗


## 📋 职责

资源转发器。

## 📖 类说明

Instances of this class can be used for {@link XResources#setReplacement(String, String, String, Object)} and its variants. They forward the resource request to a different {@link android.content.res.Resources} instance with a possibly different ID. &lt;p&gt;Usually, instances aren't created directly but via {@link XModuleResources#fwd}.

## 🔑 公开 API / 方法

```java
public Resources getResources()
public int getId()
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
