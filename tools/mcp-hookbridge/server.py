#!/usr/bin/env python3
"""
HookBridge MCP server —— 让 AI Agent 通过 MCP 驱动 LSPosed 的通用动态 Hook 模块。

架构(详见 module-hookbridge/README.md):
  AI Agent --MCP--> 本 server --root adb--> 设备
    命令下发: 写 /data/adb/lspd/modules/<userId>/org.lsposed.hookbridge/files/commands.json
              (设备上的 HookBridge 模块经 daemon 的 openRemoteFile 只读轮询该文件)
    事件回传: adb logcat -s HookBridge:I  (模块用 Log.i 打 JSON 事件)

所有设备交互通过 subprocess 调 adb。写模块目录需 root(su -c),LSPosed 环境必然已 root。

依赖: mcp  (pip install mcp)   —— 见 pyproject.toml
运行: python server.py     (stdio transport)
"""

from __future__ import annotations

import json
import shlex
import subprocess
import time
from typing import Any, Optional

from mcp.server.fastmcp import FastMCP

# HookBridge 模块的包名(命令文件落在它的 daemon 模块目录下,所有目标进程共读此文件)。
MODULE_PKG = "org.lsposed.hookbridge"
LOG_TAG = "HookBridge"

mcp = FastMCP("hookbridge")

# 记录本 server 生命周期内已下发的命令,便于 list_hooks / 幂等重写 commands.json。
# key: package -> list[command dict]
_pending_commands: dict[str, list[dict]] = {}
_serial: Optional[str] = None  # 选定的 adb 设备序列号,None = 默认设备


# ---- adb 封装 --------------------------------------------------------------

def _adb(*args: str, input_bytes: Optional[bytes] = None, timeout: int = 20) -> subprocess.CompletedProcess:
    cmd = ["adb"]
    if _serial:
        cmd += ["-s", _serial]
    cmd += list(args)
    return subprocess.run(cmd, input=input_bytes, capture_output=True, timeout=timeout)


_su_prefix: Optional[str] = None  # 探测到的 root 执行前缀,如 "su 0 sh -c" 或 "su -c"


def _detect_su_prefix() -> Optional[str]:
    """探测设备 su 语法并缓存。

    不同 root 方案 su 参数不同:Magisk 用 ``su -c '<cmd>'``;AOSP/userdebug 自带的
    ``/system/xbin/su`` 用 ``su <uid> <cmd>``(``su -c`` 会报 invalid uid/gid)。
    统一成「把整条命令作为单个字符串交给 adb shell、由 su 交给 sh -c」的形式。
    """
    global _su_prefix
    if _su_prefix is not None:
        return _su_prefix
    for prefix in ("su 0 sh -c", "su -c"):
        try:
            p = _adb("shell", f"{prefix} 'echo __SU_OK__'", timeout=10)
        except Exception:
            continue
        if b"__SU_OK__" in p.stdout:
            _su_prefix = prefix
            return _su_prefix
    return None


def _su(shell_cmd: str, timeout: int = 20) -> tuple[int, str, str]:
    """在设备上以 root 执行一条 shell 命令。

    关键:整条远程命令必须作为**单个参数**交给 ``adb shell``,否则 adb 会用空格拼接
    多个参数、丢掉引号,导致设备端 ``sh -c`` 把命令拆错(实测 redroid userdebug 上
    ``adb shell su 0 sh -c 'echo x'`` 因此静默失败)。
    """
    prefix = _detect_su_prefix()
    if prefix is None:
        return 1, "", "无法获取 root:su 探测失败(设备未 root 或 su 语法不受支持)"
    inner = shell_cmd.replace("'", "'\\''")  # 供外层单引号包裹,转义内部单引号
    p = _adb("shell", f"{prefix} '{inner}'", timeout=timeout)
    return p.returncode, p.stdout.decode("utf-8", "replace"), p.stderr.decode("utf-8", "replace")


def _module_dir(user_id: int = 0) -> str:
    return f"/data/adb/lspd/modules/{user_id}/{MODULE_PKG}/files"


def _commands_path(user_id: int = 0) -> str:
    return f"{_module_dir(user_id)}/commands.json"


def _write_commands(package: str, user_id: int = 0) -> str:
    """把本 server 记录的全部命令写回设备的 commands.json(base64 传输避免转义问题)。"""
    import base64

    all_cmds: list[dict] = []
    for cmds in _pending_commands.values():
        all_cmds.extend(cmds)
    payload = json.dumps({"version": 1, "commands": all_cmds}, ensure_ascii=False)
    b64 = base64.b64encode(payload.encode("utf-8")).decode("ascii")

    d = _module_dir(user_id)
    path = _commands_path(user_id)
    # openRemoteFile 只读打开、不建目录,首次需确保目录存在;再 base64 落盘。
    rc, out, err = _su(
        f"mkdir -p {shlex.quote(d)} && "
        f"echo {shlex.quote(b64)} | base64 -d > {shlex.quote(path)} && "
        f"chmod 600 {shlex.quote(path)}"
    )
    if rc != 0:
        return f"写入失败 rc={rc}: {err or out}"
    return f"已写入 {path}({len(all_cmds)} 条命令)"


def _new_id(prefix: str) -> str:
    return f"{prefix}_{int(time.time() * 1000)}"


def _hook_id(class_name: str, method_name: str, param_types: list[str]) -> str:
    return f"h_{class_name}#{method_name}({','.join(param_types)})"


# ---- MCP 工具 --------------------------------------------------------------

