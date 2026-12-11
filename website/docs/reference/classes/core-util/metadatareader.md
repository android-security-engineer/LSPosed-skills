# 📑 MetaDataReader

> 包名:`org.lsposed.lspd.util`

> 源文件: [`core/src/main/java/org/lsposed/lspd/util/MetaDataReader.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/util/MetaDataReader.java) ↗


## 📋 职责

APK meta 读取。

## 🔑 公开 API / 方法

```java
public Map<String, Object> getMetaData(File apk)
public NodeVisitor child(String ns, String name)
public byte[] getBytesFromInputStream(InputStream inputStream)
public void attr(String ns, String name, int resourceId, int type, Object obj)
public void end()
public int extractIntPart(String str)
public String name =
public Object value =
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
