# 📥 贡献

## 🚀 提 PR

1. Fork 仓库。
2. 满足 [构建项目](./build.md) 前置(submodule + libxposed 到 mavenLocal)。
3. 改动遵循 [项目约定](./conventions.md):新文件加 GPL-3.0 license header、依赖走 version catalog、Java 17 等。
4. `./gradlew zipAll` 或对应模块构建通过。
5. 提 PR,英文描述。

## 🐞 报 bug

> 只接受**英文标题**的 issue,且只处理来自**最新 debug 构建**的 bug 报告。

- [GitHub Issues](https://github.com/LSPosed/LSPosed/issues)
- 抓好日志(见 [日志与排障](../guide/troubleshooting.md))再报。

## 🌍 翻译

在 [Crowdin](https://lsposed.crowdin.com/lsposed) 贡献翻译,不要直接改非默认语言 `strings.xml`。

## 💬 社区

- Telegram:[@LSPosed](https://t.me/s/LSPosed)(不收 bug 报告,bug 走 Issues)。

## ©️ 许可证

GPL-3.0,贡献即默认以同许可证授权。

## 📚 延伸

- [🗂️ 项目约定](./conventions.md)
- [🔨 构建项目](./build.md)
