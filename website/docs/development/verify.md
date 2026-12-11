# 🧪 构建验证

> 本仓库**没有 JVM 单元测试套件**,验证方式是**刷入设备实测**。

## 🔨 构建产物核对

- `zipAll` 产物在 `magisk-loader/release/`(Magisk zip,内含 app/daemon/dex2oat/magisk_module)。
- Manager APK:`./gradlew :app:assembleDebug`。
- HookBridge APK:`./gradlew :module-hookbridge:assembleDebug`。

## 📦 HookBridge 入口清单验证

```bash
unzip -l module-hookbridge/build/outputs/apk/debug/module-hookbridge-debug.apk \
  | grep META-INF/xposed/java_init.list
```

清单存在 = daemon 能识别为现代模块。

## 📱 刷入实测

```bash
adb install <manager-apk>            # 若需更新 manager
# Magisk 内安装 zip,或:
adb push <zip> /data/local/tmp/
adb reboot
```

## 🧪 验证注入成功

```bash
adb logcat -s LSPosedService:V LSPosed:V
```

看到 daemon 启动与注入日志即框架正常。

## 🤖 HookBridge 闭环验证

见 [HookBridge 快速开始](../hookbridge/quick-start.md):装模块 → 启用 + scope → 启动 MCP server → `add_hook` → `read_events`。

## 📚 延伸

- [🔨 构建项目](./build.md)
- [🐛 日志与排障](../guide/troubleshooting.md)
