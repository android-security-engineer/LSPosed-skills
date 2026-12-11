# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

LSPosed 是一个 Riru / Zygisk 模块，基于 LSPlant hooking 框架，在 ART 上提供与原版 Xposed API 兼容的方法 hook 能力。整个框架通过 Magisk 注入 zygote，在每个应用/系统进程中加载 Xposed 模块。

## 构建

前置依赖：JDK 17、Android SDK（compileSdk 34、NDK `26.1.10909125`、build-tools `34.0.0`）、CMake 3.22.1+。原生代码通过 NDK/CMake 编译，覆盖 `arm64-v8a`、`armeabi-v7a`、`x86`、`x86_64` 四个 ABI。

**submodule 必须先初始化**（native 代码依赖它们）：
```bash
git submodule update --init --recursive   # external/lsplant, dobby, fmt, cxx
```

**libxposed 依赖需先发布到 mavenLocal**（`libs.libxposed.api`/`interface` 从 mavenLocal 解析，不在公共仓库）。在仓库外 clone 后执行：
```bash
# clone libxposed/api 与 libxposed/service，然后分别：
./gradlew publishToMavenLocal
```

**打包全部 flavor 的 Magisk zip**（CI 使用的主命令，产物在 `magisk-loader/release/`）：
```bash
./gradlew zipAll
```

**单个 flavor / buildType**（flavor = `Riru`/`Zygisk`，buildType = `Debug`/`Release`）：
```bash
./gradlew :magisk-loader:assembleZygiskDebug
./gradlew :app:assembleDebug          # 仅构建 manager APK
```

**Lint**：子项目默认 `abortOnError = true`、`checkReleaseBuilds = false`。运行 `./gradlew :app:lintDebug`。

**Release 签名**：从 `gradle.properties` 读取 `androidStoreFile` / `androidStorePassword` / `androidKeyAlias` / `androidKeyPassword`（本地默认不存在，debug 构建无需）。

本仓库没有 JVM 单元测试套件；验证方式是刷入设备实测。

## 模块结构与运行时架构

这是一个多进程系统，代码分布在若干 Gradle 子模块中，理解它们的边界比理解单个文件更重要：

- **`magisk-loader/`** — Magisk 模块入口（native）。有两个 flavor：`Riru`（`api/riru_main.cpp`）和 `Zygisk`（`api/zygisk_main.cpp`），共用 `src/magisk_loader.cpp`。它在 zygote fork 出 system_server 和每个应用进程时挂钩（`OnNativeForkSystemServerPre/Post`、`OnNativeForkAndSpecializePre/Post`），初始化 LSPlant、加载 core 的 dex，并跳转到 Java 入口。打包时把 `app`（manager APK）、`daemon`、`dex2oat` 及 `magisk_module/` 脚本一起塞进 zip。

- **`core/`** — 注入到每个进程内的 Xposed 运行时（Java + JNI）。
  - `core/src/main/java/org/lsposed/lspd/core/Startup.java` 是 native 层调用的 Java 入口：`initXposed()` 初始化服务客户端与资源，`bootstrapXposed()` 安装一组关键 hook（见 `hooker/` 下的 `LoadedApkCtorHooker`、`AttachHooker`、`OpenDexFileHooker` 等）并加载 legacy 模块。
  - `de/robv/android/xposed/` 是面向模块的经典 Xposed API 兼容层（`XposedBridge`、`XposedHelpers` 等）。
  - `org/lsposed/lspd/impl/` 是新版 libxposed API 的实现。
  - `core/src/main/jni/` 含 hook bridge、dex parser、资源 hook、符号缓存等 native 支撑。

- **`daemon/`** — 独立的特权守护进程（打包为 `daemon.apk`，`applicationId=org.lsposed.daemon`），入口 `Main.java` → `ServiceManager.start()`。`service/` 下是框架的“大脑”：`ConfigManager`（模块启用状态/作用域）、`PackageService`、`ActivityManagerService`、`LSPManagerService`（manager UI 的后端）、`BridgeService`（与注入进程通信）、`Dex2OatService`、`LogcatService` 等。注入进程通过 Binder 向 daemon 请求配置和服务。

- **`services/`** — 定义跨进程 Binder 接口的 AIDL 及模型，是 daemon、core、manager 之间的契约：
  - `manager-service/` — `ILSPManagerService.aidl`（manager ↔ daemon）。
  - `daemon-service/` — `ILSPApplicationService`、`ILSPSystemServerService`、`ILSPosedService`、`ILSPInjectedModuleService` 等（注入进程 ↔ daemon）。修改跨进程行为通常要同时改 AIDL、daemon 侧实现、core 侧调用方。

- **`app/`** — LSPosed Manager，用户可见的 GUI（`applicationId=org.lsposed.manager`）。标准 Android 应用：`ui/activity`、`ui/fragment`、`adapters`、`repo/`（模块仓库）。通过 `ILSPManagerService` 与 daemon 交互。

