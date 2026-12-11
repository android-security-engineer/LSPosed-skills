# 🚀 项目介绍

> LSPosed 是一个 **Riru / Zygisk 模块**,基于自研的 [LSPlant](https://github.com/LSPosed/LSPlant) hooking 框架,在 Android Runtime(ART)上提供与原版 [Xposed](https://github.com/rovo89/XposedBridge) 完全兼容的方法 hook 能力。

## 🎯 它解决什么问题

原版 Xposed(由 rovo89 创建)曾是最流行的 Android 行为修改框架:它让你**不改任何 APK**,只在内存里 hook 方法,就能改变系统和应用的行为。但原版 Xposed 停留在 Dalvik 时代,无法在 Android 8.0 之后的 ART 上稳定运行。

LSPosed 解决了三件事:

- 🧬 **在新时代的 ART 上恢复 Xposed 能力** —— 基于 LSPlant,稳定支持 Android 8.1 ~ 14。
- 🧩 **完全兼容原版 API** —— 老的 Xposed 模块无需改动即可运行,新模块也可用现代 libxposed API。
- 🌱 **借助 Magisk 生态注入** —— 通过 Riru 或 Zygisk 在 zygote 注入,覆盖 system_server 与所有应用进程。

## 🧬 与原版 Xposed 的关系

| 维度 | 原版 Xposed | LSPosed |
|------|------------|---------|
| 运行时 | Dalvik / 早期 ART | 现代 ART(Android 8.1+) |
| 注入方式 | 自带 Xposed Installer | Magisk + Riru/Zygisk |
| Hook 引擎 | 自研 | LSPlant |
| API 兼容 | — | ✅ 兼容原版 + 新增 libxposed |
| 模块生态 | 原版模块 | 同一套模块 + 自有模块仓库 |

## 🤔 适用人群

- 🔍 **安全研究人员 / 逆向工程师** —— 动态分析 app 行为、绕过校验、追踪调用。
- 🧪 **开发者调试** —— 在自有 app 上即时验证逻辑分支而无需重新打包。
- 🛠️ **Xposed 模块作者** —— 编写跨版本、跨 ROM 通用模块。
- 🤖 **AI 安全分析** —— 配合 [HookBridge](../hookbridge/introduction.md),让 AI Agent 运行时下发动态 hook。

## 📚 延伸阅读

- [✨ 特性总览](./features.md)
- [🏗️ 架构总览](../architecture/overview.md)
- [⚡ 快速开始](./quick-start.md)
