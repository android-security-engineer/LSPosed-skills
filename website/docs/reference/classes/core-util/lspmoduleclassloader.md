# 🗂️ LspModuleClassLoader

> 包名:`org.lsposed.lspd.util`

> 源文件: [`core/src/main/java/org/lsposed/lspd/util/LspModuleClassLoader.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/util/LspModuleClassLoader.java) ↗


## 📋 职责

模块类加载器。

## 🔑 公开 API / 方法

```java
protected Class<?> loadClass(String name, boolean resolve)
public String findLibrary(String libraryName)
public String getLdLibraryPath()
protected URL findResource(String name)
protected Enumeration<URL> findResources(String name)
public URL getResource(String name)
public Enumeration<URL> getResources(String name)
public String toString()
public ClassLoader loadApk(String apk,
                                      List<SharedMemory> dexes,
                                      String librarySearchPath,
                                      ClassLoader parent)
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
