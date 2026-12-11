# HookBridge —— AI 驱动的通用动态 Hook 模块

一个独立的现代 **Xposed 模块**,把 LSPosed 的 hook 能力从「编译期写死」变成「运行时下发」:
AI Agent(经 [`tools/mcp-hookbridge`](../tools/mcp-hookbridge/) 的 MCP server)可对任意被 scope
覆盖的目标 app 实时安装/移除 hook、dump 参数/返回值/堆栈、改写返回值。Frida 式动态分析交给 AI。

> **MVP 不改 LSPosed 框架核心**(core / daemon / services 一行未动),仅新增本模块与 PC 工具。
> 它是**单独安装**的 Xposed 模块,不进 LSPosed 刷机包。

## 为什么这样设计

模块代码运行在**目标 app 进程内**,受该 app 的 UID/SELinux 沙箱约束,若目标 app 无 `INTERNET`
权限则无法开 socket——所以「模块内 socket + adb forward」不通用。因此:

- **命令下发**复用 LSPosed 现成的特权 binder 通道 `openRemoteFile()`(只读读取 daemon 的模块
  目录 `/data/adb/lspd/modules/<userId>/org.lsposed.hookbridge/files/`,绕过 app 沙箱);
  PC 侧用 root 写 `commands.json`。
- **事件回传**走 logcat(`Log.i("HookBridge", json)`):模块进程内唯一免权限的对外事件流。

命令文件在**模块自己的** daemon 目录下,所有目标进程共读同一份,靠命令里的 `package` 字段区分。

## 组成

| 文件 | 职责 |
|------|------|
| `HookBridgeModule` | 模块入口(`extends XposedModule`);`onPackageLoaded` 在目标进程启动命令轮询 |
| `HookManager` | 轮询 `commands.json`、反射定位方法 → `api.hook(...)`、命中时序列化事件到 logcat |
| `UniversalHooker` | 所有 hook 复用的 `@XposedHooker`,`@BeforeInvocation`/`@AfterInvocation` 转发给 HookManager |
| `ValueDump` | 安全 JSON 序列化(深度/集合/字段截断、循环引用保护、不主动调业务 `toString`) |

入口清单:`src/main/resources/META-INF/xposed/java_init.list`(daemon 读此清单识别现代模块,
见 `ConfigFileManager.loadModule`)。

## 构建

```bash
# 需先满足仓库根 CLAUDE.md 的前置条件:submodule 初始化 + libxposed 发布到 mavenLocal
./gradlew :module-hookbridge:assembleDebug
# 产物: module-hookbridge/build/outputs/apk/debug/module-hookbridge-debug.apk
```

验证入口清单已进 APK:

```bash
unzip -l module-hookbridge/build/outputs/apk/debug/module-hookbridge-debug.apk \
  | grep META-INF/xposed/java_init.list
```

## 安装与使用

1. `adb install` 该 APK。
2. 打开 LSPosed manager → 模块 → 启用 **HookBridge** → 勾选目标 app 的 scope → 强停/重启目标 app。
3. 启动 PC 端 MCP server(见 [`tools/mcp-hookbridge/README.md`](../tools/mcp-hookbridge/README.md))。
4. 让 AI Agent 调 `add_hook` / `read_events` / `set_return` 完成动态分析闭环。

`adb logcat -s HookBridge:I` 可直接观察事件流(模块就绪、命令 ack、方法命中)。

## 命令 / 事件协议

`commands.json`(PC 写,模块只读轮询):

```jsonc
{ "version": 1, "commands": [
  { "id": "add_1", "op": "add_hook", "package": "com.target",
    "class": "com.target.Foo", "method": "check", "params": ["java.lang.String","int"] },
  { "id": "rm_1",  "op": "remove_hook", "package": "com.target", "hookId": "h_com.target.Foo#check(java.lang.String,int)" },
  { "id": "ret_1", "op": "set_return",  "package": "com.target", "hookId": "h_...", "value": true }
] }
```

- 模块按命令 `id` 去重;`package` 为 `"*"` 表示所有进程。构造器用 `"method": "<init>"`。
- 事件格式见 [`tools/mcp-hookbridge/README.md`](../tools/mcp-hookbridge/README.md#事件-json-格式)。

## 安全提示

本模块提供任意方法 hook 与返回值改写能力,仅用于**授权的**安全分析、逆向研究、CTF 与自有 app
调试。启用后请只对自己有权测试的目标勾选 scope。
