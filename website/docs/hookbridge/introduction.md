# 🎯 HookBridge 介绍

> HookBridge 把 LSPosed 的 hook 能力从「编译期写死」变成「运行时下发」:AI Agent 经 MCP server 对任意被 scope 覆盖的目标 app 实时安装/移除 hook、dump 参数/返回值/堆栈、改写返回值。**Frida 式动态分析交给 AI**。

## 🧩 两部分

- 📦 **module-hookbridge** —— 独立的现代 Xposed 模块(`applicationId=org.lsposed.hookbridge`),装在设备上,运行在目标 app 进程内。
- 🖥️ **tools/mcp-hookbridge** —— PC 端 MCP server(Python),把 `add_hook`/`read_events` 等暴露给 AI Agent。

> ⚠️ HookBridge 是**单独安装**的 Xposed 模块,**不进** LSPosed 刷机包(`zipAll`),需 `adb install` 单独装。**MVP 不改框架核心**(core/daemon/services 一行未动)。

## 🆚 与传统动态 hook 的区别

| 维度 | Frida 等传统方案 | HookBridge |
|------|----------------|------------|
| 注入器 | 需额外注入器(frida-server) | 复用 LSPosed 已有注入 |
| Hook 引擎 | 自带 | 复用 LSPlant(经 libxposed API) |
| 触发方式 | 脚本下发 | JSON 命令 + logcat 事件 |
| AI 接入 | 需自己包一层 | 原生 MCP 工具 |
| 沙箱适应 | 受 app 权限影响 | 特权 binder 通道绕过沙箱 |

## 🤖 让 AI 闭环

典型流程:AI 调 `add_hook` → 用户操作目标 app → AI 调 `read_events` 看命中 → AI 调 `set_return` 改返回值 → 再触发验证。整个动态分析闭环由 AI 驱动。

## 📚 下一步

- [💡 解决了什么问题](./problem.md)
- [🚀 快速开始](./quick-start.md)
- [🛡️ 安全提示](./security.md)
