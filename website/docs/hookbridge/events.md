# 📊 事件格式

事件经 `Log.i("HookBridge", json)` 打到 logcat,每行一个 JSON 对象。MCP server 用 `adb logcat -s HookBridge:I` 读取。

## 📋 事件类型

| event | 含义 |
|-------|------|
| `package_loaded` | 模块在目标进程就绪 |
| `call` | 被 hook 的方法命中 |
| `ack` | 命令已执行 |
| `error` | 命令失败 |

## 🟢 package_loaded

```jsonc
{ "event": "package_loaded", "package": "com.target.app", "ts": 1719800000000 }
```

## 🟦 call(方法命中)

```jsonc
{
  "event": "call",
  "hookId": "h_com.target.app.LicenseChecker#isPro()",
  "package": "com.target.app",
  "ts": 1719800000000,
  "tid": 123,
  "this": { "__class__": "com.target.app.LicenseChecker", /* 反射字段 */ },
  "args": [ /* ValueDump 序列化 */ ],
  "result": true
}
```

若方法抛异常,改用 `throwable`:
```jsonc
{ "event": "call", /* ... */, "throwable": { "class": "java.lang.IllegalStateException", "message": "..." } }
```

## 🟨 ack

```jsonc
{ "event": "ack", "op": "add_hook", "hookId": "h_...", "package": "com.target.app", "ts": ... }
```

## 🟥 error

```jsonc
{ "event": "error", "op": "add_hook", "message": "...", "package": "com.target.app", "ts": ... }
```

## 🧬 ValueDump 序列化结构

`ValueDump.dump` 把任意对象转成 org.json 可承载的值:

| 输入类型 | 输出 |
|----------|------|
| `null` | `JSONObject.NULL` |
| `Boolean`/`Number` | 原值(NaN/Infinity 转字符串) |
| `CharSequence`/`Character` | 截断字符串(>512 字符加 `...(N)`) |
| 枚举 / File / Uri / Date / UUID / BigInteger 等 | `toString()` |
| 数组 / Collection | `JSONArray`(最多 32 项,超出加 `... more`) |
| Map | `JSONObject`(key→value,最多 32 项) |
| 其它对象 | `JSONObject`:`__class__` + 实例字段(本类+直接父类,最多 32 字段) |
| 循环引用 | `<cycle:类型名>` |
| 超深度(>3) | `<类型名>` |

## 📚 延伸

- [📜 命令协议](./protocol.md)
- [🔧 模块实现](./module.md)
