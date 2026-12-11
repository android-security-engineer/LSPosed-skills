# 📖 术语表

| 术语 | 解释 |
|------|------|
| **ART** | Android Runtime,Android 5.0+ 的运行时,执行 dex 字节码 |
| **LSPlant** | LSPosed 自研的 ART 方法 hook 引擎(external submodule) |
| **Riru** | 注入 zygote 的独立模块,LSPosed 的 flavor 之一 |
| **Zygisk** | Magisk 内置的 zygote 注入机制,LSPosed 的 flavor 之一 |
| **Zygote** | Android 所有应用/system_server 的母进程,fork 出子进程 |
| **Magisk** | Android root + 模块框架,LSPosed 以其模块形式分发 |
| **Xposed** | rovo89 创建的行为修改框架,LSPosed 兼容其 API |
| **模块** | Xposed 模块,一个带 hook 入口的 APK |
| **作用域(scope)** | 模块被注入到哪些进程 |
| **daemon** | LSPosed 特权守护进程(`org.lsposed.daemon`),配置/服务中枢 |
| **Manager** | LSPosed GUI(`org.lsposed.manager`) |
| **hiddenapi** | Android 平台隐藏 API;LSPosed 用 stubs+bridge 引用 |
| **dex2oat** | ART 的 AOT 编译器;LSPosed 自定义版本控制编译 |
| **inline hook** | 直接改函数机器指令的 hook;LSPosed 用 Dobby |
| **deopt** | 去内联,保证被 AOT 内联的方法仍可 hook |
| **binder** | Android IPC 机制;LSPosed 跨进程通信基础 |
| **openRemoteFile** | daemon 提供的特权只读文件通道,绕过 app 沙箱 |
| **libxposed** | 现代 Xposed API(`io.github.libxposed.api`),注解式 |
| **HookBridge** | LSPosed 扩展模块,让 AI 运行时下发动态 hook |
| **MCP** | Model Context Protocol,AI Agent 与工具交互的协议 |

## 📚 延伸

- [🔗 相关项目](./projects.md)
- [❓ FAQ](./faq.md)
