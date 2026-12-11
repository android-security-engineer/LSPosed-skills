# 📜 logcat 事件流

HookBridge 用 `Log.i("HookBridge", json)` 把事件打到 logcat,PC 侧 `adb logcat -s HookBridge:I` 读取。

## 📋 事件类型

`package_loaded` / `call` / `ack` / `error`。详见 [事件格式](../hookbridge/events.md)。

## ⚠️ 局限

高频调用可能被 logcat 限流/丢,分析高频方法时注意。后续可加采样/限流。

## 📚 相关
- [📊 事件格式](../hookbridge/events.md)
- [📡 通信通道](../hookbridge/channels.md)

## 📊 事件流(mermaid)

```mermaid
flowchart LR
    Mod[HookManager] -->|Log.i TAG, json| LC[(logcat 环形缓冲)]
    LC -->|adb logcat -s HookBridge:I| ADB[adb 子进程]
    ADB -->|stdout 行流| MCP[mcp-hookbridge server]
    MCP -->|逐行 JSON.parse| Evts[事件对象列表]
    MCP -->|read_events 返回| AI[AI Agent]
```

## ⚠️ logcat 限流风险

logcat 环形缓冲有限,高频 hook 调用可能被丢弃。缓解策略(Phase 2):

- 模块侧采样(每 N 次调用上报一次)。
- 按 hookId 限流。
- 或迁到 `LocalServerSocket + adb forward` 低延迟通道(侵入框架核心,非 MVP 范围)。
