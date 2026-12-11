# 🏷️ 版本号

LSPosed 的版本号**自动生成**,不要手写。

## 📐 规则

- `verCode = git commit 数(相对 origin/master) + 4200`
- `verName = 最新 tag(去掉前导 v)`

## 🛠️ 实现

根 `build.gradle.kts` 用 `lsplugin.jgit` 插件:

```kotlin
val repo = jgit.repo()
val commitCount = (repo?.commitCount("refs/remotes/origin/master") ?: 1) + 4200
val latestTag = repo?.latestTag?.removePrefix("v") ?: "1.0"
val verCode by extra(commitCount)
val verName by extra(latestTag)
```

## 📦 下发

`verCode`/`verName` 作为 `ApplicationDefaultConfig` 的 `versionCode`/`versionName` 下发给 `app`、`daemon`、`module-hookbridge` 等 application 模块。

## 🔍 如何确认版本

```bash
git log --oneline origin/master | wc -l   # commit 数(近似)
git describe --tags                        # 最新 tag
```

## 📚 延伸

- [🗂️ 项目约定](./conventions.md)
- [🚢 发布](../deployment/release.md)

## 📊 版本号生成流程(mermaid)

```mermaid
flowchart LR
    Git[(git 仓库)] --> J[jgit plugin]
    J --> CC[commitCount origin/master + 4200]
    J --> LT[latestTag 去前导 v]
    CC --> VC[verCode]
    LT --> VN[verName]
    VC --> BC[BuildConfig.versionCode]
    VN --> BC2[BuildConfig.versionName]
    BC --> APK[app/daemon/module-hookbridge APK]
    BC2 --> APK
```
