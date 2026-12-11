# ↩️ 返回值覆盖与类型强转

HookBridge `set_return` 命令把覆盖值存入 `returnOverrides`(`hookId → value`)。

## 🪜 流程

1. `onBefore` 查 `returnOverrides` 含 hookId。
2. 取原始值(JSON null 用 `NULL_SENTINEL` 哨兵,因 ConcurrentHashMap 不许 null)。
3. `coerce(raw, returnTypeOf(member))` 按方法返回类型强转:
   - 基本类型(int/long/.../boolean)、String/CharSequence。
   - 其它类型尽力直接返回(可能被框架类型校验拒绝)。
4. `callback.returnAndSkip(coerced)` 跳过原方法。

## 📚 相关
- [🧠 HookManager](../reference/classes/hookbridge/hookmanager.md)
- [📜 命令协议](../hookbridge/protocol.md)

## 📊 返回值覆盖流程(mermaid)

```mermaid
flowchart TD
    Call[目标方法被调用] --> Before[UniversalHooker.before]
    Before --> Lookup[memberToId.get Member → hookId]
    Lookup --> Check{returnOverrides 含 hookId?}
    Check -->|否| Orig[执行原方法]
    Check -->|是| Get[取覆盖值]
    Get --> Null{值是 NULL_SENTINEL?}
    Null -->|是| N[null]
    Null -->|否| Raw[原始 JSON 值]
    N --> Coerce[coerce raw, returnType]
    Raw --> Coerce
    Coerce --> Skip[callback.returnAndSkip]
    Skip --> After[UniversalHooker.after<br/>上报 call 事件]
    Orig --> After
```
