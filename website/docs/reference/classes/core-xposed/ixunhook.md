# ↩️ IXUnhook

> 包名:`de.robv.android.xposed.callbacks`

> 源文件: [`core/src/main/java/de/robv/android/xposed/callbacks/IXUnhook.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/callbacks/IXUnhook.java) ↗


## 📋 职责

卸载 hook 接口。

## 📖 类说明

Interface for objects that can be used to remove callbacks. &lt;p class="warning"&gt;Just like hooking methods etc., unhooking applies only to the current process. In other process (or when the app is removed from memory and then restarted), the hook will still be active. The Zygote process (see {@link IXposedHookZygoteInit}) is an exception, the hook won't be inherited by any future processes forked fr

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
