# 🌱 zygote fork 钩子

`magisk_loader.cpp` 在 zygote fork 时挂钩四个回调:

| 回调 | 时机 |
|------|------|
| `OnNativeForkSystemServerPre` | system_server fork 前 |
| `OnNativeForkSystemServerPost` | system_server fork 后 |
| `OnNativeForkAndSpecializePre` | app 进程 fork 前 |
| `OnNativeForkAndSpecializePost` | app 进程 fork 后 |

在 Post 阶段:加载 core dex、初始化 LSPlant、跳转 Java 入口。详见 [启动数据流](../architecture/dataflow.md)。

## 📚 相关
- [🧲 magisk-loader](../modules/magisk-loader.md)
- [🧲 MagiskLoader 类](../reference/classes/magisk/magisk_loader.md)
