# 🌐 libxposed API

LSPosed 同时支持两套 API:经典 `de.robv.android.xposed` 与现代 `io.github.libxposed.api`。

## 🧩 经典 API

`core/src/main/java/de/robv/android/xposed/`:`XposedBridge`、`XposedHelpers`、`XC_MethodHook`、`XC_MethodReplacement`、`IXposedHookLoadPackage` 等。与原版 Xposed 完全一致,老模块零改动运行。详见 [API 参考](../api/index.md)。

## 🌐 现代 API(libxposed)

`io.github.libxposed.api`,注解式:

- `XposedInterface` —— hook 引擎入口(`hook(Method, Class<? extends Hooker>)`、`openRemoteFile` 等)。
- `XposedModule` —— 模块基类,构造 `(XposedInterface, ModuleLoadedParam)`。
- `PackageLoadedParam` / `ModuleLoadedParam` —— 回调参数。
- `@XposedHooker` —— 标注 Hooker 类。
- `@BeforeInvocation` / `@AfterInvocation` —— 标注 static 回调方法,参数为 `BeforeHookCallback`/`AfterHookCallback`。

## 📜 入口清单

现代模块用 `META-INF/xposed/java_init.list` 声明入口类,daemon 的 `ConfigFileManager.loadModule` 读此清单识别。经典模块用 `xposed_init` 资源。

## 🏗️ LSPosed 的实现

`core/src/main/java/org/lsposed/lspd/impl/`:`LSPosedBridge`、`LSPosedContext`、`LSPosedHelper`、`LSPosedHookCallback`。校验 Hooker 注解与回调签名见 `LSPosedBridge.doHook`。

## 🔗 参见

- [🎨 编写 Xposed 模块](./write-module.md)
- [🔧 HookBridge 模块实现](../hookbridge/module.md)(现代 API 实战示例)
