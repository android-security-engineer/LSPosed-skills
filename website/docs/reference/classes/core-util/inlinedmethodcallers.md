# 🧱 InlinedMethodCallers

> 包名:`org.lsposed.lspd.deopt`

> 源文件: [`core/src/main/java/org/lsposed/lspd/deopt/InlinedMethodCallers.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/org/lsposed/lspd/deopt/InlinedMethodCallers.java) ↗


## 📋 职责

内联方法调用方分析。

## 📖 类说明

Providing a whitelist of methods which are the callers of the target methods we want to hook. Because the target methods are inlined into the callers, we deoptimize the callers to run in intercept mode to make target methods hookable. &lt;p&gt; Only for methods which are included in pre-compiled framework codes. TODO recompile system apps and priv-apps since their original dex files are available

## 🔑 公开 API / 方法

```java
public HashMap<String, Object[][]> getAll()
public Object[][] get(String where)
public static final String KEY_BOOT_IMAGE =
public static final String KEY_BOOT_IMAGE_MIUI_RES =
public static final String KEY_SYSTEM_SERVER =
```

## 🔗 相关

- [🧠 core 模块](../../../modules/core.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
