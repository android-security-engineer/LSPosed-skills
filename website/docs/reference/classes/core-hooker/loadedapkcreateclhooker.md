# 🧱 LoadedApkCreateCLHooker

> 包名:`org.lsposed.lspd.hooker`

> 源文件: [`core/src/main/java/org/lsposed/lspd/hooker/LoadedApkCreateCLHooker.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/hooker/LoadedApkCreateCLHooker.java) ↗


## 📋 职责

hook LoadedApk.createOrUpdateClassLoaderLocked,接管 ClassLoader 创建。

## 🔑 公开 API / 方法

```java
public void afterHookedMethod(XposedInterface.AfterHookCallback callback)
public String getPackageName()
public ApplicationInfo getApplicationInfo()
public ClassLoader getDefaultClassLoader()
public ClassLoader getClassLoader()
public boolean isFirstPackage()
protected void afterHookedMethod(MethodHookParam param)
protected Object replaceHookedMethod(MethodHookParam param)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
