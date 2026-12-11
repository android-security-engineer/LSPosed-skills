# 🎣 XC_MethodHook

`de.robv.android.xposed.XC_MethodHook` —— before/after 钩子基类。

## 🔑 回调

| 方法 | 说明 |
|------|------|
| `beforeHookedMethod(param)` | 原方法执行**前**调用 |
| `afterHookedMethod(param)` | 原方法执行**后**调用 |

## 🛠️ MethodHookParam 常用操作

| 操作 | 说明 |
|------|------|
| `param.args` | 参数数组(可改) |
| `param.args[0] = ...` | 改参数 |
| `param.setResult(obj)` | 设返回值(跳过原方法 + 后续 after) |
| `param.getResult()` | 取返回值 |
| `param.thisObject` | 实例方法的目标对象 |
| `param.throwable` | 抛/取异常 |

## 📝 示例:改参数 + 改返回值

```java
new XC_MethodHook() {
    @Override protected void beforeHookedMethod(MethodHookParam p) {
        p.args[0] = "overridden";          // 改参数
    }
    @Override protected void afterHookedMethod(MethodHookParam p) {
        p.setResult(true);                 // 改返回值
    }
}
```

## 📝 阻止原方法

`beforeHookedMethod` 里 `setResult(...)` 后,原方法不执行,直接返回该值。

## 📚 延伸

- [🔁 XC_MethodReplacement](./method-replacement.md)
- [🛠️ XposedHelpers](./xposedhelpers.md)