@mcp.tool()
def list_devices() -> str:
    """列出已连接的 adb 设备。"""
    p = _adb("devices", "-l")
    return p.stdout.decode("utf-8", "replace") or p.stderr.decode("utf-8", "replace")


@mcp.tool()
def select_device(serial: str) -> str:
    """选择要操作的 adb 设备序列号(多设备时使用)。"""
    global _serial, _su_prefix
    _serial = serial or None
    _su_prefix = None  # 换设备后重新探测 su 语法
    return f"已选择设备: {_serial or '(默认)'}"


@mcp.tool()
def add_hook(package: str, class_name: str, method_name: str,
            param_types: Optional[list[str]] = None, user_id: int = 0) -> str:
    """
    对目标 app 的某方法安装动态 hook,命中后会通过事件流上报参数/返回值/堆栈。

    package:      目标 app 包名(须已在 LSPosed manager 中给 HookBridge 勾选 scope)
    class_name:   完整类名,如 com.example.Foo
    method_name:  方法名;构造器用 "<init>"
    param_types:  形参类型名列表,如 ["java.lang.String", "int"];重载区分靠它。
                  基本类型直接写 int/long/boolean...,数组写 "java.lang.String[]"。
    """
    param_types = param_types or []
    cmd = {
        "id": _new_id("add"),
        "op": "add_hook",
        "package": package,
        "class": class_name,
        "method": method_name,
        "params": param_types,
    }
    _pending_commands.setdefault(package, []).append(cmd)
    result = _write_commands(package, user_id)
    hid = _hook_id(class_name, method_name, param_types)
    return f"add_hook 已下发,hookId={hid}\n{result}\n(在目标 app 触发该方法后用 read_events 查看命中)"


@mcp.tool()
def remove_hook(package: str, hook_id: str, user_id: int = 0) -> str:
    """移除先前安装的 hook。hook_id 见 add_hook 返回或 list_hooks。"""
    cmd = {
        "id": _new_id("rm"),
        "op": "remove_hook",
        "package": package,
        "hookId": hook_id,
    }
    _pending_commands.setdefault(package, []).append(cmd)
    return f"remove_hook 已下发 hookId={hook_id}\n{_write_commands(package, user_id)}"


@mcp.tool()
def set_return(package: str, hook_id: str, value: Any, user_id: int = 0) -> str:
    """
    覆盖某 hook 目标方法的返回值(命中时跳过原方法直接返回 value)。
    value 支持 JSON 基本类型: true/false、数字、字符串、null。
    模块侧按目标方法的返回类型自动做数值/布尔转换。
    """
    cmd = {
        "id": _new_id("ret"),
        "op": "set_return",
        "package": package,
        "hookId": hook_id,
        "value": value,
    }
    _pending_commands.setdefault(package, []).append(cmd)
    return f"set_return 已下发 hookId={hook_id} value={value!r}\n{_write_commands(package, user_id)}"


@mcp.tool()
def clear_return(package: str, hook_id: str, user_id: int = 0) -> str:
    """取消某 hook 的返回值覆盖,恢复调用原方法。"""
    cmd = {
        "id": _new_id("clr"),
        "op": "clear_return",
        "package": package,
        "hookId": hook_id,
    }
    _pending_commands.setdefault(package, []).append(cmd)
    return f"clear_return 已下发 hookId={hook_id}\n{_write_commands(package, user_id)}"


@mcp.tool()
def list_hooks(package: Optional[str] = None) -> str:
    """列出本 server 会话已下发的命令(按包)。"""
    if package:
        cmds = _pending_commands.get(package, [])
        return json.dumps({package: cmds}, ensure_ascii=False, indent=2)
    return json.dumps(_pending_commands, ensure_ascii=False, indent=2)


@mcp.tool()
def read_events(package: Optional[str] = None, limit: int = 200, dump_first: bool = True) -> str:
    """
    读取 HookBridge 事件流(adb logcat -s HookBridge:I),返回解析后的 JSON 事件列表。

    package:    仅返回该包的事件(基于事件 JSON 的 package 字段过滤);None = 全部
    limit:      最多返回多少条(取最新)
    dump_first: True 用 logcat -d 一次性取历史缓冲;流式跟踪请配合 harness 的 Monitor
                直接跑 `adb logcat -s HookBridge:I`。

    事件类型: package_loaded / ack / error / call(含 this/args/result 或 throwable)。
    """
    args = ["logcat", "-s", f"{LOG_TAG}:I", "-v", "raw"]
    if dump_first:
        args.append("-d")
    try:
        p = _adb(*args, timeout=15)
    except subprocess.TimeoutExpired:
        return "logcat 读取超时(未使用 dump_first 时会阻塞,请用 Monitor 做流式跟踪)"
    lines = p.stdout.decode("utf-8", "replace").splitlines()

    events = []
    for line in lines:
        line = line.strip()
        if not line.startswith("{"):
            continue
        try:
            evt = json.loads(line)
        except json.JSONDecodeError:
            continue
        if package and evt.get("package") != package:
            continue
        events.append(evt)

    events = events[-limit:]
    return json.dumps(events, ensure_ascii=False, indent=2)


@mcp.tool()
def reset_commands(package: Optional[str] = None, user_id: int = 0) -> str:
    """清空已下发命令记录并重写 commands.json(用于重置一次分析会话)。"""
    if package:
        _pending_commands.pop(package, None)
    else:
        _pending_commands.clear()
    return _write_commands(package or "*", user_id)


def main() -> None:
    mcp.run()


if __name__ == "__main__":
    main()
