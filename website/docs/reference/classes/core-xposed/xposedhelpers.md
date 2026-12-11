# 🛠️ XposedHelpers

> 包名:`de.robv.android.xposed`

> 源文件: [`core/src/main/java/de/robv/android/xposed/XposedHelpers.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/de/robv/android/xposed/XposedHelpers.java) ↗


## 📋 职责

反射工具:findClass/findAndHookMethod/callMethod/getObjectField。

## 📖 类说明

Helpers that simplify hooking and calling methods/constructors, getting and settings fields, ...

## 🔑 公开 API / 方法

```java
public abstract boolean equals(@Nullable Object obj)
public int hashCode()
public boolean equals(Object o)
public String toString()
public Class<?> findClass(String className, ClassLoader classLoader)
public Class<?> findClassIfExists(String className, ClassLoader classLoader)
public Field findField(Class<?> clazz, String fieldName)
public Field findFieldIfExists(Class<?> clazz, String fieldName)
public Field findFirstFieldByExactType(Class<?> clazz, Class<?> type)
public Method findMethodExact(Class<?> clazz, String methodName, Object... parameterTypes)
public Method findMethodExactIfExists(Class<?> clazz, String methodName, Object... parameterTypes)
public Method findMethodExact(String className, ClassLoader classLoader, String methodName, Object... parameterTypes)
public Method findMethodExactIfExists(String className, ClassLoader classLoader, String methodName, Object... parameterTypes)
public Method findMethodExact(Class<?> clazz, String methodName, Class<?>... parameterTypes)
public Method[] findMethodsByExactParameters(Class<?> clazz, Class<?> returnType, Class<?>... parameterTypes)
public Method findMethodBestMatch(Class<?> clazz, String methodName, Class<?>... parameterTypes)
public Method findMethodBestMatch(Class<?> clazz, String methodName, Object... args)
public Method findMethodBestMatch(Class<?> clazz, String methodName, Class<?>[] parameterTypes, Object[] args)
public Class<?>[] getParameterTypes(Object... args)
public Class<?>[] getClassesAsArray(Class<?>... clazzes)
public Constructor<?> findConstructorExact(Class<?> clazz, Object... parameterTypes)
public Constructor<?> findConstructorExactIfExists(Class<?> clazz, Object... parameterTypes)
public Constructor<?> findConstructorExact(String className, ClassLoader classLoader, Object... parameterTypes)
public Constructor<?> findConstructorExactIfExists(String className, ClassLoader classLoader, Object... parameterTypes)
public Constructor<?> findConstructorExact(Class<?> clazz, Class<?>... parameterTypes)
public Constructor<?> findConstructorBestMatch(Class<?> clazz, Class<?>... parameterTypes)
public Constructor<?> findConstructorBestMatch(Class<?> clazz, Object... args)
public Constructor<?> findConstructorBestMatch(Class<?> clazz, Class<?>[] parameterTypes, Object[] args)
public int getFirstParameterIndexByType(Member method, Class<?> type)
public int getParameterIndexByType(Member method, Class<?> type)
public void setObjectField(Object obj, String fieldName, Object value)
public void setBooleanField(Object obj, String fieldName, boolean value)
public void setByteField(Object obj, String fieldName, byte value)
public void setCharField(Object obj, String fieldName, char value)
public void setDoubleField(Object obj, String fieldName, double value)
public void setFloatField(Object obj, String fieldName, float value)
public void setIntField(Object obj, String fieldName, int value)
public void setLongField(Object obj, String fieldName, long value)
public void setShortField(Object obj, String fieldName, short value)
public Object getObjectField(Object obj, String fieldName)
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
