# 🔨 构建项目

## 📋 前置依赖

| 依赖 | 版本 |
|------|------|
| JDK | 17 |
| Android compileSdk | 34 |
| NDK | `26.1.10909125` |
| Build-tools | `34.0.0` |
| CMake | 3.22.1+ |
| minSdk / targetSdk | 27 / 34 |
| Java source | 17(hiddenapi 桩 Java 8) |

## 🧩 submodule 必须先初始化

native 代码依赖 `external/` 下 submodule:

```bash
git submodule update --init --recursive   # external/lsplant, dobby, fmt, cxx
```

## 📦 libxposed 依赖发布到 mavenLocal

`libs.libxposed.api`/`interface` 从 **mavenLocal** 解析(不在公共仓库,`io.github.libxposed` 只从 mavenLocal 取)。仓库外 clone 后:

```bash
# clone libxposed/api 与 libxposed/service,分别:
./gradlew publishToMavenLocal
```

## 🏗️ 构建命令

打包全部 flavor 的 Magisk zip(CI 主命令,产物在 `magisk-loader/release/`):

```bash
./gradlew zipAll
```

单个 flavor / buildType(flavor=`Riru`/`Zygisk`,buildType=`Debug`/`Release`):

```bash
./gradlew :magisk-loader:assembleZygiskDebug
./gradlew :app:assembleDebug          # 仅构建 manager APK
./gradlew :module-hookbridge:assembleDebug   # HookBridge 模块(不进 zipAll)
```

## 🔍 Lint

子项目默认 `abortOnError = true`、`checkReleaseBuilds = false`:

```bash
./gradlew :app:lintDebug
```

## ✍️ Release 签名

从 `gradle.properties` 读:`androidStoreFile` / `androidStorePassword` / `androidKeyAlias` / `androidKeyPassword`(本地默认不存在,debug 构建无需)。

## 📚 延伸

- [🧪 构建验证](./verify.md)
- [🗂️ 项目约定](./conventions.md)
- [🏷️ 版本号](./versioning.md)

## 📊 构建依赖与流程(mermaid)

```mermaid
flowchart TD
    Pre1[git submodule update --init --recursive] --> Ext[external/lsplant,dobby,fmt,cxx]
    Pre2[libxposed publishToMavenLocal] --> ML[io.github.libxposed 可解析]
    Ext --> Build[./gradlew zipAll / assembleXxx]
    ML --> Build
    Build --> Native[native: NDK 26.1 + CMake 3.22.1<br/>四 ABI]
    Build --> Java[Java/Kotlin 17]
    Native --> Zip[magisk-loader/release/*.zip<br/>含 app+daemon+dex2oat+magisk_module]
    Java --> Zip
```

## 🧩 构建矩阵

| 维度 | 取值 |
|------|------|
| flavor | `Riru` / `Zygisk` |
| buildType | `Debug` / `Release` |
| ABI | `arm64-v8a` / `armeabi-v7a` / `x86` / `x86_64` |
| 组合数 | 2 × 2 × 4 = 16(zipAll 全打包) |

## 🔧 native 构建配置(根 `cmaker` 块)

```kotlin
cmaker {
    default {
        arguments.addAll(arrayOf(
            "-DEXTERNAL_ROOT=${File(rootDir.absolutePath, "external")}",
            "-DCORE_ROOT=${File(rootDir.absolutePath, "core/src/main/jni")}",
            "-DANDROID_STL=none"
        ))
        val flags = arrayOf(
            "-DINJECTED_AID=$injectedPackageUid",   // 注入 AID 注入到 native
            "-Wno-gnu-string-literal-operator-template",
            "-Wno-c++2b-extensions",
        )
        cFlags.addAll(flags); cppFlags.addAll(flags)
        abiFilters("arm64-v8a", "armeabi-v7a", "x86", "x86_64")
    }
    buildTypes {
        if (it.name == "release") {
            arguments += "-DDEBUG_SYMBOLS_PATH=..."  // release 保留符号
        }
    }
}
```

`-DINJECTED_AID=2000` 把注入身份 uid 注入 native,供 `magisk_loader.cpp` 的 `kAidInjected` 使用。
