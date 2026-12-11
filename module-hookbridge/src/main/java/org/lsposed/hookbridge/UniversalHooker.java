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

import io.github.libxposed.api.XposedInterface;
import io.github.libxposed.api.annotations.AfterInvocation;
import io.github.libxposed.api.annotations.BeforeInvocation;
import io.github.libxposed.api.annotations.XposedHooker;

/**
 * 通用 Hooker:所有被动态安装的 hook 都复用这一个类。
 *
 * 现代 libxposed API 要求 Hooker 类带 {@link XposedHooker} 注解,并提供 public static 的
 * {@link BeforeInvocation} / {@link AfterInvocation} 方法(参数校验见
 * core/.../LSPosedBridge.doHook)。这里把回调转交给 {@link HookManager},由它按
 * {@code callback.getMember()} 反查对应的 hookId、执行返回值覆盖并上报事件。
 */
@XposedHooker
public final class UniversalHooker implements XposedInterface.Hooker {

    @BeforeInvocation
    public static void before(XposedInterface.BeforeHookCallback callback) {
        try {
            HookManager.onBefore(callback);
        } catch (Throwable ignored) {
            // Hooker 内异常会被框架吞掉并重置 result,这里再兜一层避免影响目标 app
        }
    }

    @AfterInvocation
    public static void after(XposedInterface.AfterHookCallback callback) {
        try {
            HookManager.onAfter(callback);
        } catch (Throwable ignored) {
        }
    }
}
