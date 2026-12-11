# 📑 模块入口清单加载

`ConfigFileManager.loadModule` 读 APK 内入口清单识别模块类型:

- `META-INF/xposed/java_init.list` —— 现代模块(libxposed,如 HookBridge)。
- `assets/xposed_init` —— 经典模块(de.robv API)。

## 📚 相关
- [📁 ConfigFileManager](../reference/classes/daemon-service/configfilemanager.md)
- [🌐 libxposed API](../development/libxposed-api.md)
