# 🌐 ClassPathURLStreamHandler

> 包名:`org.lsposed.lspd.util`

> 源文件: [`core/src/main/java/org/lsposed/lspd/util/ClassPathURLStreamHandler.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/util/ClassPathURLStreamHandler.java) ↗


## 📋 职责

classpath URL 流处理器。

## 🔑 公开 API / 方法

```java
protected URLConnection openConnection(URL url)
protected void finalize()
public void setUseCaches(boolean usecaches)
public void connect()
public JarFile getJarFile()
public InputStream getInputStream()
public void close()
public String getContentType()
public int getContentLength()
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
