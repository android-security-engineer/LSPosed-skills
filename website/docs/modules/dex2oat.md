# ⚙️ dex2oat

自定义 `dex2oat` 二进制包装(native,prefab 发布)。

## 📋 解决什么问题

ART 的 `dex2oat` 做 AOT 编译,会把方法**内联**。被内联的方法失去独立调用入口,LSPosed 的 hook 命中不到。

LSPosed 提供**自定义 dex2oat**,接管/控制 AOT 编译策略,避免 hook 目标被优化掉,保证 hook 稳定生效。

## 🔗 谁用它

daemon 的 `Dex2OatService` 调用这个自定义二进制,对加载的模块/目标 dex 应用受控的编译策略。见 [daemon 模块](./daemon.md)。

## 📦 prefab

以 prefab 方式发布,供 daemon native 侧链接/调用。

## 📚 延伸

- [👻 daemon 模块](./daemon.md)
- [🎨 ART Hook 原理](../guide/art-hook.md)
- [📚 external 模块(Dobby)](./external.md)

## 📊 AOT 控制流程(mermaid)

```mermaid
flowchart TD
    Dex[目标 dex 加载] --> D2O[dex2oat]
    D2O --> Decide{编译策略}
    Decide -->|默认 AOT| Inline[方法内联优化]
    Inline --> Problem[被内联方法 hook 失效]
    Decide -->|LSPosed 自定义 dex2oat| Controlled[受控编译<br/>避免 hook 目标内联]
    Controlled --> OK[hook 稳定生效]
```

## 🔧 调用方

daemon 的 `Dex2OatService`(`ServiceManager.getDex2OatService()`,Android Q+) 调用 `dex2oat/src/main/cpp/dex2oat.c` 实现的二进制,对加载的 dex 应用受控编译策略。二进制以 **prefab** 方式发布供 daemon native 链接。
