# 🧬 引导 hook 链

`Startup.startBootstrapHook` 安装的一组关键 hook,是 Xposed 运行时扎根每个进程的基础。

## 🔗 hook 清单

| Hooker | 目标 | 作用 |
|--------|------|------|
| `CrashDumpHooker` | `Thread.dispatchUncaughtException` | 抓崩溃堆栈到日志 |
| `HandleSystemServerProcessHooker` | `ZygoteInit.handleSystemServerProcess` | system_server 入口 |
| `OpenDexFileHooker` | `DexFile.openDexFile/openInMemoryDexFile` | 接管 dex 加载(仅非 system) |
| `LoadedApkCtorHooker` | `LoadedApk` 构造器 | 拿到 apk 信息 |
| `LoadedApkCreateCLHooker` | `LoadedApk.createOrUpdateClassLoaderLocked` | 接管 ClassLoader 创建,挂载模块 |
| `AttachHooker` | `ActivityThread.attach` | 触发模块加载请求 |

## 🧭 分支

`startBootstrapHook(isSystem)` 按 `isSystem` 走不同分支:system_server 走 `handleSystemServerProcess`,普通 app 走 `openDexFile` 系列。两者都装 `LoadedApk` 与 `attach` hook。

## 📚 相关
- [🚀 Startup](../reference/classes/core-util/startup.md)
- [🔄 启动数据流](../architecture/dataflow.md)
