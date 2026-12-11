# 🔁 命令轮询与去重

HookBridge `HookManager` 每 `800ms` 轮询 `commands.json`。

## 🆔 去重

`executedCommandIds`(`ConcurrentHashMap.newKeySet()`)按命令 `id` 去重——`executedCommandIds.add(id)` 返回 false 即已执行过,跳过。这让 PC 可安全全量重写文件。

## 🎯 package 过滤

每条命令的 `package` 字段:`*` 或具体包名。模块只执行发给本进程的命令。

## 📚 相关
- [🧠 HookManager](../reference/classes/hookbridge/hookmanager.md)
- [📡 通信通道](../hookbridge/channels.md)

## 📊 轮询与去重时序(mermaid)

```mermaid
sequenceDiagram
    participant T as HookBridge-Poll 线程
    participant F as commands.json
    participant S as executedCommandIds
    loop 每 800ms
        T->>F: readRemoteFile
        F-->>T: JSON content
        T->>T: 解析 commands 数组
        loop 每条命令
            T->>S: add(id)
            alt id 已存在
                S-->>T: false → 跳过
            else id 新
                S-->>T: true
                T->>T: package 过滤
                alt package 匹配
                    T->>T: executeCommand
                else 不匹配
                    T->>T: 跳过
                end
            end
        end
    end
```
