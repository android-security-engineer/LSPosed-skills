# 📂 dex 加载接管

`OpenDexFileHooker` hook `DexFile.openDexFile` / `openInMemoryDexFile` / `openInMemoryDexFiles`(仅普通 app 进程)。

## 🎯 目的

在 dex 被加载时介入,让 LSPosed 能对模块 dex / 目标 dex 做后续处理(如资源 hook、符号缓存预热)。

## 📚 相关
- [📂 OpenDexFileHooker](../reference/classes/core-hooker/opendexfilehooker.md)
- [🧬 引导 hook 链](./bootstrap-hooks.md)
