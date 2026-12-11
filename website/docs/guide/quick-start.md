# ⚡ 快速开始

从零到装好 LSPosed 并启用第一个模块,只需 6 步。

## 📋 前置条件

- ✅ 已 root 的 Android 设备(Android 8.1 ~ 14)
- ✅ 已安装 [Magisk v24+](https://github.com/topjohnwu/Magisk)
- ✅ (Riru flavor)已安装 [Riru v26.1.7+](https://github.com/RikkaApps/Riru/releases/latest)
- ✅ PC 装好 `adb`

## 🪜 步骤

### 1️⃣ 下载 LSPosed

- 稳定版:[GitHub Releases](https://github.com/LSPosed/LSPosed/releases/latest)
- Canary / Debug:[GitHub Actions](https://github.com/LSPosed/LSPosed/actions/workflows/core.yml?query=branch%3Amaster)

两个 flavor:`Riru` 与 `Zygisk`,按你的 Magisk 环境选其一(见 [Riru vs Zygisk](./riru-vs-zygisk.md))。

### 2️⃣ 在 Magisk 里安装模块

把下载的 zip 推到设备,在 Magisk app → 模块 → 从存储安装,选中 zip。

```bash
adb push lsposed-xxxx-xxxx-release.zip /data/local/tmp/
```

### 3️⃣ 重启

```bash
adb reboot
```

重启后 LSPosed 即注入 zygote。

### 4️⃣ 打开 Manager

LSPosed Manager 不会出现在启动器,从**通知栏**点 LSPosed 通知进入(通知也可在设置里隐藏)。

### 5️⃣ 启用模块

- Manager → 模块 → 选中你要的 Xposed 模块 → 启用。
- 进入模块详情 → **作用域(scope)** → 勾选目标 app。

### 6️⃣ 重启目标 app 使其生效

scope 改动只对**新启动**的进程生效,需强停目标 app 再打开:

```bash
adb shell am force-stop com.target.app
```

再次打开目标 app,模块的 hook 即生效。

## 🧪 验证生效

抓 logcat 看模块是否被加载(模块通常会打日志):

```bash
adb logcat | grep -i xposed
```

不生效?见 [日志与排障](./troubleshooting.md)。

## 📚 下一步

- [🧩 启用模块(详解)](./enable-module.md)
- [🎯 作用域](./scope.md)
- [🤖 HookBridge:让 AI 下发动态 hook](../hookbridge/introduction.md)
