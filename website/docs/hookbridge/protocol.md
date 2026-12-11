# 📜 命令协议

`commands.json` 由 PC 写,模块只读轮询。

## 📦 文件结构

```jsonc
{
  "version": 1,
  "commands": [
    { "id": "add_1", "op": "add_hook",   "package": "com.target",
      "class": "com.target.Foo", "method": "check",
      "params": ["java.lang.String","int"] },
    { "id": "rm_1",  "op": "remove_hook", "package": "com.target",
      "hookId": "h_com.target.Foo#check(java.lang.String,int)" },
    { "id": "ret_1", "op": "set_return",  "package": "com.target",
      "hookId": "h_...", "value": true }
  ]
}
```

## 🧩 op 字段

| op | 必需字段 | 说明 |
|----|---------|------|
| `add_hook` | `class` `method` `params?` | 安装 hook。构造器用 `"method":"<init>"` |
| `remove_hook` | `hookId` | 移除已安装 hook |
| `set_return` | `hookId` `value?` | 覆盖返回值,命中即跳过原方法。`value` 缺省表 null |
| `clear_return` | `hookId` | 取消覆盖 |

## 🎯 package 字段

- 具体包名(如 `com.target`) → 只在该进程执行。
- `"*"` → 所有进程执行。

## 🆔 id 去重

每条命令带 `id`,模块用 `executedCommandIds` 集合去重——同一 `id` 只执行一次,即使文件被反复轮询。这让 PC 侧可安全地全量重写文件。

## 🏷️ hookId 格式

```
h_<className>#<methodName>(<param1>,<param2>)
```

示例:
- 普通方法:`h_com.target.Foo#check(java.lang.String,int)`
- 无参方法:`h_com.target.LicenseChecker#isPro()`
- 构造器:`h_com.target.Bar#<init>(java.lang.String)`

`add_hook` 成功后返回的 `ack` 事件会带回 `hookId`,后续 `remove_hook`/`set_return` 用它。

## 🔤 params 类型解析

`HookManager.resolveType` 支持:

- 基本类型:`int` `long` `short` `byte` `char` `boolean` `float` `double` `void`
- 数组:类型名后缀 `[]`,如 `int[]`、`java.lang.String[]`(可多维)
- 引用类型:其它走 `Class.forName(name, false, classLoader)`

## ⚠️ 边界

- `add_hook` 对已存在的 `hookId` 幂等(直接回 ack)。
- 命令失败回 `error` 事件(如类/方法找不到、类型解析失败)。
- 未知 `op` 回 `error`。

## 📚 延伸

- [📊 事件格式](./events.md)
- [🔧 模块实现](./module.md)

## 📊 命令处理状态机(mermaid)

```mermaid
flowchart TD
    R[读取 commands.json] --> P[解析 JSON]
    P --> E{遍历 commands}
    E -->|每条| ID{id 已在<br/>executedCommandIds?}
    ID -->|是| Skip[跳过]
    ID -->|否| PK{package 匹配?<br/>* 或本进程}
    PK -->|否| Skip
    PK -->|是| OP{op}
    OP -->|add_hook| AH[反射定位 + api.hook]
    OP -->|remove_hook| RH[unhooker.unhook]
    OP -->|set_return| SR[写 returnOverrides]
    OP -->|clear_return| CR[移除 returnOverrides]
    OP -->|未知| ERR[error 事件]
    AH -->|成功| ACK[ack 事件]
    RH --> ACK
    SR --> ACK
    CR --> ACK
    AH -->|失败| ERR
    ERR -->|Log.i| Log[(logcat)]
    ACK -->|Log.i| Log
```

## 🔤 resolveType 支持的类型

```
基本类型:int long short byte char boolean float double void
数组:    基本或引用类型后缀 "[]"(支持多维,如 int[][])
引用:    其它 → Class.forName(name, false, classLoader)
```

数组实现:`Array.newInstance(type, 0).getClass()` 逐维构造数组类型。
