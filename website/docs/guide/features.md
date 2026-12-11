# ✨ 特性总览

LSPosed 的能力可以拆成下面这些特性卡片。每一条都对应文档站里更详细的页面。

## 🧬 引擎与运行时

- 🧬 **LSPlant Hook 引擎** —— 自研 ART 方法 hook 框架,稳定支持 Android 8.1 ~ 14。详见 [external 模块](../modules/external.md)。
- 🌱 **Zygote 注入** —— 在 zygote fork 时挂钩,一次注入覆盖所有进程。详见 [Zygote 注入](./zygote-injection.md)。
- 🧱 **Riru / Zygisk 双 flavor** —— 两种注入方案任选,适配不同 Magisk 环境。详见 [Riru vs Zygisk](./riru-vs-zygisk.md)。
- 📐 **四架构全覆盖** —— `arm64-v8a` / `armeabi-v7a` / `x86` / `x86_64` 全部编译。
- 🕶️ **隐藏 API 桥接** —— 编译期桩 + 运行时反射桥接,直接引用平台内部类。详见 [hiddenapi 模块](../modules/hiddenapi.md)。
- ⚙️ **自定义 dex2oat 控制** —— 绕过 / 控制 ART 的 AOT 编译,保证 hook 生效。详见 [dex2oat 模块](../modules/dex2oat.md)。

## 🧩 架构与通信

- 🧩 **多进程架构** —— magisk-loader / core / daemon / app 分工清晰。详见 [架构总览](../architecture/overview.md)。
- 👻 **特权守护进程** —— 独立 daemon 负责配置、作用域、dex2oat、日志。详见 [daemon 模块](../modules/daemon.md)。
- 🌉 **Binder AIDL 通信** —— 跨进程契约清晰,注入进程 ↔ daemon ↔ manager。详见 [Binder 通信](../architecture/binder.md)。
- 🛡️ **作用域(scope)控制** —— 精确决定哪些进程被注入。详见 [作用域](./scope.md)。

## 📱 使用与生态

- 📱 **Manager GUI** —— 可视化管理模块、作用域、仓库、日志。详见 [Manager 使用](./manager.md)。
- 📋 **自有模块仓库** —— [Xposed-Modules-Repo](https://github.com/Xposed-Modules-Repo),Manager 内直接浏览安装。详见 [模块仓库](./repo.md)。
- 🌍 **多语言** —— 本地化走 Crowdin,覆盖众多语言。

## 🤖 AI 驱动动态 Hook(扩展)

- 🤖 **HookBridge 模块** —— 把"编译期写死 hook"变成"运行时下发"。详见 [HookBridge 介绍](../hookbridge/introduction.md)。
- 🖥️ **MCP Server** —— 让 AI Agent 经 MCP 协议下发动态 hook。详见 [MCP Server](../hookbridge/mcp-server.md)。

## 🛠️ 开发体验

- 🏗️ **CI/CD** —— GitHub Actions 自动构建,产物含 debug/canary/release。详见 [CI/CD](../deployment/cicd.md)。
- 🌍 **GitHub Pages 文档站** —— 本文档站本身即由 GitHub Actions 部署。详见 [GitHub Pages](../deployment/github-pages.md)。
- 🏷️ **自动版本号** —— `verCode = commit 数 + 4200`,`verName = 最新 tag`。详见 [版本号](../development/versioning.md)。
