# 🧠 core

注入到**每个进程**内的 Xposed 运行时(Java + JNI)。

## 📋 职责

- 提供 Java 入口,被 magisk-loader native 调用。
- 安装引导 hook(类加载、attach、dex 打开、崩溃 dump)。
- 提供经典 Xposed API 与现代 libxposed API 实现。
- native 支撑:hook bridge、dex parser、资源 hook、符号缓存、deopt。

## 📂 关键源文件

### Java 入口
| 文件 | 职责 |
|------|------|
| [`core/src/main/java/org/lsposed/lspd/core/Startup.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/core/Startup.java) ↗ | native 调用的 Java 入口:`initXposed` + `bootstrapXposed` |
| `core/.../core/ApplicationServiceClient.java` | 进程内服务客户端单例 |

### 引导 hook(`hooker/`)
| 文件 | 职责 |
|------|------|
| `LoadedApkCtorHooker` | hook `LoadedApk` 构造器 |
| `LoadedApkCreateCLHooker` | hook `createOrUpdateClassLoaderLocked` |
| `AttachHooker` | hook `ActivityThread.attach`,触发模块加载 |
| `OpenDexFileHooker` | hook `DexFile.openDexFile` 等 |
| `HandleSystemServerProcessHooker` | system_server 入口 |
| `StartBootstrapServicesHooker` | system_server 启动服务 |
| `CrashDumpHooker` | hook `Thread.dispatchUncaughtException` 抓崩溃 |

### 经典 Xposed API(`de/robv/android/xposed/`)
`XposedBridge`、`XposedHelpers`、`XposedInit`、`XC_MethodHook`、`XC_MethodReplacement`、`XSharedPreferences`、`SELinuxHelper`、`XResources` 等。详见 [API 参考](../api/index.md)。

### 新版 libxposed 实现(`impl/`)
`LSPosedBridge`、`LSPosedContext`、`LSPosedHelper`、`LSPosedHookCallback`、`LSPosedRemotePreferences`。

### 工具(`util/`、`deopt/`、`nativebridge/`)
- `LspModuleClassLoader` —— 模块类加载器。
- `PrebuiltMethodsDeopter` / `InlinedMethodCallers` —— 去内联。
- `nativebridge/`:`HookBridge`、`NativeAPI`、`ResourcesHook`、`DexParserBridge`(JNI 桥)。

### native(`core/src/main/jni/`)
`context.cpp`、`native_api.cpp`、`symbol_cache.cpp`、`elf_util.cpp`、`config.cpp`、`jni/hook_bridge.cpp`、`jni/resources_hook.cpp`、`jni/dex_parser.cpp`、`jni/native_api.cpp`。

## 🔑 Startup.java 详解

```java
initXposed(isSystem, processName, appDir, service)  // 初始化服务客户端 + 资源 + deopt
bootstrapXposed()                                    // startBootstrapHook + loadLegacyModules
```

`startBootstrapHook` 按是否 system_server 走不同分支(详见 [启动数据流](../architecture/dataflow.md))。

## 📚 延伸

- [🔄 启动数据流](../architecture/dataflow.md)
- [📚 API 参考](../api/index.md)
- [🌐 libxposed API](../development/libxposed-api.md)

## 📊 core 内部结构(mermaid)

```mermaid
flowchart LR
    subgraph Entry["入口"]
        SU[Startup.java<br/>initXposed/bootstrapXposed]
    end
    subgraph Hookers["引导 hooker/"]
        AH[AttachHooker]
        LAC[LoadedApkCtorHooker]
        LACL[LoadedApkCreateCLHooker]
        ODF[OpenDexFileHooker]
        CDH[CrashDumpHooker]
        HSS[HandleSystemServerProcessHooker]
    end
    subgraph Legacy["经典 API de.robv"]
        XB[XposedBridge]
        XH[XposedHelpers]
        XMH[XC_MethodHook]
    end
    subgraph Modern["现代 impl/"]
        LSB[LSPosedBridge]
        LSC[LSPosedContext]
        LSH[LSPosedHelper]
    end
    subgraph Native["nativebridge/ + jni/"]
        HB[HookBridge]
        NA[NativeAPI]
        RH[ResourcesHook]
        DP[DexParserBridge]
    end
    subgraph Deopt["deopt/"]
        PMD[PrebuiltMethodsDeopter]
        IMC[InlinedMethodCallers]
    end
    SU --> Hookers
    SU --> Deopt
    Hookers --> Legacy
    Hookers --> Modern
    Modern --> Native
```

## 🔧 startBootstrapHook 分支逻辑

`Startup.startBootstrapHook(boolean isSystem)` 按进程类型装不同 hook:

```mermaid
flowchart TD
    Start[startBootstrapHook isSystem] --> Crash[hook Thread.dispatchUncaughtException<br/>CrashDumpHooker]
    Crash --> Br{isSystem?}
    Br -->|是 system_server| Sys[hook ZygoteInit.handleSystemServerProcess<br/>HandleSystemServerProcessHooker]
    Br -->|否 app| App[hook DexFile.openDexFile<br/>openInMemoryDexFile<br/>openInMemoryDexFiles<br/>OpenDexFileHooker]
    Sys --> Common[hook LoadedApk 构造器<br/>LoadedApkCtorHooker]
    App --> Common
    Common --> CL[hook createOrUpdateClassLoaderLocked<br/>LoadedApkCreateCLHooker]
    CL --> Att[hook ActivityThread.attach<br/>AttachHooker]
```

## 🧠 LSPosedContext 进程状态

`LSPosedContext` 持有进程级状态,供 core 内各处使用:

| 字段 | 含义 |
|------|------|
| `isSystemServer` | 是否 system_server 进程 |
| `appDir` | 当前 app 目录 |
| `processName` | 当前进程名 |

由 `Startup.initXposed` 在 native 跳转后第一时间设置。
