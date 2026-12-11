# 🧱 Riru vs Zygisk

LSPosed 有两个 flavor:`Riru` 与 `Zygisk`。它们只是"如何把代码注入 zygote"的差异,进去后共用同一套 `magisk_loader.cpp` 逻辑。

## 📊 对比

| 维度 | Riru | Zygisk |
|------|------|--------|
| 来源 | RikkaApps 独立模块 | Magisk 内置 |
| 依赖 | 需装 Riru v26.1.7+ | Magisk 开启 Zygisk |
| 原理 | 注入 zygote 的 native 库 | Magisk 提供的注入 API |
| 维护 | 独立项目 | Magisk 团队维护 |
| 推荐度 | 老环境兼容 | ✅ 推荐 |

## 🧭 怎么选

- **Magisk 已开启 Zygisk** → 选 **Zygisk flavor**,无需额外装 Riru。
- **未开 Zygisk / 用老 Magisk** → 装 Riru,选 **Riru flavor**。
- 不确定 → 优先尝试 Zygisk。

## 🔧 代码层面的差异

- [`magisk-loader/src/main/jni/api/riru_main.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/magisk-loader/src/main/jni/api/riru_main.cpp) ↗ —— Riru flavor 入口,实现 Riru 的模块接口。
- [`magisk-loader/src/main/jni/api/zygisk_main.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/magisk-loader/src/main/jni/api/zygisk_main.cpp) ↗ —— Zygisk flavor 入口,实现 Zygisk 的 `ZygiskModule`。
- 两者都委托给 `src/magisk_loader.cpp` 的 `MagiskLoader`(共用 `OnNativeForkSystemServerPre/Post`、`OnNativeForkAndSpecializePre/Post` 等)。

## 📦 安装包选择

下载时文件名标注 flavor,装错 flavor 会不工作。见 [安装](./install.md)。

## 📚 延伸

- [🌱 Zygote 注入](./zygote-injection.md)
- [🧲 magisk-loader 模块](../modules/magisk-loader.md)
- [📦 安装](./install.md)

## 📊 注入路径对比(ASCII)

```
方案 A: Riru flavor
  Magisk ──装──▶ Riru 模块 ──注入──▶ zygote ──加载──▶ magisk-loader(Riru flavor)

方案 B: Zygisk flavor
  Magisk(Zygisk 开) ──注入──▶ zygote ──加载──▶ magisk-loader(Zygisk flavor)

  两条路进去后共用 magisk_loader.cpp 同一套 fork 钩子逻辑
```
