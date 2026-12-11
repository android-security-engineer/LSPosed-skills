# 💥 CrashDumpHooker

> 包名:`org.lsposed.lspd.hooker`

> 源文件: [`core/src/main/java/org/lsposed/lspd/hooker/CrashDumpHooker.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/hooker/CrashDumpHooker.java) ↗


## 📋 职责

hook Thread.dispatchUncaughtException 抓崩溃堆栈。

## 🔑 公开 API / 方法

```java
public void beforeHookedMethod(XposedInterface.BeforeHookCallback callback)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
