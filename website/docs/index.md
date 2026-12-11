---
layout: home

hero:
  name: LSPosed
  text: ART Hook 框架
  tagline: 基于 LSPlant，兼容原版 Xposed API，让模块在内存中改写系统与应用行为
  image:
    src: /logo.svg
    alt: LSPosed
  actions:
    - theme: brand
      text: 🚀 快速开始
      link: /guide/quick-start
    - theme: alt
      text: 📖 项目介绍
      link: /guide/introduction
    - theme: alt
      text: 🤖 HookBridge
      link: /hookbridge/introduction

features:
  - icon: 🧬
    title: LSPlant 引擎
    details: 自研 ART 方法 hook 框架，稳定支持 Android 8.1 ~ 14，四架构全覆盖。
    link: /modules/external
  - icon: 🌱
    title: Zygote 注入
    details: 通过 Magisk / Riru / Zygisk 在 zygote fork 时挂钩，覆盖 system_server 与所有应用进程。
    link: /guide/zygote-injection
  - icon: 🧩
    title: 多进程架构
    details: magisk-loader / core / daemon / app 分工清晰，经 Binder AIDL 跨进程协作。
    link: /architecture/overview
  - icon: 👻
    title: 特权守护进程
    details: 独立 daemon 负责配置管理、模块作用域、dex2oat 控制与日志收集。
    link: /modules/daemon
  - icon: 🕶️
    title: 隐藏 API 桥接
    details: 编译期桩 + 运行时反射桥接，直接引用平台内部类。
    link: /modules/hiddenapi
  - icon: 🤖
    title: AI 动态 Hook
    details: HookBridge 模块 + MCP server，让 AI Agent 运行时下发 hook，Frida 式分析交给 AI。
    link: /hookbridge/introduction
---
