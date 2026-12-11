# 🎭 FakeContext

> 包名:`org.lsposed.lspd.util`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/util/FakeContext.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/util/FakeContext.java) ↗


## 📋 职责

伪 Context(供无 context 处反射)。

## 🔑 公开 API / 方法

```java
public String getPackageName()
public Resources getResources()
public String getOpPackageName()
public ApplicationInfo getApplicationInfo()
public ContentResolver getContentResolver()
public int getUserId()
public UserHandle getUser()
public String getAttributionTag()
public Context createPackageContext(String packageName, int flags)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
