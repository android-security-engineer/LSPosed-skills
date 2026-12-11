# 🛠️ XposedHelpers

`de.robv.android.xposed.XposedHelpers` —— 反射工具方法,简化 hook 代码。

## 🔑 常用方法

### 定位
| 方法 | 说明 |
|------|------|
| `findClass(name, classLoader)` | 找类 |
| `findMethodExact(clazz, name, paramTypes...)` | 找方法 |
| `findField(clazz, name)` | 找字段 |

### hook
| 方法 | 说明 |
|------|------|
| `findAndHookMethod(clazz, name, paramTypes..., callback)` | 定位并 hook |
| `findAndHookMethod(name, classLoader, ...)` | 同上,按类名 |

### 调用 / 字段
| 方法 | 说明 |
|------|------|
| `callMethod(obj, name, args...)` | 调实例方法 |
| `callStaticMethod(clazz, name, args...)` | 调静态方法 |
| `getObjectField(obj, name)` / `setObjectField(obj, name, val)` | 读写字段 |
| `getStaticField...` / `setStaticField...` | 静态字段 |
| `newInstance(clazz, args...)` | 反射创建实例 |

## 📝 示例

```java
Class<?> foo = XposedHelpers.findClass("com.target.Foo", lpparam.classLoader);
XposedHelpers.findAndHookMethod(foo, "check", String.class, new XC_MethodHook() {
    @Override protected void afterHookedMethod(MethodHookParam p) {
        Object secret = XposedHelpers.getObjectField(p.thisObject, "secret");
        // ...
    }
});
```

## 📚 延伸

- [🌉 XposedBridge](./xposedbridge.md)
- [🎣 XC_MethodHook](./method-hook.md)
