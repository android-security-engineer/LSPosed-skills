# 🕶️ hiddenapi

让代码能直接引用 Android 平台**隐藏 API**。分两部分:

## 📦 hiddenapi/stubs

编译期桩(`compileOnly`)。提供隐藏类的**签名**,让代码能编译通过,运行时不参与(用系统真实实现)。

- Java 8 源码级别(与主项目 Java 17 不同)。
- `compileOnly`,不打进产物。

## 🌉 hiddenapi/bridge

运行时**反射访问**隐藏 API 的桥接。运行时通过 bridge 反射调用平台内部类,绕过隐藏 API 限制。

## 🤝 二者协作

- 编译期:stubs 提供签名 → 代码可引用 `HiddenApiBridge` 等内部类。
- 运行期:bridge 反射调真实平台实现。

例:daemon `ServiceManager` 用 `HiddenApiBridge` 访问 `IServiceManager` 等内部接口。

## 📚 延伸

- [👻 daemon 模块](./daemon.md)
- [🛡️ 安全模型](../architecture/security.md)

## 📊 stubs + bridge 协作(mermaid)

```mermaid
flowchart LR
    subgraph Compile["编译期"]
        Src[业务代码<br/>引用 HiddenApiBridge]
        Src --> Stubs[hiddenapi/stubs<br/>compileOnly 桩]
        Stubs --> |提供签名| OK1[编译通过]
    end
    subgraph Runtime["运行期"]
        Code[同一段业务代码] --> Bridge[hiddenapi/bridge<br/>反射调用]
        Bridge --> |反射访问| Plat[平台真实隐藏实现]
    end
```

## 📂 hiddenapi 文件分布

| 子模块 | 文件数 | 用途 |
|--------|--------|------|
| `stubs` | ~104 | 平台内部类的编译期桩(`compileOnly`,Java 8) |
| `bridge` | 2 | 运行时反射桥(`HiddenApiBridge`、`ByteBufferDexClassLoader`) |

stubs 覆盖 `android.app.ActivityManager`、`android.app.ContextImpl`、`android.view.IWindowManager`、`android.permission.IPermissionManager`、`android.webkit.WebViewFactory` 等大量平台内部类,见 [hiddenapi 类参考](../reference/classes/hiddenapi/index.md)。

## 🔧 使用示例

daemon `ServiceManager` 用 bridge 访问 `IServiceManager`:

```java
// hidden.HiddenApiBridge 提供反射入口
IServiceManager sm = HiddenApiBridge.getSystemServiceManager();
```

编译期由 stubs 提供签名,运行期由 bridge 反射调真实实现。
