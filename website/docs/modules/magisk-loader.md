# 🧲 magisk-loader

Magisk 模块入口(native),LSPosed 注入 zygote 的起点。

## 📋 职责

- 在 zygote fork system_server / app 进程时挂钩。
- 初始化 LSPlant、加载 core 的 dex、跳转 Java 入口。
- 打包 app / daemon / dex2oat 与 magisk_module 脚本进刷机 zip。

## 📂 关键源文件

| 文件 | 职责 |
|------|------|
| [`src/main/jni/api/riru_main.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/api/riru_main.cpp) ↗ | Riru flavor 入口,实现 Riru 模块接口 |
| [`src/main/jni/api/zygisk_main.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/api/zygisk_main.cpp) ↗ | Zygisk flavor 入口,实现 `ZygiskModule` |
| [`src/main/jni/src/magisk_loader.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/src/magisk_loader.cpp) ↗ | 共用核心:`OnNativeForkSystemServerPre/Post`、`OnNativeForkAndSpecializePre/Post`、`LoadDex`、`SetupEntryClass` |
| [`src/main/jni/src/magisk_loader.h`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/src/magisk_loader.h) ↗ | 类声明 |
| [`src/main/jni/src/service.cpp/.h`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/src/service.cpp/.h) ↗ | 与 daemon 的 binder 通信(`RequestSystemServerBinder`/`RequestLSPDex`/`RequestObfuscationMap`) |
| [`src/main/jni/src/config_impl.h`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/src/config_impl.h) ↗ | `ConfigBridge` 实现(混淆 map 等) |
| [`src/main/jni/include/loader.h`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/include/loader.h) ↗ | `Loader` 抽象基类 |
| [`src/main/jni/template/loader.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/src/main/jni/template/loader.cpp) ↗ | 模板 |

## 🔑 关键函数

### `MagiskLoader::LoadDex`
用 `InMemoryDexClassLoader` 把 core dex 加载进内存,挂到 `getSystemClassLoader()` 之下,得到注入用的 ClassLoader。

### `MagiskLoader::OnNativeForkSystemServerPost`
- 向 daemon 请求 system_server binder → application binder。
- 请求 core dex + 混淆 map。
- `LoadDex` + `Service.HookBridge(*this, env)` 初始化 LSPlant(inline_hooker 委托 Dobby)。
- 跳转 Java 入口(`GetEntryClassName` 返回混淆后的 `org.lsposed.lspd.Main`)。

### `GetEntryClassName`
从 `ConfigBridge::obfuscation_map()` 取混淆后的入口类名,避免被静态检测。

## 🧱 flavor 共用

Riru/Zygisk 入口只负责"被 zygote 加载",真正的 fork 钩子逻辑都在 `magisk_loader.cpp`,两个 flavor 走同一份代码。

## 📦 构建产物

`magisk-loader/release/` 下的 Magisk zip(`zipAll` 产物),内含 app、daemon、dex2oat、magisk_module 脚本。

## 📚 延伸

- [🌱 Zygote 注入](../guide/zygote-injection.md)
- [🔄 启动数据流](../architecture/dataflow.md)
- [🧱 Riru vs Zygisk](../guide/riru-vs-zygisk.md)

## 📊 flavor 与共用代码(mermaid)

```mermaid
flowchart TB
    subgraph RiruFlavor["Riru flavor"]
        R[riru_main.cpp<br/>实现 Riru 模块接口]
    end
    subgraph ZygiskFlavor["Zygisk flavor"]
        Z[zygisk_main.cpp<br/>实现 ZygiskModule]
    end
    subgraph Shared["共用核心"]
        ML[magisk_loader.cpp<br/>MagiskLoader]
        SVC[service.cpp<br/>binder 通信]
        CFG[config_impl.h<br/>ConfigBridge]
    end
    R --> ML
    Z --> ML
    ML --> SVC
    ML --> CFG
    ML -->|OnNativeFork*| Hooks[fork 钩子]
```

## 🔧 LoadDex 关键实现

`magisk_loader.cpp::LoadDex` 用 `InMemoryDexClassLoader` 从内存 ByteBuffer 加载 core dex:

```cpp
auto dex_buffer = env->NewDirectByteBuffer(dex.data(), dex.size());
auto my_cl = JNI_NewObject(env, in_memory_classloader, initMid,
                           dex_buffer, sys_classloader);
inject_class_loader_ = JNI_NewGlobalRef(env, my_cl);
```

dex 不落盘,降低被静态扫描与篡改的风险。

## 🔧 OnNativeForkSystemServerPost 关键步骤

```mermaid
sequenceDiagram
    participant ML
    participant S as Service
    participant D as daemon
    ML->>S: instance()
    S->>D: RequestSystemServerBinder
    D-->>S: system_server_binder
    S->>D: RequestApplicationBinderFromSystemServer
    D-->>S: application_binder
    S->>D: RequestLSPDex(next_binder)
    D-->>S: (dex_fd, size)
    ML->>ML: LoadDex(PreloadedDex(dex_fd, size))
    S->>D: RequestObfuscationMap
    D-->>S: obfs_map
    ML->>ML: ConfigBridge.obfuscation_map(move(obfs_map))
    S->>ML: HookBridge(*this, env) → Init LSPlant
    ML->>ML: SetupEntryClass → 跳转 Java Main
```

## 🆔 UID 过滤常量

`magisk_loader.cpp` 定义了一系列 UID 边界,用于决定哪些进程被注入:

```cpp
constexpr int FIRST_ISOLATED_UID = 99000;
constexpr int LAST_ISOLATED_UID = 99999;
constexpr int FIRST_APP_ZYGOTE_ISOLATED_UID = 90000;
constexpr int LAST_APP_ZYGOTE_ISOLATED_UID = 98999;
constexpr int SHARED_RELRO_UID = 1037;
constexpr int PER_USER_RANGE = 100000;
constexpr uid_t kAidInjected = INJECTED_AID;  // 2000
constexpr uid_t kAidInet = 3003;
```

这些常量在 `OnNativeForkAndSpecializePost` 里决定是否 `skip_`(跳过注入),如 isolated 进程通常不注入。
