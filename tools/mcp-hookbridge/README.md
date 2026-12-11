# mcp-hookbridge

驱动 LSPosed **HookBridge** 模块的 PC 端 MCP server,让 AI Agent(Claude 等 MCP 客户端）
在运行时对目标 app 下发动态 hook、dump 参数/返回值/堆栈、改写返回值——Frida 式动态分析交给 AI。

配套设备侧模块见仓库的 [`module-hookbridge/`](../../module-hookbridge/README.md)。

## 通信架构

```
AI Agent (MCP client)
  │  MCP 工具: add_hook / read_events / set_return ...
  ▼
本 server (Python, 调 adb 子进程)
  │  命令下发: root adb 写                     ▲ 事件回传: adb logcat -s HookBridge:I
  │  /data/adb/lspd/modules/0/                 │ (模块用 Log.i 打 JSON 事件)
  │  org.lsposed.hookbridge/files/commands.json│
  ▼                                            │
设备: daemon(特权,openRemoteFile 只读代读)──► 目标 app 进程内的 HookBridge 模块
```

- **命令下发**走 `openRemoteFile`:模块进程被目标 app 沙箱限制、无法开 socket,而 daemon 的
  `openRemoteFile` 能只读读取 Magisk 特权目录 `/data/adb/lspd/modules/...`,绕过沙箱。PC 侧用
  `su -c` 写该文件(LSPosed 环境必然已 root)。
- **事件回传**走 logcat:`openRemoteFile` 只读,不能写回;logcat 是模块进程内唯一免权限的对外
  事件流,也是 Android 动态分析的标准事件通道。

> 命令文件是**模块自己的** daemon 目录(`org.lsposed.hookbridge`),所有被注入的目标进程共读
> 同一文件,靠命令里的 `package` 字段区分给谁。

## 前置条件

1. 设备已 root,装好 Magisk + LSPosed(Riru 或 Zygisk),`adb` 在 PATH 中。
2. 已安装并在 LSPosed manager 中**启用 HookBridge 模块**,并给目标 app 勾选 scope。
3. Python ≥ 3.10。

## 安装 / 运行

```bash
cd tools/mcp-hookbridge
python -m venv .venv && . .venv/bin/activate
pip install mcp            # 或 pip install -e .
python server.py           # stdio transport
```

### 接入 Claude Code / MCP 客户端

在 MCP 配置(如 `~/.claude.json` 的 `mcpServers`）中加入:

```json
{
  "mcpServers": {
    "hookbridge": {
      "command": "python",
      "args": ["/绝对路径/tools/mcp-hookbridge/server.py"]
    }
  }
}
```

## 暴露的 MCP 工具

| 工具 | 说明 |
|------|------|
| `list_devices()` | 列出 adb 设备 |
| `select_device(serial)` | 多设备时选定目标 |
| `add_hook(package, class_name, method_name, param_types=[])` | 安装 hook;构造器用 `method_name="<init>"` |
| `remove_hook(package, hook_id)` | 移除 hook |
| `set_return(package, hook_id, value)` | 覆盖返回值(命中即跳过原方法) |
| `clear_return(package, hook_id)` | 取消返回值覆盖 |
| `list_hooks(package=None)` | 查看本会话已下发命令 |
| `read_events(package=None, limit=200)` | 读取并解析 HookBridge 事件(logcat) |
| `reset_commands(package=None)` | 清空命令记录并重写 commands.json |

## 典型对话流程

1. `add_hook("com.target.app", "com.target.app.LicenseChecker", "isPro", [])`
2. 在设备上操作目标 app 触发该方法
3. `read_events("com.target.app")` → 看到 `event:"call"` 事件(含 `result`)
4. `set_return("com.target.app", "h_com.target.app.LicenseChecker#isPro()", true)` → 强制返回 true
5. 再次触发,`read_events` 确认返回值已被改写

## 事件 JSON 格式

```jsonc
// 方法命中
{ "event": "call", "hookId": "h_...#isPro()", "package": "com.target.app",
  "ts": 1719800000000, "tid": 123,
  "this": { "__class__": "...", /* 反射字段 */ },
  "args": [ /* ValueDump 序列化 */ ],
  "result": true }                       // 或 "throwable": {"class":..,"message":..}

{ "event": "ack",   "op": "add_hook", "hookId": "h_...", ... }   // 命令已执行
{ "event": "error", "op": "add_hook", "message": "...", ... }    // 命令失败
{ "event": "package_loaded", "package": "com.target.app", ... }  // 模块在目标进程就绪
```

## 局限与增强(Phase 2)

- 命令轮询约 800ms;事件走 logcat,高频调用可能被限流/丢弃 → 模块侧后续加采样/限流。
- 低延迟双向流可在 `services/daemon-service` 新增 AIDL + daemon 侧 `LocalServerSocket`,
  经 `adb forward` 暴露(侵入框架核心,非当前 MVP 范围)。
