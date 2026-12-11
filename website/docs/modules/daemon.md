# 👻 daemon

独立的**特权守护进程**(`daemon.apk`,`applicationId=org.lsposed.daemon`),LSPosed 的"大脑"。

## 📋 职责

- 持有 Magisk 特权,管理配置(模块启用/作用域)。
- 为注入进程提供服务(模块查询、远程文件、偏好)。
- 控制 dex2oat、收集日志、发通知。

## 📂 关键源文件

入口 [`daemon/src/main/java/org/lsposed/lspd/Main.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/Main.java) ↗ → `ServiceManager.start()`。

`service/` 下:

| 文件 | 职责 |
|------|------|
| `ServiceManager.java` | 启动并持有各服务,等系统服务就绪 |
| `ConfigManager.java` | 模块/作用域/配置,SQLite 持久化(表 modules/scope/configs) |
| `LSPManagerService.java` | manager UI 后端(`ILSPManagerService` 实现) |
| `LSPosedService.java` | `ILSPosedService` 实现 |
| `LSPApplicationService.java` | 注入进程应用服务(`openRemoteFile` 等) |
| `LSPSystemServerService.java` | system_server 服务 |
| `LSPInjectedModuleService.java` | 注入模块↔daemon |
| `LSPModuleService.java` | 模块服务 |
| `BridgeService.java` | 与注入进程 binder 通信 |
| `PackageService.java` | 包查询(`PackageManager` 代访) |
| `ActivityManagerService.java` | Activity/进程代访 |
| `UserService.java` | 多用户 |
| `PowerService.java` | 重启等 |
| `Dex2OatService.java` | 调用自定义 dex2oat 控制 AOT |
| `LogcatService.java` | 收集/提供日志 |
| `LSPNotificationManager.java` | 通知(manager 入口) |
| `ObfuscationManager.java` | 混淆 map 生成 |
| `ConfigFileManager.java` | 模块文件/入口清单加载(`loadModule` 读 `META-INF/xposed/java_init.list`) |

`util/`:`FakeContext`、`InstallerVerifier`。

## 🔑 ConfigManager

- SQLite 表:`modules`(mid/pkg/apk_path/enabled)、`scope`(mid↔app_pkg_name)、`configs`(模块偏好)。
- 内存缓存:`cachedScope`、`cachedModule`、`cachedConfig`(ConcurrentHashMap)。
- `miscPath`:随机 UUID 目录,设 SELinux `magisk_file`。
- `scopeRequestBlocked`:可拉黑模块的 scope 请求。

## 🔗 与注入进程通信

注入进程通过 `services/daemon-service` 的 AIDL 向 daemon 请求。daemon 返回该进程该加载的模块列表。详见 [Binder 通信](../architecture/binder.md)。

## 📚 延伸

- [📜 services 模块](./services.md)
- [🌉 Binder 通信](../architecture/binder.md)
- [🛡️ 安全模型](../architecture/security.md)

## 📊 daemon 服务架构(mermaid)

```mermaid
flowchart TB
    Main[Main.java] --> SM[ServiceManager.start]
    SM --> Wait[waitSystemService 等系统服务就绪]
    Wait --> Reg[注册各 LSP*Service 到 Binder]
    Reg --> LS[LSPosedService<br/>ILSPosedService]
    Reg --> AS[LSPApplicationService<br/>openRemoteFile 等]
    Reg --> SS[LSPSystemServerService]
    Reg --> MS[LSPManagerService<br/>Manager 后端]
    Reg --> BS[BridgeService]
    Reg --> DO[Dex2OatService]
    Reg --> LC[LogcatService]

    CM[ConfigManager] -->|SQLite| DB[(modules/scope/configs)]
    CM --> Cache[cachedScope<br/>cachedModule<br/>cachedConfig]
    AS --> CM
    MS --> CM
    DO --> D2O[dex2oat 二进制]
    LC --> Log[(logcat)]
```

## 🗄️ ConfigManager 数据模型(mermaid ER)

```mermaid
erDiagram
    modules ||--o{ scope : "mid"
    modules {
        int mid PK
        string module_pkg_name
        string apk_path
        int enabled
    }
    scope {
        int mid FK
        string app_pkg_name
        int enabled
    }
    configs {
        string key
        string value
    }
    modules ||--o{ configs : "模块偏好"
```

## 🔧 缓存刷新机制

`ConfigManager` 用内存缓存避免每次注入查 SQLite:

| 缓存 | 类型 | 刷新触发 |
|------|------|----------|
| `cachedScope` | `Map<ProcessScope, List<Module>>` | `lastScopeCacheTime` 过期 → 异步 `updateCaches` |
| `cachedModule` | `Map<String, Module>` | `lastModuleCacheTime` 过期 |
| `cachedConfig` | `Map<Pair<String,Integer>, Map<String,HashMap>>` | 模块偏好变更 |
| `cacheHandler` | `Handler` | 异步刷新线程 |

`requestModuleCacheTime` / `requestScopeCacheTime` 标记请求刷新,`updateCaches(sync)` 决定同步或异步。

## 🔐 miscPath 创建

```java
miscPath = Paths.get("/data", "misc", UUID.randomUUID().toString());
// 设权限 rwx--x--x
var perms = PosixFilePermissions.fromString("rwx--x--x");
// 设 SELinux context
walkFileTree(miscPath, f -> SELinux.setFileContext(f.toString(), "u:object_r:magisk_file:s0"));
```

随机 UUID 目录 + `magisk_file` SELinux 上下文,隔离模块运行时数据。
