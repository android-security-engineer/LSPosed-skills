# 🎨 资源 hook

LSPosed 支持 hook 布局与替换资源(字符串/图片/颜色)。

## 🧩 入口

- `XposedBridge.initXResources()` —— `Startup.initXposed` 调用,初始化资源 hook。
- native 侧 `core/.../jni/resources_hook.cpp`(`ResourcesHook`)支撑。

## 📝 用法
见 [XResources](../api/xresources.md)。

## 📚 相关
- [🎨 XResources](../api/xresources.md)
- [🎨 XResources 类](../reference/classes/core-xposed/xresources.md)
