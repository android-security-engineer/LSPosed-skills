# 🎨 XResources

> 包名:`android.content.res`

> 源文件: [`core/src/main/java/android/content/res/XResources.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/core/src/main/java/android/content/res/XResources.java) ↗


## 📋 职责

资源 hook:setReplacement/hookLayout。

## 📖 类说明

{@link android.content.res.Resources} subclass that allows replacing individual resources. &lt;p&gt;Xposed replaces the standard resources with this class, which overrides the methods used for retrieving individual resources and adds possibilities to replace them. These replacements can be set using the methods made available via the API methods in this class.

## 🔑 公开 API / 方法

```java
public boolean isFirstLoad()
public void setPackageNameForResDir(String packageName, String resDir)
public String getPackageName()
public String getPackageNameDuringConstruction()
public void init(ThreadLocal<Object> latestResKey)
protected void afterHookedMethod(MethodHookParam param)
protected void beforeHookedMethod(MethodHookParam param)
public boolean equals(String pkg, String name, String type, int id)
public void setReplacement(int id, Object replacement)
public void setReplacement(String fullName, Object replacement)
public void setReplacement(String pkg, String type, String name, Object replacement)
public void setSystemWideReplacement(int id, Object replacement)
public void setSystemWideReplacement(String fullName, Object replacement)
public void setSystemWideReplacement(String pkg, String type, String name, Object replacement)
public XmlResourceParser getAnimation(int id)
public boolean getBoolean(int id)
public int getColor(int id)
public ColorStateList getColorStateList(int id)
public float getDimension(int id)
public int getDimensionPixelOffset(int id)
public int getDimensionPixelSize(int id)
public Drawable getDrawable(int id)
public Drawable getDrawable(int id, Theme theme)
public Drawable getDrawableForDensity(int id, int density)
public Drawable getDrawableForDensity(int id, int density, Theme theme)
public float getFloat(int id)
public Typeface getFont(int id)
public float getFraction(int id, int base, int pbase)
public int getInteger(int id)
public int[] getIntArray(int id)
public XmlResourceParser getLayout(int id)
public Movie getMovie(int id)
public CharSequence getQuantityText(int id, int quantity)
public String[] getStringArray(int id)
public CharSequence getText(int id)
public CharSequence getText(int id, CharSequence def)
public CharSequence[] getTextArray(int id)
public void getValue(int id, TypedValue outValue, boolean resolveRefs)
public void getValueForDensity(int id, int density, TypedValue outValue, boolean resolveRefs)
public XmlResourceParser getXml(int id)
```

## 🔗 相关

- [📚 API 参考](../../../api/index.md)
- [🧠 core 模块](../../../modules/core.md)
