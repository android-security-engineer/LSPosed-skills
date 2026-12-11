# 📚 API 索引

LSPosed 提供两套 hook API。

## 🧩 经典 API(`de.robv.android.xposed`)

与原版 Xposed 完全兼容,老模块零改动。源码 `core/src/main/java/de/robv/android/xposed/`。

| 页面 | 内容 |
|------|------|
| [🌉 XposedBridge](./xposedbridge.md) | 核心 hook 安装入口 |
| [🛠️ XposedHelpers](./xposedhelpers.md) | 反射工具方法 |
| [🎣 XC_MethodHook](./method-hook.md) | before/after 钩子 |
| [🔁 XC_MethodReplacement](./method-replacement.md) | 全替换 |
| [📦 IXposedHookLoadPackage](./hook-load-package.md) | 包加载入口 |
| [🎨 XResources](./xresources.md) | 资源 hook |

## 🌐 现代 API(libxposed)

注解式,见 [libxposed API](../development/libxposed-api.md)。HookBridge 模块即实战示例,见 [HookBridge 模块实现](../hookbridge/module.md)。

## 🧪 最小示例

```java
public class Demo implements IXposedHookLoadPackage {
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam p) {
        if (!p.packageName.equals("com.target")) return;
        XposedHelpers.findAndHookMethod("com.target.Foo", p.classLoader,
            "check", String.class,
            new XC_MethodHook() {
                @Override protected void afterHookedMethod(MethodHookParam param) {
                    param.setResult(true);
                }
            });
    }
}
```

## 📚 延伸

- [🎨 编写 Xposed 模块](../development/write-module.md)
- [🧠 core 模块](../modules/core.md)
