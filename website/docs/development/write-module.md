# 🎨 编写 Xposed 模块

LSPosed 兼容两套 API:经典 `de.robv` 与现代 libxposed。一套模块可跨 LSPosed / 原版 Xposed 运行。

## 🧩 经典 API(de.robv)

`IXposedHookLoadPackage` 入口:

```java
public class MyModule implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!lpparam.packageName.equals("com.target")) return;
        XposedHelpers.findAndHookMethod(
            "com.target.Foo", lpparam.classLoader,
            "check", String.class, int.class,
            new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    param.setResult(true);  // 改返回值
                }
            });
    }
}
```

入口在 `xposed_init` 资源声明。详见 [API 参考](../api/index.md)。

## 🌐 现代 libxposed API

`XposedModule` + 注解 Hooker:

```java
public class MyModule extends XposedModule {
    public MyModule(XposedInterface base, ModuleLoadedParam param) { super(base, param); }

    @Override
    public void onPackageLoaded(PackageLoadedParam param) {
        if (!param.isFirstPackage()) return;
        // 反射拿 Method,再 api.hook(method, MyHooker.class)
    }
}
```

入口清单 `META-INF/xposed/java_init.list`。详见 [libxposed API](./libxposed-api.md)。

## ⚖️ 对比

| 维度 | 经典 API | 现代 API |
|------|---------|---------|
| 入口 | `IXposedHookLoadPackage` | `XposedModule` |
| Hook 写法 | `XC_MethodHook` 匿名类 | `@XposedHooker` 注解类 |
| 声明 | `xposed_init` | `java_init.list` |
| 兼容原版 Xposed | ✅ | ❌(仅 LSPosed 系) |

HookBridge 模块即用现代 API,见 [HookBridge 模块实现](../hookbridge/module.md)。

## 📤 提交到模块仓库

写完的模块可提交到 [Xposed-Modules-Repo](https://github.com/Xposed-Modules-Repo),用户在 Manager 内直接下载。见 [模块仓库](../guide/repo.md)。

## 📚 延伸

- [🌐 libxposed API](./libxposed-api.md)
- [📚 API 参考](../api/index.md)
- [🧪 构建验证](./verify.md)
