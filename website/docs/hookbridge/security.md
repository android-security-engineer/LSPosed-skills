# 🛡️ HookBridge 安全提示

> HookBridge 提供**任意方法 hook 与返回值改写**能力。仅用于**授权的**安全分析、逆向研究、CTF 与自有 app 调试。

## ✅ 授权使用场景

- 🔍 你有权测试的自有 app 调试。
- 🧪 授权的安全研究 / 渗透测试。
- 🚩 CTF 竞赛解题。
- 📖 逆向学习(对自有或获授权的目标)。

## ⚠️ 注意事项

- 🎯 **scope 谨慎**:启用 HookBridge 后,只对自己有权测试的目标勾选 scope。
- 🔑 **命令文件需 root**:`commands.json` 在 daemon 特权目录,PC 侧用 `su -c` 写。LSPosed 环境必然已 root。
- 📤 **事件可能含敏感数据**:`call` 事件会 dump 方法的 `this`/`args`/`result` 反射字段,可能包含密码、token、个人信息。**注意脱敏**,不要把含敏感数据的事件日志随意公开。
- 🧯 **hooker 异常吞掉**:`UniversalHooker` 会吞掉 hooker 内异常避免影响目标 app,但 `set_return` 的 `coerce` 失败可能让框架类型校验拒绝,目标方法可能未按预期跳过——以 `call` 事件的 `result` 实际值为准。

## 🚧 已知局限

- ⏱️ 命令轮询约 `800ms` 延迟。
- 📊 高频调用事件走 logcat 可能被限流/丢,分析高频方法时注意。
- 🧩 仅支持经 libxposed API 可 hook 的 Java 方法(Java/Native 方法均可,但极底层 native 函数不在 LSPlant 方法 hook 范围)。

## 📚 延伸

- [🎯 HookBridge 介绍](./introduction.md)
- [📡 通信通道](./channels.md)
