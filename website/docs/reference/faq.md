# ❓ FAQ

### Q: 支持哪些 Android 版本?
A: Android 8.1 ~ 14。

### Q: 为何需要 root?
A: LSPosed 通过 Magisk 注入 zygote,必须 root + Magisk。

### Q: 模块不生效怎么办?
A: 见 [日志与排障](../guide/troubleshooting.md):检查启用/scope/强停重启/flavor 匹配。

### Q: Riru 还是 Zygisk?
A: Magisk 开了 Zygisk 就选 Zygisk flavor,否则装 Riru 选 Riru flavor。见 [Riru vs Zygisk](../guide/riru-vs-zygisk.md)。

### Q: 如何抓日志?
A: Manager 日志页,或 `adb logcat -s LSPosedService:V LSPosed:V`。

### Q: 能与其它 hook 框架(Frida 等)共存?
A: 一般可以,但同一方法被多个框架 hook 可能冲突,建议分析时只用一套。

### Q: 升级会丢配置吗?
A: 不会,daemon 配置在 `/data/adb/lspd/`,升级不清。见 [升级与卸载](../guide/upgrade.md)。

### Q: HookBridge 是什么?安全吗?
A: AI 驱动的运行时动态 hook 扩展,仅限授权安全分析。见 [HookBridge 安全提示](../hookbridge/security.md)。

### Q: 怎么报 bug?
A: 只接受英文标题 issue + 最新 debug 构建。见 [贡献](../development/contributing.md)。

## 📚 延伸

- [📖 术语表](./glossary.md)
- [🐛 日志与排障](../guide/troubleshooting.md)
