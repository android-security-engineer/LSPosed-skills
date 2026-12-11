# 📱 app (LSPosed Manager)

用户可见的 GUI,`applicationId=org.lsposed.manager`。标准 Android 应用。

## 📋 职责

- 可视化管理模块、作用域、仓库、日志、设置。
- 经 Binder `ILSPManagerService` 与 daemon 交互(自身无特权)。
- 提供模块仓库浏览/下载/安装。

## 📂 结构

| 目录 | 内容 |
|------|------|
| `ui/activity` | 各页面 Activity |
| `ui/fragment` | 各 Fragment |
| `adapters` | 列表适配器 |
| `repo/` | 模块仓库网络与数据层 |

> 约 49 个 Java/Kotlin 源文件。

## 🔗 与 daemon 交互

Manager 是普通 app,所有特权操作都委托 daemon:`ILSPManagerService` 是它的后端。鉴权靠 `defaultManagerPackageName` + uid(见 [安全模型](../architecture/security.md))。

## 🌍 本地化

走 [Crowdin](https://lsposed.crowdin.com/lsposed),**不要手动编辑** app 的非默认语言 `strings.xml`。

## 📦 构建

```bash
./gradlew :app:assembleDebug   # 仅构建 Manager APK
```

## 📚 延伸

- [👨‍💻 Manager 使用](../guide/manager.md)
- [👻 daemon 模块](./daemon.md)
- [📜 services 模块](./services.md)

## 📊 Manager 与 daemon 交互(mermaid)

```mermaid
flowchart LR
    subgraph App["app (Manager)"]
        UI[ui/fragment + activity]
        AD[adapters]
        RL[repo/RepoLoader]
        CM[ConfigManager<br/>代理]
        Holder[receivers/LSPManagerServiceHolder]
    end
    UI --> AD
    AD --> CM
    UI --> RL
    CM --> Holder
    Holder -->|ILSPManagerService binder| D[(daemon)]
    RL -->|HTTP| Repo[(Xposed-Modules-Repo)]
```

## 📂 关键文件分类

| 包 | 职责 |
|----|------|
| `ui/activity` | `MainActivity`、`BaseActivity` |
| `ui/fragment` | `HomeFragment`、`ModulesFragment`、`AppListFragment`、`RepoFragment`、`SettingsFragment`、`LogsFragment` 等 |
| `ui/widget` | 自定义 View(`StatefulRecyclerView`、`ExpandableTextView` 等) |
| `adapters` | `ScopeAdapter`(作用域)、`AppHelper` |
| `repo` | `RepoLoader`、`OnlineModule`、`Release` |
| `util` | `ThemeUtil`、`UpdateUtil`、`BackupUtils`、`ModuleUtil` |
| `receivers` | `LSPManagerServiceHolder`(持有 daemon binder) |

详见 [app 类参考](../reference/classes/app/index.md)。
