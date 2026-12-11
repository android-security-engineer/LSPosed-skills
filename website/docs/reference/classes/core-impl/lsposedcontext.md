# 🧭 LSPosedContext

> 包名:`org.lsposed.lspd.impl`

> 源文件: [`core/src/main/java/org/lsposed/lspd/impl/LSPosedContext.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/impl/LSPosedContext.java) ↗


## 📋 职责

进程内 Xposed 上下文:isSystemServer/appDir/processName 等。

## 🔑 公开 API / 方法

```java
public void callOnPackageLoaded(XposedModuleInterface.PackageLoadedParam param)
public void callOnSystemServerLoaded(XposedModuleInterface.SystemServerLoadedParam param)
public boolean loadModule(ActivityThread at, Module module)
public boolean isSystemServer()
public String getProcessName()
public String getFrameworkName()
public String getFrameworkVersion()
public long getFrameworkVersionCode()
public int getFrameworkPrivilege()
public MethodUnhooker<Method> hook(@NonNull Method origin, @NonNull Class<? extends Hooker> hooker)
public MethodUnhooker<Method> hook(@NonNull Method origin, int priority, @NonNull Class<? extends Hooker> hooker)
public <T> MethodUnhooker<Constructor<T>> hook(@NonNull Constructor<T> origin, @NonNull Class<? extends Hooker> hooker)
public <T> MethodUnhooker<Constructor<T>> hook(@NonNull Constructor<T> origin, int priority, @NonNull Class<? extends Hooker> hooker)
public boolean deoptimize(@NonNull Method method)
public <T> boolean deoptimize(@NonNull Constructor<T> constructor)
public Object invokeOrigin(@NonNull Method method, @Nullable Object thisObject, Object[] args)
public Object invokeSpecial(@NonNull Method method, @NonNull Object thisObject, Object... args)
public <T> T newInstanceOrigin(@NonNull Constructor<T> constructor, Object... args)
public <T, U> U newInstanceSpecial(@NonNull Constructor<T> constructor, @NonNull Class<U> subClass, Object... args)
public void log(@NonNull String message)
public void log(@NonNull String message, @NonNull Throwable throwable)
public DexParser parseDex(@NonNull ByteBuffer dexData, boolean includeAnnotations)
public ApplicationInfo getApplicationInfo()
public SharedPreferences getRemotePreferences(String name)
public String[] listRemoteFiles()
public ParcelFileDescriptor openRemoteFile(String name)
public static boolean isSystemServer
public static String appDir
public static String processName
```

## 🔗 相关

- [🌐 libxposed API](../../../development/libxposed-api.md)
- [🧠 core 模块](../../../modules/core.md)
