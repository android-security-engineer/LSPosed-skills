# 📚 external

Git submodule 集合,LSPosed 依赖的第三方核心库。

## 📦 子模块

| 子模块 | 作用 | 来源 |
|--------|------|------|
| **lsplant** | 核心 ART hook 框架,方法 hook 引擎 | [LSPosed/LSPlant](https://github.com/LSPosed/LSPlant) |
| **dobby** | inline hook 库,LSPlant 兜底/inline 场景 | [jmpews/Dobby](https://github.com/jmpews/Dobby) |
| **fmt** | 现代 C++ 格式化库(日志等) | fmt |
| **cxx** | libc++ | cxx |

## 🔄 初始化

```bash
git submodule update --init --recursive
```

native 构建依赖这些目录,根 `cmaker` 块用 `-DEXTERNAL_ROOT=<rootDir>/external` 传入。

## 🔑 lsplant

LSPosed 的 hook 能力根基。magisk-loader `OnNativeForkSystemServerPost` 里 `lsplant::InitInfo` 初始化,`inline_hooker` 委托 Dobby。详见 [ART Hook 原理](../guide/art-hook.md)。

## 📚 延伸

- [🎨 ART Hook 原理](../guide/art-hook.md)
- [🔨 构建项目](../development/build.md)

## 📊 LSPlant 与 Dobby 关系(mermaid)

```mermaid
flowchart LR
    App[目标方法] -->|ArtMethod entry 替换| LSPlant[LSPlant]
    LSPlant -->|inline 场景兜底| Dobby[Dobby inline hook]
    LSPlant -->|回调| Hooker[XposedHooker<br/>before/after]
    Dobby -.->|同进程| Hooker
```

## 📦 各 submodule 来源

```mermaid
flowchart LR
    LP[lsplant] -->|核心 ART hook| LSPosed
    DB[dobby] -->|inline hook 库| LSPlant
    FMT[fmt] -->|C++ 格式化| NativeLog[日志]
    CXX[cxx/libc++] -->|STL| NativeAll[所有 native<br/>ANDROID_STL=none 用此]
```

`ANDROID_STL=none` 表示不链系统 libc++,改用 `external/cxx` 提供的 libc++,保证版本一致与可移植。
