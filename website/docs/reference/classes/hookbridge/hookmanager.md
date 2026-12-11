# 🧠 HookManager

> 包名:`org.lsposed.hookbridge`

> 源文件: [`module-hookbridge/src/main/java/org/lsposed/hookbridge/HookManager.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/module-hookbridge/src/main/java/org/lsposed/hookbridge/HookManager.java) ↗


## 📋 职责

运行时核心:轮询/hook/事件。

## 📖 类说明

HookBridge 的运行时核心。每个被注入的目标 app 进程各持有一份单例。 职责: - 轮询模块自己的 remote 文件 {@code commands.json}(经 daemon 的 openRemoteFile,只读、 绕过 app 沙箱读取 /data/adb/lspd/modules/&lt;userId&gt;/org.lsposed.hookbridge/files/); - 按命令中的 target package 过滤,只执行发给本进程的命令,并按命令 id 去重; - 反射定位方法/构造器 → {@code api.hook(method, UniversalHooker.class)} 动态安装; - 命中时把 args/this/result/throwable 序列化成 JSON,经 {@code Log.i("HookBridge", ...)} 回传

## 🔗 相关

- [🎯 HookBridge 介绍](../../../hookbridge/introduction.md)
- [🔧 模块实现](../../../hookbridge/module.md)
