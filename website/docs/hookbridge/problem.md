# 💡 解决了什么问题

## 🎯 目标

让 AI Agent 在**运行时**对任意目标 app 下发动态 hook,完成动态分析闭环——无需每次改代码重打包模块。

## 🧱 难点:模块在 app 沙箱内

HookBridge 模块运行在**目标 app 进程内**,受该 app 的 UID/SELinux 沙箱约束:

```
传统 socket 方案:
  AI → MCP server → adb → app 进程内 socket server
                              ▲
                              └─ 若 app 无 INTERNET 权限,开不了 socket!
                                "模块内 socket + adb forward" 不通用
```

很多目标 app(尤其系统/无网络权限的 app)没有 `INTERNET` 权限,模块进程内**开不了 socket**,传统的 `socket + adb forward` 通道在这些 app 上直接失效。

## ✅ HookBridge 的解法

复用 LSPosed **既有的特权通道**,不自己开网络端口:

```
命令下发:AI → adb(root) → 写 commands.json 到 daemon 特权目录
                              ▲
                              └─ 模块经 daemon 的 openRemoteFile 只读读取
                                 (绕过 app 沙箱,因为 daemon 是特权进程)

事件回传:模块 → Log.i("HookBridge", json) → logcat
                              ▲
                              └─ 模块进程内唯一免权限的对外事件流
                                 AI 侧用 adb logcat 读取
```

## 📊 通道对比

| 通道 | 方向 | 机制 | 受沙箱限制? |
|------|------|------|------------|
| 命令下发 | PC→模块 | root 写 + `openRemoteFile` 只读 | ❌ 绕过 |
| 事件回传 | 模块→PC | `Log.i` → logcat | ❌ 免权限 |

## 🎯 结论

- 命令文件在**模块自己的** daemon 目录(`org.lsposed.hookbridge`),所有被注入的目标进程共读同一份,靠命令里的 `package` 字段区分给谁。
- logcat 是 Android 动态分析的标准事件通道,也是模块进程内唯一稳定免权限的对外事件流。

详见 [通信通道](./channels.md) 与 [架构设计](./architecture.md)。

## 📚 延伸

- [📡 通信通道](./channels.md)
- [🛡️ 安全提示](./security.md)
