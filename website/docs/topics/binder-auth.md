# 🔐 Binder 鉴权

## Manager ↔ daemon

通过 `defaultManagerPackageName=org.lsposed.manager` + uid 校验,只有 Manager 能改配置。

## 注入进程 ↔ daemon

通过注入身份 `com.android.shell`(uid 2000)建立 binder。daemon 识别此身份后才提供服务。

## 📚 相关
- [🛡️ 安全模型](../architecture/security.md)
- [🆔 注入身份常量](../development/conventions.md)
