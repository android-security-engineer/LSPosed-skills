# 📞 service

> 源文件: [`magisk-loader/src/main/jni/src/service.h`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/magisk-loader/src/main/jni/src/service.h) ↗


## 📋 职责

Service 声明。

## 🔑 公开 API / 方法

```cpp
inline bool transact(const lsplant::ScopedLocalRef<jobject> &binder, jint transaction_code)
public:
        inline static Service* instance()
inline static std::unique_ptr<Service> ReleaseInstance()
```

## 🔗 相关

- [🧲 magisk-loader 模块](../../../modules/magisk-loader.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
