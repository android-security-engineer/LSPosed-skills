/*
 * This file is part of LSPosed.
 *
 * LSPosed is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LSPosed is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LSPosed.  If not, see <https://www.gnu.org/licenses/>.
 *
 * Copyright (C) 2021 - 2024 LSPosed Contributors
 */

plugins {
    alias(libs.plugins.agp.app)
}

// 独立的 Xposed 模块 APK,不进 LSPosed 刷机包(magisk-loader 的 zipAll)。
// sdk / java17 / versionCode / versionName 由根 build.gradle.kts 的 subprojects 块统一注入。
android {
    namespace = "org.lsposed.hookbridge"

    defaultConfig {
        applicationId = "org.lsposed.hookbridge"
        multiDexEnabled = false
    }

    buildTypes {
        release {
            // 关闭 minify:现代 libxposed API 通过反射查找 @BeforeInvocation/@AfterInvocation
            // 静态方法,R8 可能误删或改签名。MVP 保持关闭最稳妥。
            isMinifyEnabled = false
        }
    }
}

dependencies {
    // Xposed API 类必须以 compileOnly 引入,禁止打进模块 APK
    // (见 core/.../LSPosedContext.loadModule 第 99-104 行的校验)。
    compileOnly(libs.libxposed.api)
    compileOnly(libs.androidx.annotation)
}
