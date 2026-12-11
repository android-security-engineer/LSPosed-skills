# 📡 通信通道

HookBridge 用两条互补的通道与 PC 侧 MCP server 通信。

## ⬇️ 命令下发(PC → 模块)

**载体**:`commands.json`,放在模块的 daemon 特权目录:

```
/data/adb/lspd/modules/<userId>/org.lsposed.hookbridge/files/commands.json
```

**写入方**:PC 侧 MCP server 用 root(`su -c`)写该文件(LSPosed 环境必然已 root)。

**读取方**:模块经 `api.openRemoteFile(name)`(LSPosed 特权 binder 通道)**只读**读取,绕过目标 app 沙箱。

**共享语义**:命令文件是**模块自己的** daemon 目录,所有被注入的目标进程共读同一份,靠命令里的 `package` 字段区分给谁。

**轮询**:模块每 `800ms`(`POLL_INTERVAL_MS`)轮询一次,按命令 `id` 去重。

> `openRemoteFile` 是 `ILSPApplicationService` 提供的特权方法,daemon 代为读取 Magisk 特权目录,模块进程即使无任何权限也能拿到文件内容。详见 [Binder 通信](../architecture/binder.md)。

## ⬆️ 事件回传(模块 → PC)

**载体**:logcat,`Log.i("HookBridge", json)`。

**为何选 logcat**:
- `openRemoteFile` 是**只读**的,不能写回。
- logcat 是模块进程内**唯一免权限**的对外事件流。
- 是 Android 动态分析的标准事件通道。

**读取方**:PC 侧 `adb logcat -s HookBridge:I`,MCP server 解析每行 JSON 事件。

## ⚖️ 通道特性

| 通道 | 方向 | 延迟 | 限制 |
|------|------|------|------|
| commands.json | PC→模块 | ~800ms 轮询 | 只读、单文件共享 |
| logcat | 模块→PC | 实时 | 高频调用可能被限流/丢弃 |

## 🚧 局限与未来

- 轮询延迟 ~800ms。
- 高频 hook 事件走 logcat 可能被限流/丢 → 模块侧后续可加采样/限流。
- 低延迟双向流可在 `services/daemon-service` 新增 AIDL + daemon 侧 `LocalServerSocket` + `adb forward`(侵入框架核心,非当前 MVP 范围)。

## 📚 延伸

- [📜 命令协议](./protocol.md)
- [📊 事件格式](./events.md)
- [🌉 Binder 通信](../architecture/binder.md)

## 📊 双通道数据流(mermaid)

```mermaid
flowchart LR
    subgraph PC
        AI[AI Agent]
        MCP[mcp-hookbridge server]
    end
    subgraph Device
        ADB[adb 子进程]
        D[(daemon 特权)]
        Mod[HookBridge 模块<br/>目标进程内]
        LC[(logcat 缓冲)]
    end

    AI -->|MCP 工具调用| MCP
    MCP -->|su -c 写| ADB
    ADB -->|root 写文件| FS[/data/adb/lspd/.../commands.json]
    D -->|openRemoteFile 代读| FS
    FS -.->|ParcelFileDescriptor 只读| Mod
    Mod -->|Log.i JSON| LC
    LC -->|adb logcat -s HookBridge:I| ADB
    ADB -->|解析事件| MCP
    MCP -->|read_events| AI
```

## 📐 通道选型决策

```mermaid
flowchart TD
    Q[模块需要与 PC 通信] --> Q1{模块在 app 沙箱内}
    Q1 -->|是| Q2{目标 app 有 INTERNET 权限?}
    Q2 -->|有| Socket[可用 socket + adb forward<br/>但不通用]
    Q2 -->|无| NoSock[socket 不可行]
    Q1 --> Q3{有无免权限对外流?}
    Q3 -->|logcat| Log[Log.i → adb logcat<br/>✅ 选作事件回传]
    NoSock --> Cmd[复用 LSPosed 特权 binder<br/>openRemoteFile 只读<br/>✅ 选作命令下发]
    Socket --> Cmd
    Log --> Done[闭环]
    Cmd --> Done
```

## 🔢 轮询与去重数据结构

| 结构 | 类型 | 作用 |
|------|------|------|
| `executedCommandIds` | `ConcurrentHashMap.newKeySet()` | 命令 id 去重,`add` 返回 false 即已执行 |
| `hooks` | `ConcurrentHashMap<hookId, MethodUnhooker>` | 已安装 hook,供 remove |
| `memberToId` | `ConcurrentHashMap<Member, String>` | 回调里反查 hookId |
| `returnOverrides` | `ConcurrentHashMap<hookId, Object>` | 返回值覆盖(null 用 NULL_SENTINEL) |
| `POLL_INTERVAL_MS` | `800L` | 轮询间隔 |
