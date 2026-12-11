# 🔄 升级与卸载

## ⬆️ 升级

升级就是在 Magisk 里覆盖安装新版 zip:

1. 下载新版 LSPosed zip(见 [安装](./install.md))。
2. Magisk app → 模块 → 从存储安装 → 选新 zip(无需先卸载旧版)。
3. 重启设备。

### 配置与作用域是否保留

✅ **保留**。daemon 的配置存在 SQLite(`ConfigManager`),路径在 `/data/adb/lspd/` 下,升级模块不会清这部分数据。已启用的模块、scope 勾选、Manager 设置都会延续。

## ⬇️ 卸载

在 Magisk 模块列表里点删除,然后重启。重启后 zygote 不再被注入,所有 hook 失效,系统恢复原状。

> 因为 Xposed 式 hook 全在**内存**里,卸载 + 重启即彻底还原,不残留任何 APK 改动。

## 🔙 回滚

回退到旧版:卸载新版 → 重启 → 安装旧版 zip → 重启。不建议跨大版本直接覆盖回滚,优先卸载干净。

## ⚠️ 注意事项

- 升级后 **必须重启**,否则旧 hook 仍在内存、新版未加载。
- daemon 数据库格式若跨版本变更,新版会自动 migrate,但回滚到更旧版可能不兼容。
- 升级 Magisk 主版本后,确认 Riru/Zygisk 仍正常,再升级 LSPosed。

## 📚 相关

- [📦 安装](./install.md)
- [🐛 日志与排障](./troubleshooting.md)
