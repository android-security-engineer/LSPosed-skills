# 🧠 InMemoryDexClassLoader 加载

`MagiskLoader::LoadDex` 用 `InMemoryDexClassLoader` 把 core dex 直接从内存 ByteBuffer 加载,挂到 `getSystemClassLoader()` 之下,得到注入用 ClassLoader `inject_class_loader_`。

避免把 dex 落盘,降低被检测与篡改风险。

## 📚 相关
- [🧲 magisk-loader](../modules/magisk-loader.md)
