# 📦 ValueDump

> 包名:`org.lsposed.hookbridge`

> 源文件: [`module-hookbridge/src/main/java/org/lsposed/hookbridge/ValueDump.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/module-hookbridge/src/main/java/org/lsposed/hookbridge/ValueDump.java) ↗


## 📋 职责

安全 JSON 序列化。

## 📖 类说明

把任意运行时对象安全地序列化成 org.json 可承载的值(String / Number / Boolean / JSONObject / JSONArray / JSONObject.NULL),供事件上报。 设计要点: - 深度上限 + 集合/字段截断,避免事件过大刷爆 logcat; - IdentityHashMap 做循环引用保护; - 默认不主动调用业务对象的 toString()(可能有副作用),仅反射一层字段; 仅对少量已知不可变值类型(枚举、File、Uri、Date、UUID、BigInteger/BigDecimal)调 toString。

## 🔗 相关

- [🎯 HookBridge 介绍](../../../hookbridge/introduction.md)
- [🔧 模块实现](../../../hookbridge/module.md)
