# 🪝 UniversalHooker

> 包名:`org.lsposed.hookbridge`

> 源文件: [`module-hookbridge/src/main/java/org/lsposed/hookbridge/UniversalHooker.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/module-hookbridge/src/main/java/org/lsposed/hookbridge/UniversalHooker.java) ↗


## 📋 职责

通用 Hooker,转发回调。

## 📖 类说明

通用 Hooker:所有被动态安装的 hook 都复用这一个类。 现代 libxposed API 要求 Hooker 类带 {@link XposedHooker} 注解,并提供 public static 的 {@link BeforeInvocation} / {@link AfterInvocation} 方法(参数校验见 core/.../LSPosedBridge.doHook)。这里把回调转交给 {@link HookManager},由它按 {@code callback.getMember()} 反查对应的 hookId、执行返回值覆盖并上报事件。

## 🔑 公开 API / 方法

```java
public void before(XposedInterface.BeforeHookCallback callback)
public void after(XposedInterface.AfterHookCallback callback)
```

## 🔗 相关

- [🎯 HookBridge 介绍](../../../hookbridge/introduction.md)
- [🔧 模块实现](../../../hookbridge/module.md)
