# 🖥️ MCP Server

PC 端 MCP server,源码 `tools/mcp-hookbridge/server.py`。把 HookBridge 能力暴露为 MCP 工具供 AI Agent(Claude 等)调用。

## 🔧 技术栈

- Python ≥ 3.10,stdio transport。
- 调 `adb` 子进程与设备交互。
- 命令下发:`su -c` 写 `commands.json`。
- 事件回传:`adb logcat -s HookBridge:I`。

## 🛠️ 暴露的 MCP 工具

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

## 🚀 安装与运行

```bash
cd tools/mcp-hookbridge
python -m venv .venv && . .venv/bin/activate
pip install mcp            # 或 pip install -e .
python server.py           # stdio transport
```

## 🔌 接入 Claude Code

在 MCP 配置(如 `~/.claude.json` 的 `mcpServers`)加入:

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

## 🧪 典型对话流程

1. `add_hook("com.target.app", "com.target.app.LicenseChecker", "isPro", [])`
2. 在设备上操作目标 app 触发该方法
3. `read_events("com.target.app")` → 看到 `event:"call"` 事件(含 `result`)
4. `set_return("com.target.app", "h_com.target.app.LicenseChecker#isPro()", true)` → 强制返回 true
5. 再次触发,`read_events` 确认返回值已被改写

详见 [快速开始](./quick-start.md)。

## 📚 延伸

- [📜 命令协议](./protocol.md)
- [📊 事件格式](./events.md)
- [🚀 快速开始](./quick-start.md)
