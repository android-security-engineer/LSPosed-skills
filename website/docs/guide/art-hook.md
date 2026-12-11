# 🎨 ART Hook 原理

## 🧠 ART 是什么

ART(Android Runtime)是 Android 5.0 起的运行时,取代 Dalvik。应用代码先编译成 dex 字节码,运行时 ART 会解释执行 + JIT + AOT 编译成机器码。

一个 Java 方法的"执行入口"在 ART 里由 `ArtMethod` 描述,其中包含指向实际代码的 entry point。

## 🎣 LSPlant 如何 hook

[LSPlant](https://github.com/LSPosed/LSPlant) 是 LSPosed 自研的 ART 方法 hook 引擎。核心思路:

1. **替换 ArtMethod 的 entry** —— 把目标方法的执行入口指向 hook 桩代码。
2. **保留原入口** —— hook 桩可调回原方法,实现 `before`/`after`/替换。
3. **inline hook 兜底** —— 某些场景用 [Dobby](https://github.com/jmpews/Dobby) 做 inline hook(见 `external/dobby`)。

## 🧱 deopt:为什么需要去内联

ART 的 AOT 编译器会把短方法**内联**到调用方,这时被内联的方法没有独立调用入口,普通 hook 命中不到。

LSPosed 用 `PrebuiltMethodsDeopter` 与自定义 `dex2oat` 控制:

- `PrebuiltMethodsDeopter.deoptBootMethods()` —— 启动时对引导方法去内联(见 `Startup.initXposed`)。
- `dex2oat` 模块 —— 控制 AOT 编译策略,避免 hook 被优化掉。见 [dex2oat 模块](../modules/dex2oat.md)。

## 🌱 hook 在内存层

所有 hook 都是改运行时内存里的 ArtMethod / 代码入口,**不修改 dex/apk 文件**。所以禁用模块 + 重启即彻底还原。

## 📚 延伸

- [📚 external 模块(LSPlant/Dobby)](../modules/external.md)
- [⚙️ dex2oat 模块](../modules/dex2oat.md)
- [🧠 core 模块](../modules/core.md)

## 📊 ArtMethod hook 原理(mermaid)

```mermaid
flowchart LR
    subgraph Before["hook 前"]
        AM1[ArtMethod: check]
        AM1 -->|entry point| Code1[原 check 机器码]
        Caller1[调用方] -->|call entry| Code1
    end
    subgraph After["hook 后 (LSPlant)"]
        AM2[ArtMethod: check]
        AM2 -->|entry point 被替换| Hook[hook 桩<br/>before/after 回调]
        Hook -->|调回原入口| Code2[原 check 机器码]
        Caller2[调用方] -->|call entry| Hook
    end
```

## 🔧 LSPlant 初始化(在 magisk-loader)

```cpp
lsplant::InitInfo initInfo{
    .inline_hooker = [](auto target, auto caller) {
        void* backup = nullptr;
        DobbyHook(target, caller, &backup);  // inline hook 兜底
        return backup;
    },
    .build_id_index = ...,   // ART 版本定位
    .art_symbol = ...,       // ART 内部符号
};
lsplant::Init(env, initInfo);
```

LSPlant 在不同 Android 版本上通过 `build_id` 与 ART 内部符号定位 `ArtMethod` 布局,做版本兼容。

## 🧱 内联问题与 deopt

```mermaid
flowchart TD
    AOT[AOT 编译: dex2oat] --> Inline{短方法内联?}
    Inline -->|是| Inlined[方法被内联进调用方<br/>无独立调用入口]
    Inline -->|否| Normal[正常方法,有 entry]
    Inlined --> Hook1[普通 hook 失败<br/>调用方直接跑内联代码]
    Normal --> Hook2[LSPlant 替换 entry<br/>hook 成功]
    Inlined --> Deopt[PrebuiltMethodsDeopter.deoptBootMethods<br/>+ 自定义 dex2oat 控制编译]
    Deopt --> DeInlined[去内联:恢复独立入口]
    DeInlined --> Hook3[hook 成功]
```
