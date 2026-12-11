# 🎯 作用域缓存

`ConfigManager` 内存缓存 `cachedScope`(`Map<ProcessScope, List<Module>>`)与 `cachedModule`,避免每次进程注入都查 SQLite。

`cacheHandler` 在缓存过期时异步刷新(`updateCaches`)。

## 📚 相关
- [🗄️ ConfigManager](../reference/classes/daemon-service/configmanager.md)
- [🎯 作用域](../guide/scope.md)