- **`dex2oat/`** — 自定义 `dex2oat` 二进制包装（native，prefab 发布），用于绕过/控制 ART 的 AOT 编译，供 daemon 的 `Dex2OatService` 使用。

- **`hiddenapi/stubs`** — Android 隐藏 API 的编译期桩（`compileOnly`，运行时用系统真实实现）。**`hiddenapi/bridge`** — 反射访问隐藏 API 的桥接。二者让代码能直接引用平台内部类。

- **`external/`** — Git submodule：`lsplant`（核心 ART hook 框架）、`dobby`（inline hook）、`fmt`、`cxx`（libc++）。

### 关键数据流
zygote fork → `magisk-loader` native 挂钩 → 加载 `core` dex → `Startup.initXposed/bootstrapXposed` 安装 hook → 进程内 core 通过 Binder（`services/` 中的 AIDL）向 `daemon` 请求本进程应加载哪些模块及其作用域 → 加载并运行 Xposed 模块。Manager（`app`）是独立 GUI，同样经 Binder 与 daemon 通信来改配置。

## 约定与注意事项

- **版本号自动生成**：`verCode = git commit 数 + 4200`，`verName = 最新 tag`（见根 `build.gradle.kts`，用 jgit 读取）。不要手写版本号。
- **依赖统一走 version catalog**：`gradle/libs.versions.toml`，通过 `libs.*` 引用；子项目间依赖用 typesafe accessor（`projects.core`、`projects.services.daemonService` 等，已启用 `TYPESAFE_PROJECT_ACCESSORS`）。
- **仓库解析被锁定**（`RepositoriesMode.FAIL_ON_PROJECT_REPOS`）：只能在 `settings.gradle.kts` 集中声明仓库，模块内 `repositories {}` 会构建失败。`io.github.libxposed` 只从 mavenLocal 取。
- **注入身份常量**在根 `build.gradle.kts`：`injectedPackageName=com.android.shell`、`injectedPackageUid=2000`、`defaultManagerPackageName=org.lsposed.manager`——通过 `BuildConfig` 下发到各模块，改动会影响注入与鉴权逻辑。
- **native 构建配置**集中在根 `cmaker {}` 块（`external`/`core` 根路径、`ANDROID_STL=none`、注入 AID 等），而非各模块 CMakeLists。
- **Java/源码级别固定为 17**（`sourceCompatibility`/`targetCompatibility`），`hiddenapi` 桩例外（Java 8）。minSdk 27，targetSdk 34。
- **本地化**走 Crowdin（`crowdin.yml`），不要手动编辑 `app` 的非默认语言 `strings.xml`。
- 提 issue/PR 惯例：项目只接受**英文标题**的 issue，且只处理来自最新 debug 构建的 bug 报告（见 README）。
- 许可证 GPL-3.0，新文件请沿用现有源文件顶部的 license header。

## AI / HookBridge（AI Agent 接入）

本仓库额外提供一套让 **AI Agent 运行时驱动动态 Hook** 的能力，用于授权的安全分析/逆向。分两部分：

- **`module-hookbridge/`** — 独立的现代 Xposed 模块（`applicationId=org.lsposed.hookbridge`，已在 `settings.gradle.kts` 注册，但**不进** `magisk-loader` 的 `zipAll` 刷机包，需单独 `adb install`）。它把「编译期写死 hook」变成「运行时下发」：`HookBridgeModule`(入口)→ `HookManager`(轮询命令 + 反射 `api.hook` + 事件上报) → `UniversalHooker`(所有 hook 复用的 `@XposedHooker`) + `ValueDump`(安全 JSON 序列化)。入口清单 `src/main/resources/META-INF/xposed/java_init.list`。
- **`tools/mcp-hookbridge/`** — PC 端 MCP server（Python），把 `add_hook`/`remove_hook`/`set_return`/`read_events` 等暴露为 MCP 工具供 Claude 等客户端调用。

**关键约束(决定了通道选择)**：模块运行在目标 app 进程内、受其沙箱约束，无法开 socket。故：
- **命令下发**复用 LSPosed 特权 binder 通道 `openRemoteFile()`(只读)——PC 用 root 写 `commands.json` 到 daemon 模块目录 `/data/adb/lspd/modules/<userId>/org.lsposed.hookbridge/files/`，模块只读轮询。所有目标进程共读同一文件，靠命令里的 `package` 字段区分。
- **事件回传**走 logcat(`Log.i("HookBridge", json)`)——模块进程内唯一免权限的对外事件流。

构建/验证：`./gradlew :module-hookbridge:assembleDebug`，再 `unzip -l <apk> | grep java_init.list` 确认入口清单进入 APK。细节见 `module-hookbridge/README.md` 与 `tools/mcp-hookbridge/README.md`。
