# 📦 安装

LSPosed 以 Magisk 模块形式分发,支持 Android 8.1 ~ 14。

## 🧱 两个 flavor

| flavor | 依赖 | 适用场景 |
|--------|------|----------|
| **Riru** | 需先装 [Riru](https://github.com/RikkaApps/Riru/releases/latest) v26.1.7+ | 老环境、未启用 Zygisk |
| **Zygisk** | Magisk 开启 Zygisk 即可 | 推荐,集成度更高 |

> Magisk 已内置 Zygisk,若已开启 Zygisk,**优先选 Zygisk flavor**。详见 [Riru vs Zygisk](./riru-vs-zygisk.md)。

## 📥 获取安装包

- **稳定版**:[GitHub Releases](https://github.com/LSPosed/LSPosed/releases) —— 文件名含 `Riru` / `Zygisk`。
- **Canary / Debug**:仅 [GitHub Actions](https://github.com/LSPosed/LSPosed/actions/workflows/core.yml?query=branch%3Amaster) 产物,需登录 GitHub 下载 artifact。

> ⚠️ 项目只接受来自**最新 debug 构建**的 bug 报告。

## 🪜 安装步骤

1. **(仅 Riru flavor)** 先在 Magisk 安装 Riru 模块并重启。
2. Magisk app → 模块 → 从存储安装 → 选 LSPosed zip。
3. 重启设备。
4. 从通知栏进入 LSPosed Manager。

## 🧩 flavor 与产物对应

LSPosed 打包时两个 flavor 共用 `magisk_loader.cpp`,产物在 `magisk-loader/release/`:

- `LSPosed-vX.X-rXXX-xxxx-release.zip`(Riru)
- `LSPosed-vX.X-rXXX-xxxx-release.zip`(Zygisk)

构建命令见 [构建项目](../development/build.md)。

## ❓ 常见问题

- **装完没通知?** 检查 Magisk 是否生效、是否选错 flavor(开了 Zygisk 却装 Riru flavor 或反之)。
- **Manager 打不开?** 确保 `defaultManagerPackageName=org.lsposed.manager` 与注入身份 `com.android.shell`(uid 2000)未被其它模块干扰。

## 📚 下一步

- [🔄 升级与卸载](./upgrade.md)
- [👨‍💻 Manager 使用](./manager.md)

## 📊 flavor 决策流程(ASCII)

```
                  ┌─ Magisk 已开启 Zygisk? ─┐
                  │                          │
                 是                          否
                  │                          │
                  ▼                          ▼
          装 Zygisk flavor          装 Riru 模块(v26.1.7+)
                  │                          │
                  └──────────┬───────────────┘
                             ▼
                     Magisk 内装 LSPosed zip
                             │
                             ▼
                          重启设备
                             │
                             ▼
                    通知栏进 Manager ✅
```
