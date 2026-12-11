# 🧬 什么是 Xposed

## 📖 起源

Xposed 由 [rovo89](https://github.com/rovo89) 创建,是 Android 上最知名的行为修改框架。它的核心理念:

> **不改任何 APK**,在内存中 hook 方法,就能改变系统和应用的行为。

## 💡 它为什么好

- 🧩 **跨版本通用** —— 只要原代码没大改,一个模块适配不同版本甚至不同 ROM。
- ↩️ **可撤销** —— 改动全在内存,禁用模块 + 重启即还原。
- ➕ **可叠加** —— 多个模块改同一处也行,改 APK 只能选一个。
- 🎯 **精准** —— 只 hook 你关心的方法,不影响其它逻辑。

## ⚖️ 与改 APK 对比

| 维度 | 改 APK | Xposed |
|------|--------|--------|
| 持久性 | 永久改文件 | 内存层,可还原 |
| 叠加 | 不行(除非重打包) | 可多模块叠加 |
| 适配 | 每 APK 单独改 | 一份模块跨版本 |
| 风险 | 改坏要重装 | 禁用即恢复 |

## 🔗 LSPosed 的继承

LSPosed 在新时代 ART 上恢复并扩展了 Xposed:

- ✅ 兼容原版 `de.robv.android.xposed` API,老模块零改动运行。
- ➕ 新增现代 [libxposed API](../development/libxposed-api.md)(注解式 Hooker)。
- 🌱 注入方式换成 Magisk + Riru/Zygisk(原版用自带 installer)。

## 📚 延伸

- [🎨 ART Hook 原理](./art-hook.md)
- [🌱 Zygote 注入](./zygote-injection.md)
- [🌉 XposedBridge API](../api/xposedbridge.md)

## 📊 Xposed vs 改 APK(mermaid)

```mermaid
flowchart LR
    subgraph APK["改 APK 方式"]
        A1[原 APK] --> A2[反编译]
        A2 --> A3[改 smali/资源]
        A3 --> A4[重打包签名]
        A4 --> A5[安装修改版]
    end
    subgraph Xposed["Xposed/LSPosed 方式"]
        X1[原 APK 不动] --> X2[zygote 注入]
        X2 --> X3[内存中 hook 方法]
        X3 --> X4[app 行为改变]
        X4 -->|禁用+重启| X5[完全还原]
    end
```
