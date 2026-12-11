# 🚀 HookBridge 快速开始

从装模块到完成一次 AI 驱动动态分析的全流程。

## 📋 前置

- ✅ 设备已 root,装好 Magisk + LSPosed(Riru 或 Zygisk),`adb` 在 PATH。
- ✅ 已装 LSPosed 并能正常启用普通模块。
- ✅ Python ≥ 3.10(运行 MCP server)。

## 1️⃣ 构建 HookBridge APK

```bash
# 仓库根,先满足前置(submodule + libxposed 到 mavenLocal,见 ../development/build.md)
./gradlew :module-hookbridge:assembleDebug
# 产物: module-hookbridge/build/outputs/apk/debug/module-hookbridge-debug.apk
```

验证入口清单已进 APK:
```bash
unzip -l module-hookbridge/build/outputs/apk/debug/module-hookbridge-debug.apk \
  | grep META-INF/xposed/java_init.list
```

## 2️⃣ 安装并启用

```bash
adb install module-hookbridge/build/outputs/apk/debug/module-hookbridge-debug.apk
```

LSPosed Manager → 模块 → 启用 **HookBridge** → 作用域勾选目标 app → 强停目标 app。

## 3️⃣ 启动 MCP server

```bash
cd tools/mcp-hookbridge
python -m venv .venv && . .venv/bin/activate
pip install mcp
python server.py
```

接入 Claude Code 见 [MCP Server](./mcp-server.md)。

## 4️⃣ 观察就绪

```bash
adb logcat -s HookBridge:I
# 看到 {"event":"package_loaded","package":"com.target.app",...}
```

## 5️⃣ 下发 hook

让 AI(或手动调工具):
```
add_hook("com.target.app", "com.target.app.LicenseChecker", "isPro", [])
```

观察 `ack` 事件确认安装成功。

## 6️⃣ 触发并读事件

在设备上操作目标 app 触发该方法,然后:
```
read_events("com.target.app")
```
看到 `call` 事件,含 `result`。

## 7️⃣ 改写返回值

```
set_return("com.target.app", "h_com.target.app.LicenseChecker#isPro()", true)
```
再次触发,`read_events` 确认返回值已被改写。

## 📚 延伸

- [🖥️ MCP Server](./mcp-server.md)
- [🛡️ 安全提示](./security.md)

## 📊 闭环流程(mermaid)

```mermaid
flowchart LR
    Build[./gradlew assembleDebug] --> Install[adb install APK]
    Install --> Enable[Manager 启用模块<br/>勾选 scope]
    Enable --> Stop[强停目标 app]
    Stop --> MCP[启动 MCP server]
    MCP --> Add[add_hook]
    Add --> Trigger[操作目标 app 触发方法]
    Trigger --> Read[read_events 看 call]
    Read --> Set[set_return 改返回值]
    Set --> Verify[再触发,read_events 验证]
```
