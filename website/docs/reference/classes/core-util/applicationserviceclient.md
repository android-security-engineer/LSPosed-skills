# 📞 ApplicationServiceClient

> 包名:`org.lsposed.lspd.core`

> 源文件: [`core/src/main/java/org/lsposed/lspd/core/ApplicationServiceClient.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/core/ApplicationServiceClient.java) ↗


## 📋 职责

进程内服务客户端单例。

## 🔑 公开 API / 方法

```java
public List<Module> getLegacyModulesList()
public List<Module> getModulesList()
public String getPrefsPath(String packageName)
public ParcelFileDescriptor requestInjectedManagerBinder(List<IBinder> binder)
public IBinder asBinder()
public void binderDied()
public static ApplicationServiceClient serviceClient =
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
