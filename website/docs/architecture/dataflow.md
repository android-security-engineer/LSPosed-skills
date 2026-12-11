# 🔄 启动数据流

从 zygote fork 到 Xposed 模块运行的完整时序。

## 📈 时序图

```
zygote
  │  (Magisk/Riru/Zygisk 已注入 magisk-loader)
  │  fork
  ├─────────────────────────────── system_server ─────────┐
  │   1. OnNativeForkSystemServerPre  → Service.InitService
  │   2. OnNativeForkSystemServerPost
  │        ├─ RequestSystemServerBinder
  │        ├─ RequestApplicationBinder
  │        ├─ RequestLSPDex → LoadDex (InMemoryDexClassLoader)
  │        ├─ RequestObfuscationMap → ConfigBridge
  │        ├─ Service.HookBridge(*this, env)  // 初始化 LSPlant
  │        └─ 跳转 Java 入口 Main
  │   3. Startup.initXposed(isSystem=true,...)
  │        └─ bootstrapXposed → startBootstrapHook(isSystem)
  │             ├─ hook ZygoteInit.handleSystemServerProcess
  │             ├─ hook LoadedApk 构造器 / createOrUpdateClassLoaderLocked
  │             └─ hook ActivityThread.attach
  │   4. XposedInit.loadLegacyModules()  // 按 scope 加载 system_server 模块
  │
  └─────────────────────────────── app 进程 ──────────────┐
      1. OnNativeForkAndSpecializePre
      2. OnNativeForkAndSpecializePost
           ├─ 同样加载 core dex / HookBridge / LSPlant
           └─ 跳转 Java 入口
      3. Startup.initXposed(isSystem=false,...)
           ├─ ApplicationServiceClient.Init(service, processName)
           ├─ XposedBridge.initXResources()
           └─ PrebuiltMethodsDeopter.deoptBootMethods()
      4. bootstrapXposed → startBootstrapHook(isSystem=false)
           ├─ hook DexFile.openDexFile / openInMemoryDexFile
           ├─ hook LoadedApk 构造器 / createOrUpdateClassLoaderLocked
           └─ hook ActivityThread.attach
      5. AttachHooker 触发 → 请求 daemon:本进程该加载哪些模块?
      6. daemon 按 (packageName, uid) 查 ConfigManager.scope → 返回模块列表
      7. core 加载每个模块 dex → 调 IXposedHookLoadPackage.handleLoadPackage
      8. 模块 hook 安装完成,目标 app 正常运行但已被 hook
```

## 🔑 关键节点

- **native→Java 跳转**:`magisk-loader` 通过混淆后的类名 `org.lsposed.lspd.Main`(`GetEntryClassName`)反射调 Java 入口。
- **Binder 请求模块**:`AttachHooker` 在 `ActivityThread.attach` 时触发,向 daemon 查询作用域内模块。
- **deopt**:`PrebuiltMethodsDeopter.deoptBootMethods()` 在 `initXposed` 里调一次,保证引导方法可 hook。

## 📚 延伸

- [🏗️ 架构总览](./overview.md)
- [🧲 magisk-loader 模块](../modules/magisk-loader.md)
- [🧠 core 模块 / Startup](../modules/core.md)

## 📊 完整时序(mermaid)

```mermaid
sequenceDiagram
    autonumber
    participant Z as Zygote
    participant ML as magisk-loader
    participant D as daemon
    participant J as core Startup
    participant M as 模块

    Note over Z: Magisk 已注入 magisk-loader
    Z->>ML: fork system_server
    ML->>ML: OnNativeForkSystemServerPre<br/>Service.InitService
    ML->>D: RequestSystemServerBinder
    ML->>D: RequestApplicationBinder
    ML->>D: RequestLSPDex
    ML->>ML: LoadDex (InMemoryDexClassLoader)
    ML->>D: RequestObfuscationMap
    ML->>ML: Service.HookBridge → 初始化 LSPlant
    ML->>J: 跳转 Main(混淆类名)
    J->>J: initXposed(isSystem=true)
    J->>J: bootstrapXposed → startBootstrapHook
    J->>J: hook handleSystemServerProcess<br/>hook LoadedApk 构造器<br/>hook ActivityThread.attach
    J->>J: loadLegacyModules
    J->>D: 查询 system_server 作用域模块
    D-->>J: 模块列表
    J->>M: 加载模块 dex + handleLoadPackage

    Z->>ML: fork app 进程
    ML->>ML: OnNativeForkAndSpecializePre/Post
    ML->>J: 跳转 Main
    J->>J: initXposed(isSystem=false)
    J->>J: ApplicationServiceClient.Init
    J->>J: XposedBridge.initXResources
    J->>J: PrebuiltMethodsDeopter.deoptBootMethods
    J->>J: bootstrapXposed
    J->>J: hook DexFile.openDexFile<br/>hook LoadedApk 构造器<br/>hook ActivityThread.attach
    Note over J: AttachHooker 触发
    J->>D: 查询本进程 (pkg, uid) 作用域
    D-->>J: 模块列表
    J->>M: 加载模块 + handleLoadPackage
```

## 🧬 native→Java 入口跳转细节

`magisk_loader.cpp` 的 `GetEntryClassName()` 返回混淆后的入口类名:

```cpp
std::string GetEntryClassName() {
    const auto &obfs_map = ConfigBridge::GetInstance()->obfuscation_map();
    static auto signature = obfs_map.at("org.lsposed.lspd.core.") + "Main";
    return signature;
}
```

混淆 map 由 daemon 的 `ObfuscationManager` 生成,经 `RequestObfuscationMap` binder 下发,避免入口类名被静态字符串扫描。详见 [入口类混淆](../topics/obfuscation.md)。

## 🔧 LSPlant 初始化(`OnNativeForkSystemServerPost`)

```cpp
lsplant::InitInfo initInfo{
    .inline_hooker = [](auto t, auto r) {
        void* bk = nullptr;
        DobbyHook(t, r, &bk);   // 委托 Dobby 做 inline hook
        return bk;
    },
    // ...其它字段
};
lsplant::Init(env, initInfo);
```

LSPlant 的 `inline_hooker` 回调委托给 [Dobby](https://github.com/jmpews/Dobby),用于 artmethod entry 替换之外的 inline 场景。

## 🧱 deopt 时机

`PrebuiltMethodsDeopter.deoptBootMethods()` 在 `initXposed` 末尾调用一次,针对次级 zygote 已加载的引导方法去内联,确保后续 hook 这些方法时调用入口存在。详见 [去内联](../topics/deopt.md)。
