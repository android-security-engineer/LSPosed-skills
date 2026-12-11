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

package org.lsposed.hookbridge;

import androidx.annotation.NonNull;

import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.XposedModule;
import io.github.libxposed.api.XposedModuleInterface.ModuleLoadedParam;
import io.github.libxposed.api.XposedModuleInterface.PackageLoadedParam;

/**
 * HookBridge 模块入口(现代 libxposed 模块)。
 *
 * 由 daemon 在每个被 scope 覆盖的目标 app 进程中实例化(入口清单见
 * META-INF/xposed/java_init.list)。构造签名必须是
 * {@code (XposedInterface, ModuleLoadedParam)}(校验见 core/.../LSPosedContext.loadModule)。
 */
public class HookBridgeModule extends XposedModule {

    public HookBridgeModule(@NonNull XposedInterface base, @NonNull ModuleLoadedParam param) {
        super(base, param);
        // 本模块自身即 XposedInterface(XposedModule 委托给 base),交给 HookManager 使用。
        HookManager.init(this);
    }

    @Override
    public void onPackageLoaded(@NonNull PackageLoadedParam param) {
        super.onPackageLoaded(param);
        // 只在目标 app 的主包(app 进程本身)启动一次命令轮询,避免子进程/共享库包重复。
        if (!param.isFirstPackage()) {
            return;
        }
        var manager = HookManager.get();
        if (manager != null) {
            manager.onPackageLoaded(param.getPackageName(), param.getClassLoader());
        }
    }
}
