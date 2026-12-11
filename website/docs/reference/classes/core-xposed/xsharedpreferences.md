# ⚙️ XSharedPreferences

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/XSharedPreferences.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/XSharedPreferences.java) ↗


## 📋 职责

跨进程共享偏好读取。

## 📖 类说明

This class is basically the same as SharedPreferencesImpl from AOSP, but read-only and without listeners support. Instead, it is made to be compatible with all ROMs.

## 🔑 公开 API / 方法

```java
public void run()
public boolean makeWorldReadable()
public File getFile()
public void reload()
public boolean hasFileChanged()
public Map<String, ?> getAll()
public String getString(String key, String defValue)
public Set<String> getStringSet(String key, Set<String> defValues)
public int getInt(String key, int defValue)
public long getLong(String key, long defValue)
public float getFloat(String key, float defValue)
public boolean getBoolean(String key, boolean defValue)
public boolean contains(String key)
public Editor edit()
public void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener listener)
public void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener listener)
public boolean hasChanged()
public final XSharedPreferences mPrefs
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
