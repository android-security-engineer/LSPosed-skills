# 🔗 AttachHooker

> 包名:`org.lsposed.lspd.hooker`

> 源文件: [`core/src/main/java/org/lsposed/lspd/hooker/AttachHooker.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/hooker/AttachHooker.java) ↗


## 📋 职责

hook ActivityThread.attach,触发加载作用域内模块。

## 🔑 公开 API / 方法

```java
public void afterHookedMethod(XposedInterface.AfterHookCallback callback)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
