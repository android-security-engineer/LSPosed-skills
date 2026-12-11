# 📱 AndroidAppHelper

> 包名:`android.app`

> 源文件: [`core/src/main/java/android/app/AndroidAppHelper.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/android/app/AndroidAppHelper.java) ↗


## 📋 职责

应用进程辅助工具。

## 📖 类说明

Contains various methods for information about the current app. &lt;p&gt;For historical reasons, this class is in the {@code android.app} package. It can't be moved without breaking compatibility with existing modules.

## 🔑 公开 API / 方法

```java
public void addActiveResource(String resDir, float scale, boolean isThemeable, Resources resources)
public void addActiveResource(String resDir, Resources resources)
public String currentProcessName()
public ApplicationInfo currentApplicationInfo()
public String currentPackageName()
public Application currentApplication()
public SharedPreferences getSharedPreferencesForPackage(String packageName, String prefFileName, int mode)
public SharedPreferences getDefaultSharedPreferencesForPackage(String packageName)
public void reloadSharedPreferencesIfNeeded(SharedPreferences pref)
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
