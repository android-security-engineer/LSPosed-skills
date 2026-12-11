# 👥 UserService

> 包名:`org.lsposed.lspd.service`

> 源文件: [`daemon/src/main/java/org/lsposed/lspd/service/UserService.java`](https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/daemon/src/main/java/org/lsposed/lspd/service/UserService.java) ↗


## 📋 职责

多用户管理。

## 🔑 公开 API / 方法

```java
public void binderDied()
public IUserManager getUserManager()
public List<UserInfo> getUsers()
public UserInfo getUserInfo(int userId)
public String getUserName(int userId)
public int getProfileParent(int userId)
public boolean isUserUnlocked(int userId)
```

## 🔗 相关

- [👻 daemon 模块](../../../modules/daemon.md)
- [📜 services 模块](../../../modules/services.md)
