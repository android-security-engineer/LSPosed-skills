# 🔁 XC_MethodReplacement

`de.robv.android.xposed.XC_MethodReplacement` —— 完全替换原方法。

## 🔑 主要方法

| 方法 | 说明 |
|------|------|
| `replaceHookedMethod(param)` | 替换原方法,返回值即新返回值 |

## 🆚 与 XC_MethodHook 区别

- `XC_MethodHook`:before/after 包裹原方法,原方法仍执行(除非 `setResult` 跳过)。
- `XC_MethodReplacement`:原方法**完全不执行**,只跑你的 `replaceHookedMethod`。

## 📝 示例

```java
XposedHelpers.findAndHookMethod("com.target.Foo", classLoader,
    "isPro", XC_MethodReplacement.returnConstant(true));
```

`returnConstant(value)` 是便捷子类,固定返回某值。

## 📝 自定义替换

```java
new XC_MethodReplacement() {
    @Override protected Object replaceHookedMethod(MethodHookParam p) {
        return computeSomething(p.args);   // 完全自定义返回值
    }
}
```

## 📚 延伸

- [🎣 XC_MethodHook](./method-hook.md)
- [🌉 XposedBridge](./xposedbridge.md)
