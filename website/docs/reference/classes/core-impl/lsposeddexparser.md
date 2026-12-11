# 📜 LSPosedDexParser

> 包名:`org.lsposed.lspd.impl.utils`

> 源文件: [`core/src/main/java/org/lsposed/lspd/impl/utils/LSPosedDexParser.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/impl/utils/LSPosedDexParser.java) ↗


## 📋 职责

dex 解析器实现。

## 🔑 公开 API / 方法

```java
public int getId()
public int compareTo(Self o)
public String getString()
public StringId getDescriptor()
public StringId getShorty()
public TypeId getReturnType()
public TypeId[] getParameters()
public TypeId getType()
public TypeId getDeclaringClass()
public StringId getName()
public ProtoId getPrototype()
public Value[] getValues()
public int getVisibility()
public Element[] getElements()
public byte[] getValue()
public int getValueType()
public StringId[] getStringId()
public TypeId[] getTypeId()
public FieldId[] getFieldId()
public MethodId[] getMethodId()
public ProtoId[] getProtoId()
public Annotation[] getAnnotations()
public Array[] getArrays()
```

## 🔗 相关

- [🌐 libxposed API](../../../development/libxposed-api.md)
- [🧠 core 模块](../../../modules/core.md)
