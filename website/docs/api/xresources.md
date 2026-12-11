# 🎨 XResources

`android.content.res.XResources` —— 资源 hook(LSPosed 在 `core` 内实现)。

## 🔑 能力

- hook 布局 inflate(`hookLayout`)。
- 替换资源(字符串、图片、颜色等)。

## 📋 相关接口

| 接口 | 说明 |
|------|------|
| `IXposedHookInitPackageResources` | 资源 hook 入口 |
| `XC_LayoutInflated` | 布局 inflate 回调 |
| `XC_InitPackageResources` | 资源初始化回调 |

## 📝 示例:改字符串

```java
public class ResModule implements IXposedHookInitPackageResources {
    public void handleInitPackageResources(
            XC_InitPackageResources.InitPackageResourcesParam resparam) {
        if (!resparam.packageName.equals("com.target")) return;
        resparam.res.setReplacement("string", "app_name", "Hacked");
    }
}
```

## 📝 hook 布局

```java
resparam.res.hookLayout("com.target", "layout", "activity_main",
    new XC_LayoutInflated() {
        @Override public void callback(LayoutInflatedParam liparam) {
            View view = liparam.view;
            // 改布局里的 view
        }
    });
```

## 🧠 实现

`XposedBridge.initXResources()` 在 `Startup.initXposed` 调用,native 侧 `core/.../jni/resources_hook.cpp` 支撑。

## 📚 延伸

- [🌉 XposedBridge](./xposedbridge.md)
- [🧠 core 模块](../modules/core.md)
