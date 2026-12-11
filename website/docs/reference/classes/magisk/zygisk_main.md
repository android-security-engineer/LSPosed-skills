# 🧱 zygisk_main

> 源文件: [`magisk-loader/src/main/jni/api/zygisk_main.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/magisk-loader/src/main/jni/api/zygisk_main.cpp) ↗


## 📋 职责

Zygisk flavor 入口。

## 🔑 公开 API / 方法

```cpp
void onLoad(zygisk::Api *api, JNIEnv *env) override
void preAppSpecialize(zygisk::AppSpecializeArgs *args) override
void postAppSpecialize(const zygisk::AppSpecializeArgs *args) override
void preServerSpecialize([[maybe_unused]] zygisk::ServerSpecializeArgs *args) override
void postServerSpecialize([[maybe_unused]] const zygisk::ServerSpecializeArgs *args) override
```

## 🔗 相关

- [🧲 magisk-loader 模块](../../../modules/magisk-loader.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
