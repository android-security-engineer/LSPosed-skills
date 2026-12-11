# 🛡️ 安全模型

## 🆔 注入身份常量

根 `build.gradle.kts` 定义,经 `BuildConfig` 下发到各模块,**改动会影响注入与鉴权**:

| 常量 | 值 | 含义 |
|------|----|------|
| `injectedPackageName` | `com.android.shell` | 注入进程对外表现的包名 |
| `injectedPackageUid` | `2000` | shell uid,daemon 用此身份鉴权 |
| `defaultManagerPackageName` | `org.lsposed.manager` | Manager 包名,用于识别 manager |

## 🏗️ SELinux 与特权

- daemon 跑在特权上下文,可访问 `/data/adb/lspd/`(Magisk 特权目录)。
- 注入进程内的 core 受目标 app 沙箱约束,需经 daemon 代为访问特权资源(`openRemoteFile` 等)。
- `miscPath` 由 daemon 创建并设 SELinux context `u:object_r:magisk_file:s0`。

## 🎯 scope 即授权

作用域决定**哪些进程被注入哪些模块**。daemon 的 `ConfigManager` 用 SQLite 持久化,只有用户在 Manager 勾选的 (模块, app) 对才会生效。未勾选的进程零注入。详见 [作用域](../guide/scope.md)。

## 🔐 鉴权

- Manager ↔ daemon:通过 `defaultManagerPackageName` + uid 校验,只有 Manager 能改配置。
- 注入进程 ↔ daemon:通过注入身份 `com.android.shell`(uid 2000)建立 binder。
- `scopeRequestBlocked`:模块主动请求 scope 时可被用户拉黑(`ConfigManager`)。

## 🤖 HookBridge 的安全考量

HookBridge 提供任意方法 hook + 返回值改写,仅限授权安全分析。详见 [HookBridge 安全提示](../hookbridge/security.md)。

## 📚 延伸

- [🌉 Binder 通信](./binder.md)
- [👻 daemon 模块](../modules/daemon.md)
- [🎯 作用域](../guide/scope.md)

## 📊 权限与沙箱模型(mermaid)

```mermaid
flowchart TB
    subgraph Sandbox["目标 app 沙箱 (uid=app)"]
        Mod[HookBridge 模块 / core]
        Mod -.->|"❌ 无 INTERNET 权限则<br/>开不了 socket"| Net((网络))
    end
    subgraph Priv["daemon 特权 (uid=shell 2000)"]
        CM[ConfigManager]
        ORF[openRemoteFile 只读]
    end
    subgraph MagiskDir["/data/adb/lspd/ (magisk_file SELinux)"]
        DB[(SQLite)]
        Cmds[commands.json]
    end
    PC[PC / AI Agent] -->|root adb 写| Cmds
    Mod -->|openRemoteFile 只读| ORF
    ORF --> Cmds
    Mod -->|Log.i → logcat| Log[(logcat)]
    PC -->|adb logcat 读| Log
    CM --> DB
```

## 🆔 注入身份下发链路

根 `build.gradle.kts` 的常量经 `BuildConfig` 下发到各模块的 `BuildConfig.java`:

```kotlin
val injectedPackageName by extra("com.android.shell")
val injectedPackageUid by extra(2000)
val defaultManagerPackageName by extra("org.lsposed.manager")
```

各 application 子模块在 `build.gradle.kts` 用 `buildConfigField` 读取这些 `extra`,生成 `BuildConfig.INJECTED_PACKAGE_NAME` 等,native 侧用 `INJECTED_AID` 宏(`-DINJECTED_AID=$injectedPackageUid`,见根 `cmaker` 块)。

## 🛡️ SELinux 上下文

- daemon 创建 `miscPath`(`/data/misc/<uuid>/`)并设 `u:object_r:magisk_file:s0`,见 `ConfigManager.updateConfig`。
- 模块目录 `/data/adb/lspd/modules/` 在 Magisk 特权域,daemon 可读写,普通 app 不可见。

## 🎯 scope 即最小权限

`ConfigManager` 的 `scope` 表精确记录 `(module_mid, app_pkg_name, enabled)`。注入进程查询时,daemon 只返回**本进程**该加载的模块——未被勾选的进程零注入、零开销,既是性能优化也是最小权限原则。
