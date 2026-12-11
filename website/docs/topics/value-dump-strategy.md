# 📦 安全序列化策略

HookBridge `ValueDump` 把任意对象转成 org.json 可承载的值。

## 🛡️ 安全要点

- **不主动调业务 `toString()`**(可能有副作用),仅反射一层字段。
- 仅对**已知不可变**类型(枚举/File/Uri/Date/UUID/BigInteger/BigDecimal/ComponentName/Class)toString。
- 深度上限 3、字符串 512、集合/字段 32 项,避免刷爆 logcat。
- `IdentityHashMap` 循环引用保护。
- `NaN`/`Infinity` 转字符串(org.json 不接受)。

## 📚 相关
- [📦 ValueDump](../reference/classes/hookbridge/valuedump.md)
- [📊 事件格式](../hookbridge/events.md)
