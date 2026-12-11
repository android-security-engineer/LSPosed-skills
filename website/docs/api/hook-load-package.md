# 📦 IXposedHookLoadPackage

`de.robv.android.xposed.IXposedHookLoadPackage` —— 包加载入口接口。

## 🔑 接口

```java
public interface IXposedHookLoadPackage extends IBankedHook {
    void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam);
}
```

## 📋 LoadPackageParam

| 字段 | 说明 |
|------|------|
| `packageName` | 当前进程的包名 |
| `classLoader` | 加载该 app 的 ClassLoader |
| `appInfo` | ApplicationInfo |

## 📝 何时被调用

LSPosed 在目标 app 进程加载、`AttachHooker` 触发后,对作用域内每个经典模块调 `handleLoadPackage`。见 [启动数据流](../architecture/dataflow.md)。

## 📝 典型用法

```java
public class MyModule implements IXposedHookLoadPackage {
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam p) {
        if (!p.packageName.equals("com.target")) return;   // 过滤包
        // 在 p.classLoader 里 hook ...
    }
}
```

## 📜 声明入口

经典模块在 `assets/xposed_init` 写入口类全名:`com.example.MyModule`。

## 📚 延伸

- [🎨 编写 Xposed 模块](../development/write-module.md)
- [🔄 启动数据流](../architecture/dataflow.md)
