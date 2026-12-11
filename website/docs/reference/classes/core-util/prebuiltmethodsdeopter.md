# 🧱 PrebuiltMethodsDeopter

> 包名:`org.lsposed.lspd.deopt`

> 源文件: [`core/src/main/java/org/lsposed/lspd/deopt/PrebuiltMethodsDeopter.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/deopt/PrebuiltMethodsDeopter.java) ↗


## 📋 职责

去内联:deoptBootMethods。

## 🔑 公开 API / 方法

```java
public void deoptMethods(String where, ClassLoader cl)
public void deoptBootMethods()
public void deoptResourceMethods()
public void deoptSystemServerMethods(ClassLoader sysCL)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
