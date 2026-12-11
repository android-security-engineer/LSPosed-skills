# 🧩 启用模块

启用一个 Xposed 模块并让其生效的完整流程。

## 🪜 步骤

1. **安装模块 APK** —— 普通 `adb install` 或 Manager 仓库内安装均可。模块本身就是一个带 Xposed 入口的 APK。
2. **Manager → 模块** —— 找到该模块,打开启用开关。
3. **设置作用域** —— 进模块详情 → 作用域 → 勾选目标 app。这一步**必做**,否则模块不会被注入任何进程。见 [作用域](./scope.md)。
4. **强停目标 app** —— scope 只对新进程生效:
   ```bash
   adb shell am force-stop com.target.app
   ```
5. **重新打开目标 app** —— 模块 hook 生效。

## ✅ 验证生效

```bash
adb logcat | grep -iE "xposed|lsposed|<模块tag>"
```

看到模块的加载日志即注入成功。

## ❌ 不生效常见原因

| 现象 | 排查 |
|------|------|
| 完全无日志 | scope 没勾选该 app / 模块未启用 / 没重启目标 app |
| 模块加载但 hook 没命中 | 方法签名写错 / 类被混淆 / 目标方法已被 AOT 内联(见 [dex2oat](../modules/dex2oat.md)) |
| 模块报错崩溃 | 抓 logcat 看堆栈,模块自身 bug |
| 重启设备后失效 | Magisk 模块被禁用 / daemon 未起来 |

## 📚 相关

- [🎯 作用域](./scope.md)
- [🐛 日志与排障](./troubleshooting.md)

## 📊 生效判定流程(ASCII)

```
  装模块 APK
      │
      ▼
 Manager 启用模块? ──否──▶ 不生效
      │是
      ▼
 scope 勾选目标 app? ──否──▶ 不生效
      │是
      ▼
 强停目标 app? ──否──▶ 旧进程,不生效
      │是
      ▼
 重新打开目标 app
      │
      ▼
 logcat 见模块日志? ──否──▶ 查 hook 签名/dex2oat
      │是
      ▼
   hook 生效 ✅
```
