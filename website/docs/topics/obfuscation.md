# 🕶️ 入口类混淆

`magisk_loader.cpp` 的 `GetEntryClassName` 从 `ConfigBridge::obfuscation_map()` 取混淆后的入口类名(如 `org.lsposed.lspd.core.` 被映射成随机串 + `Main`),避免被静态检测。

daemon 的 `ObfuscationManager` 生成混淆 map,经 binder 下发(`RequestObfuscationMap`)。

## 📚 相关
- [🕶️ ObfuscationManager](../reference/classes/daemon-service/obfuscationmanager.md)
- [🛡️ 安全模型](../architecture/security.md)
