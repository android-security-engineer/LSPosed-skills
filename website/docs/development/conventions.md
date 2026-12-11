# 🗂️ 项目约定

## 📦 依赖管理

- **统一 version catalog**:`gradle/libs.versions.toml`,通过 `libs.*` 引用。
- **typesafe project accessors**:`projects.core`、`projects.services.daemonService` 等(已启用 `TYPESAFE_PROJECT_ACCESSORS`)。

## 🔒 仓库解析锁定

`RepositoriesMode.FAIL_ON_PROJECT_REPOS`:只能在 `settings.gradle.kts` 集中声明仓库,模块内 `repositories {}` 会构建失败。`io.github.libxposed` 只从 mavenLocal 取。

## ☕ Java / 源码级别

- 固定 **Java 17**(`sourceCompatibility`/`targetCompatibility`)。
- `hiddenapi` 桩例外(Java 8)。
- `minSdk 27`,`targetSdk 34`,`compileSdk 34`。

## 🏗️ native 构建

集中在根 `cmaker {}` 块(`external`/`core` 根路径、`ANDROID_STL=none`、注入 AID),而非各模块 CMakeLists。

## 🆔 注入身份常量

根 `build.gradle.kts`:`injectedPackageName=com.android.shell`、`injectedPackageUid=2000`、`defaultManagerPackageName=org.lsposed.manager`,经 BuildConfig 下发,影响注入与鉴权。

## 🌍 本地化

走 [Crowdin](https://lsposed.crowdin.com/lsposed)(`crowdin.yml`),**不要手动编辑** `app` 的非默认语言 `strings.xml`。

## 🏷️ 版本号

`verCode = git commit 数 + 4200`,`verName = 最新 tag`(jgit)。不要手写。详见 [版本号](./versioning.md)。

## 🔍 Lint

`abortOnError = true`、`checkReleaseBuilds = false`。

## 📜 issue / PR

只接受**英文标题**的 issue,且只处理来自**最新 debug 构建**的 bug 报告。

## ©️ 许可证

GPL-3.0,新文件请沿用现有源文件顶部的 license header。

## 📚 延伸

- [🏷️ 版本号](./versioning.md)
- [🔨 构建项目](./build.md)
