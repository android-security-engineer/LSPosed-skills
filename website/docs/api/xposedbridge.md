# 🌉 XposedBridge

`de.robv.android.xposed.XposedBridge` —— Xposed 核心 hook 入口。

## 🔑 主要方法

| 方法 | 说明 |
|------|------|
| `hookMethod(Method, XC_MethodHook)` | hook 单个方法,返回 `Unhook` |
| `hookAllMethods(Class, String, XC_MethodHook)` | hook 同名所有重载 |
| `findAndHookMethod(...)` | 反射定位并 hook(常用) |
| `unhook(Object)` / `Unhook.unhook()` | 卸载 hook |
| `initXResources()` | 初始化资源 hook(由 `Startup.initXposed` 调) |

## 📝 示例

```java
Method m = XposedHelpers.findMethodExact(
    "com.target.Foo", classLoader, "check", String.class);
XC_MethodHook.Unhook unhook = XposedBridge.hookMethod(m, new XC_MethodHook() {
    @Override protected void beforeHookedMethod(MethodHookParam p) {
        // 改参数 / 阻止原方法
    }
});
// 卸载:unhook.unhook();
```

## 🧠 在 LSPosed 中的实现

`XposedBridge` 在 `core` 内,底层经 native bridge 调 LSPlant。资源 hook 由 `XposedBridge.initXResources` + `core/.../nativebridge/ResourcesHook` 实现。

## 📚 延伸

- [🛠️ XposedHelpers](./xposedhelpers.md)
- [🎣 XC_MethodHook](./method-hook.md)
