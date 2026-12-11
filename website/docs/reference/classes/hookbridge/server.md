# 🖥️ server

> 源文件: [`tools/mcp-hookbridge/server.py`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/tools/mcp-hookbridge/server.py) ↗


## 📋 职责

PC 端 MCP server。

## 🔑 公开 API / 方法

```python
def _adb(*args: str, input_bytes: Optional[bytes] = None, timeout: int = 20) -> subprocess.CompletedProcess:
def _detect_su_prefix() -> Optional[str]:
def _su(shell_cmd: str, timeout: int = 20) -> tuple[int, str, str]:
def _module_dir(user_id: int = 0) -> str:
def _commands_path(user_id: int = 0) -> str:
def _write_commands(package: str, user_id: int = 0) -> str:
def _new_id(prefix: str) -> str:
def _hook_id(class_name: str, method_name: str, param_types: list[str]) -> str:
@mcp.tool()
def list_devices() -> str:
def select_device(serial: str) -> str:
def add_hook(package: str, class_name: str, method_name: str,
def remove_hook(package: str, hook_id: str, user_id: int = 0) -> str:
def set_return(package: str, hook_id: str, value: Any, user_id: int = 0) -> str:
def clear_return(package: str, hook_id: str, user_id: int = 0) -> str:
def list_hooks(package: Optional[str] = None) -> str:
def read_events(package: Optional[str] = None, limit: int = 200, dump_first: bool = True) -> str:
def reset_commands(package: Optional[str] = None, user_id: int = 0) -> str:
def main() -> None:
```

## 🔗 相关

- [🎯 HookBridge 介绍](../../../hookbridge/introduction.md)
- [🔧 模块实现](../../../hookbridge/module.md)
