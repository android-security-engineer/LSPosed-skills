# 🧱 去内联(deopt)

## ❓ 为什么需要

ART 的 AOT(`dex2oat`)会把短方法内联到调用方,被内联的方法没有独立调用入口,普通方法 hook 命中不到。

## 🛠️ LSPosed 的去内联

- `PrebuiltMethodsDeopter.deoptBootMethods()` —— `Startup.initXposed` 调一次,对引导方法去内联。
- `InlinedMethodCallers` —— 分析内联方法的调用方。
- 自定义 [dex2oat](../modules/dex2oat.md) —— 控制 AOT 策略,避免 hook 目标被优化掉。

## 📚 相关
- [⚙️ dex2oat 模块](../modules/dex2oat.md)
- [🎨 ART Hook 原理](../guide/art-hook.md)
