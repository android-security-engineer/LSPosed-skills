# 🧱 riru_main

> 源文件: [`magisk-loader/src/main/jni/api/riru_main.cpp`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/magisk-loader/src/main/jni/api/riru_main.cpp) ↗


## 📋 职责

Riru flavor 入口。

## 🔑 公开 API / 方法

```cpp
void onModuleLoaded()
void nativeForkAndSpecializePre(JNIEnv *env, jclass, jint *_uid, jint *,
                                        jintArray *gids, jint *,
                                        jobjectArray *, jint *,
                                        jstring *, jstring *_nice_name,
                                        jintArray *, jintArray *,
                                        jboolean *start_child_zygote, jstring *,
                                        jstring *_app_data_dir, jboolean *,
                                        jobjectArray *,
                                        jobjectArray *,
                                        jboolean *,
                                        jboolean *)
void nativeForkAndSpecializePost(JNIEnv *env, jclass, jint res)
if (res == 0)
void nativeForkSystemServerPre(JNIEnv *env, jclass, uid_t *, gid_t *,
                                       jintArray *, jint *,
                                       jobjectArray *, jlong *,
                                       jlong *)
void nativeForkSystemServerPost(JNIEnv *env, jclass, jint res)
void specializeAppProcessPre(JNIEnv *env, jclass, jint *_uid, jint *,
                                     jintArray *gids, jint *,
                                     jobjectArray *, jint *,
                                     jstring *, jstring *_nice_name,
                                     jboolean *start_child_zygote, jstring *,
                                     jstring *_app_data_dir, jboolean *,
                                     jobjectArray *,
                                     jobjectArray *,
                                     jboolean *,
                                     jboolean *)
void specializeAppProcessPost(JNIEnv *env, jclass)
```

## 🔗 相关

- [🧲 magisk-loader 模块](../../../modules/magisk-loader.md)
- [🔄 启动数据流](../../../architecture/dataflow.md)
