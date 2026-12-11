# 📚 专题:功能点深度解析

按功能点切分的深度文档,每个专题聚焦一个具体机制。

## 🧬 Hook 机制
- [引导 hook 链](./bootstrap-hooks.md)
- [去内联(deopt)](./deopt.md)
- [dex 加载接管](./dex-loading.md)
- [资源 hook](./resource-hook.md)

## 🏗️ 进程与注入
- [zygote fork 钩子](./fork-callbacks.md)
- [入口类混淆](./obfuscation.md)
- [InMemoryDexClassLoader 加载](./in-memory-dex.md)

## 🗄️ daemon 与配置
- [SQLite 配置存储](./sqlite-config.md)
- [作用域缓存](./scope-cache.md)
- [模块入口清单加载](./module-manifest.md)

## 🤖 HookBridge
- [命令轮询与去重](./polling-dedup.md)
- [返回值覆盖与类型强转](./return-override.md)
- [安全序列化策略](./value-dump-strategy.md)
- [logcat 事件流](./logcat-events.md)

## 🌐 跨进程
- [openRemoteFile 特权通道](./open-remote-file.md)
- [Binder 鉴权](./binder-auth.md)

## 📱 Manager
- [仓库加载与更新](./repo-loader.md)
- [scope 适配器](./scope-adapter.md)
