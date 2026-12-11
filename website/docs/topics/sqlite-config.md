# 🗄️ SQLite 配置存储

`ConfigManager` 用 SQLite 持久化配置,数据库在 `/data/adb/lspd/` 下。

## 📋 表

| 表 | 内容 |
|----|------|
| `modules` | mid / module_pkg_name / apk_path / enabled |
| `scope` | mid ↔ app_pkg_name |
| `configs` | 模块偏好(key-value) |

## 📚 相关
- [🗄️ ConfigManager](../reference/classes/daemon-service/configmanager.md)
- [👻 daemon 模块](../modules/daemon.md)
