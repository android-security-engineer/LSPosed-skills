# 🚪 HookBridgeModule

> 包名:`org.lsposed.hookbridge`

> 源文件: [`module-hookbridge/src/main/java/org/lsposed/hookbridge/HookBridgeModule.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/module-hookbridge/src/main/java/org/lsposed/hookbridge/HookBridgeModule.java) ↗


## 📋 职责

HookBridge 模块入口。

## 📖 类说明

HookBridge 模块入口(现代 libxposed 模块)。 由 daemon 在每个被 scope 覆盖的目标 app 进程中实例化(入口清单见 META-INF/xposed/java_init.list)。构造签名必须是 {@code (XposedInterface, ModuleLoadedParam)}(校验见 core/.../LSPosedContext.loadModule)。

## 🔑 公开 API / 方法

```java
public void onPackageLoaded(@NonNull PackageLoadedParam param)
```

## 🔗 相关

- [🎯 HookBridge 介绍](../../../hookbridge/introduction.md)
- [🔧 模块实现](../../../hookbridge/module.md)
