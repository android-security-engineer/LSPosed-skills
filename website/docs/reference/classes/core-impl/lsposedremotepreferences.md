# 📝 LSPosedRemotePreferences

> 包名:`org.lsposed.lspd.impl`

> 源文件: [`core/src/main/java/org/lsposed/lspd/impl/LSPosedRemotePreferences.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/impl/LSPosedRemotePreferences.java) ↗


## 📋 职责

远程偏好(经 daemon)实现。

## 🔑 公开 API / 方法

```java
public Map<String, ?> getAll()
public String getString(String key, @Nullable String defValue)
public Set<String> getStringSet(String key, @Nullable Set<String> defValues)
public int getInt(String key, int defValue)
public long getLong(String key, long defValue)
public float getFloat(String key, float defValue)
public boolean getBoolean(String key, boolean defValue)
public boolean contains(String key)
public Editor edit()
public void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener listener)
public void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener listener)
```

## 🔗 相关

- [🌐 libxposed API](../../../development/libxposed-api.md)
- [🧠 core 模块](../../../modules/core.md)
