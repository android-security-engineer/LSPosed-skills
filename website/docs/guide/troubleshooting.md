# 🐛 日志与排障

## 📜 抓日志

### Manager 内

Manager → 日志页,实时查看 LSPosed 与模块日志,可导出文件。适合快速排查。

### adb logcat

```bash
# LSPosed 框架日志
adb logcat -s LSPosedService:V LSPosed:V

# HookBridge 事件流
adb logcat -s HookBridge:I

# 模块自己的 tag(替换为模块日志 tag)
adb logcat | grep -i <moduleTag>
```

## 🩺 排查清单

### 模块不生效

1. ✅ 模块已**启用**(Manager 开关)。
2. ✅ 目标 app 在**作用域**内被勾选。
3. ✅ 目标 app 已**强停并重开**(scope 只对新进程生效)。
4. ✅ 设备**已重启**(LSPosed 注入需要重启后生效)。
5. ✅ flavor 与 Magisk 环境匹配(开了 Zygisk 用 Zygisk flavor)。

### hook 加载但方法不命中

- 方法签名(`params` 类型)写错。
- 类被混淆,类名/方法名变了。
- 目标方法被 ART **内联**,hook 失效 → LSPosed 的 `dex2oat` 控制与 `PrebuiltMethodsDeopter` 负责去内联,确认 daemon 的 dex2oat 服务正常。见 [dex2oat 模块](../modules/dex2oat.md)。

### 模块崩溃

抓完整堆栈:
```bash
adb logcat -d | grep -A 30 "AndroidRuntime"
```
模块自身 bug,联系模块作者。

### daemon 起不来

- Magisk 模块被禁用。
- `/data/adb/lspd/` 权限/SELinux context 异常。
- 看 `LSPosedService` tag 日志。

## 🐞 报 bug

> ⚠️ 项目只接受来自**最新 debug 构建**的 bug 报告,且 issue 标题必须是**英文**。

- [GitHub Issues](https://github.com/LSPosed/LSPosed/issues)
- 中文用户请用 [翻译工具](https://www.deepl.com/zh/translator) 写英文标题。

## 📚 相关

- [🧩 启用模块](./enable-module.md)
- [🧪 构建验证](../development/verify.md)

## 📊 排障决策树(ASCII)

```
模块不生效
  │
  ├─ Manager 内能看到模块已启用?
  │     └─ 否 ─▶ 启用模块
  │
  ├─ 目标 app 在作用域内勾选?
  │     └─ 否 ─▶ 勾选 scope + 强停重开
  │
  ├─ 设备重启过(LSPosed 注入生效)?
  │     └─ 否 ─▶ 重启
  │
  ├─ flavor 与 Magisk 环境匹配?
  │     └─ 否 ─▶ 换对应 flavor
  │
  └─ logcat 有模块加载日志?
        ├─ 否 ─▶ 框架未注入,查 daemon/Magisk
        └─ 是但 hook 没命中
              ├─ 方法签名/类名对?
              ├─ 类被混淆?
              └─ 方法被 AOT 内联? ─▶ 查 dex2oat/deopt
```
