# 👨‍💻 Manager 使用

LSPosed Manager(`applicationId=org.lsposed.manager`)是用户可见的 GUI,经 Binder `ILSPManagerService` 与 daemon 通信。从通知栏进入。

## 📄 主页

显示框架状态:已注入的 API 版本、LSPlant 版本、当前 flavor(Riru/Zygisk)、Android 版本。提供快捷入口。

## 🧩 模块列表

- 列出所有已安装的 Xposed 模块。
- 每个模块可**启用/禁用**开关。
- 点进模块 → 详情页。

## 📋 模块详情

- 模块描述、版本、作者。
- **作用域(scope)** 入口:勾选要 hook 的目标 app。
- 模块自带的设置页(若模块提供)。
- 重新加载/重启目标 app 的快捷操作。

## 🎯 作用域页

勾选哪些 app 进程被该模块注入。是 [scope](./scope.md) 的可视化编辑器。改动需重启目标 app 生效。

## 📦 仓库

浏览 [Xposed-Modules-Repo](https://github.com/Xposed-Modules-Repo) 内的模块,一键下载安装。见 [模块仓库](./repo.md)。

## 📜 日志

- 实时查看 LSPosed 与模块日志(等价 `adb logcat` 过滤)。
- 可导出日志文件供 bug 报告。
- 见 [日志与排障](./troubleshooting.md)。

## ⚙️ 设置

- 全局开关(详细日志、状态通知)。
- 守护进程相关选项。
- 关于 / 版本信息。

## 📚 相关

- [🎯 作用域](./scope.md)
- [🧩 启用模块](./enable-module.md)
