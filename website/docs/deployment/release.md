# 🚢 发布

## 📦 产物

| 产物 | 位置 | 说明 |
|------|------|------|
| Magisk zip | `magisk-loader/release/` | Riru/Zygisk 各 flavor,`zipAll` 产物,内含 app/daemon/dex2oat/magisk_module |
| Manager APK | app build 输出 | `:app:assembleDebug`/`Release` |
| daemon.apk | daemon build 输出 | 独立守护进程(也打进 zip) |
| HookBridge APK | module-hookbridge build 输出 | 单独 `adb install`,不进 zip |

## 🏷️ 版本

`verCode = commit 数 + 4200`,`verName = 最新 tag`,自动生成。见 [版本号](../development/versioning.md)。

## 📥 获取渠道

- **稳定版**:[GitHub Releases](https://github.com/LSPosed/LSPosed/releases/latest)。
- **Canary / Debug**:仅 [GitHub Actions](https://github.com/LSPosed/LSPosed/actions/workflows/core.yml?query=branch%3Amaster) artifact(需登录下载)。

> 只接受最新 debug 构建的 bug 报告。

## 📚 延伸

- [🏷️ 版本号](../development/versioning.md)
- [📦 安装](../guide/install.md)
