import { defineConfig } from 'vitepress'
import { withMermaid } from 'vitepress-plugin-mermaid'

// 仓库源码 URL 前缀(锁定到 commit,避免文件移动后链接失效)
const REPO_BLOB = 'https://github.com/android-security-engineer/LSPosed-skills/blob/df74d83eb03a44cc6ad268841ac2ada28d077c77/'

export default withMermaid(defineConfig({
  title: 'LSPosed',
  description: '基于 LSPlant 的 ART Hook 框架 · 完整开发者文档',
  lang: 'zh-CN',
  srcDir: 'docs',
  lastUpdated: true,
  cleanUrls: true,
  // 暴露给所有 markdown 的全局变量:{{ $frontmatter }} 之外,通过 markdown.it 的 {{ SRC_REPO }}
  // 这里用 vite 的 define 把 $SRC_REPO 注入运行时;文档里用相对路径 + 自定义处理。
  head: [
    ['link', { rel: 'icon', type: 'image/svg+xml', href: '/logo.svg' }],
    ['meta', { name: 'theme-color', content: '#42b983' }]
  ],
  markdown: {
    // 外部链接(含 github.com)在新标签打开
    externalLinks: { target: '_blank', rel: 'noopener noreferrer' }
  },
  vite: {
    define: {
      // 文档 frontmatter / 代码中可用
      __REPO_BLOB__: JSON.stringify(REPO_BLOB)
    }
  },
  themeConfig: {
    logo: '/logo.svg',
    siteTitle: 'LSPosed',
    nav: [
      { text: '指南', link: '/guide/introduction' },
      { text: '架构', link: '/architecture/overview' },
      { text: '模块', link: '/modules/magisk-loader' },
      { text: 'HookBridge', link: '/hookbridge/introduction' },
      { text: '开发', link: '/development/build' },
      { text: 'GitHub', link: 'https://github.com/LSPosed/LSPosed' }
    ],
    sidebar: {
      '/guide/': [
        {
          text: '开始',
          collapsed: false,
          items: [
            { text: '🚀 项目介绍', link: '/guide/introduction' },
            { text: '✨ 特性总览', link: '/guide/features' },
            { text: '⚡ 快速开始', link: '/guide/quick-start' },
            { text: '📦 安装', link: '/guide/install' },
            { text: '🔄 升级与卸载', link: '/guide/upgrade' }
          ]
        },
        {
          text: '使用',
          collapsed: false,
          items: [
            { text: '👨‍💻 Manager 使用', link: '/guide/manager' },
            { text: '🧩 启用模块', link: '/guide/enable-module' },
            { text: '🎯 作用域', link: '/guide/scope' },
            { text: '📋 模块仓库', link: '/guide/repo' },
            { text: '🐛 日志与排障', link: '/guide/troubleshooting' }
          ]
        },
        {
          text: '概念',
          collapsed: true,
          items: [
            { text: '🧬 什么是 Xposed', link: '/guide/what-is-xposed' },
            { text: '🎨 ART Hook 原理', link: '/guide/art-hook' },
            { text: '🌱 Zygote 注入', link: '/guide/zygote-injection' },
            { text: '🧱 Riru vs Zygisk', link: '/guide/riru-vs-zygisk' }
          ]
        }
      ],
      '/architecture/': [
        {
          text: '系统架构',
          items: [
            { text: '🏗️ 总览', link: '/architecture/overview' },
            { text: '🔄 启动数据流', link: '/architecture/dataflow' },
            { text: '🧩 多进程模型', link: '/architecture/multiprocess' },
            { text: '🛡️ 安全模型', link: '/architecture/security' },
            { text: '🌉 Binder 通信', link: '/architecture/binder' }
          ]
        }
      ],
      '/modules/': [
        {
          text: 'Gradle 子模块',
          items: [
            { text: '🧲 magisk-loader', link: '/modules/magisk-loader' },
            { text: '🧠 core', link: '/modules/core' },
            { text: '👻 daemon', link: '/modules/daemon' },
            { text: '📜 services (AIDL)', link: '/modules/services' },
            { text: '📱 app (Manager)', link: '/modules/app' },
            { text: '⚙️ dex2oat', link: '/modules/dex2oat' },
            { text: '🕶️ hiddenapi', link: '/modules/hiddenapi' },
            { text: '📚 external', link: '/modules/external' }
          ]
        }
      ],
      '/hookbridge/': [
        {
          text: 'AI 驱动动态 Hook',
          items: [
            { text: '🎯 介绍', link: '/hookbridge/introduction' },
            { text: '💡 解决了什么问题', link: '/hookbridge/problem' },
            { text: '🏗️ 架构设计', link: '/hookbridge/architecture' },
            { text: '📡 通信通道', link: '/hookbridge/channels' },
            { text: '🔧 模块实现', link: '/hookbridge/module' },
            { text: '🖥️ MCP Server', link: '/hookbridge/mcp-server' },
            { text: '📜 命令协议', link: '/hookbridge/protocol' },
            { text: '📊 事件格式', link: '/hookbridge/events' },
            { text: '🚀 快速开始', link: '/hookbridge/quick-start' },
            { text: '🛡️ 安全提示', link: '/hookbridge/security' }
          ]
        }
      ],
      '/development/': [
        {
          text: '开发指南',
          items: [
            { text: '🔨 构建项目', link: '/development/build' },
            { text: '🧪 构建验证', link: '/development/verify' },
            { text: '🎨 编写 Xposed 模块', link: '/development/write-module' },
            { text: '🌐 libxposed API', link: '/development/libxposed-api' },
            { text: '🗂️ 项目约定', link: '/development/conventions' },
            { text: '🏷️ 版本号', link: '/development/versioning' },
            { text: '📥 贡献', link: '/development/contributing' }
          ]
        }
      ],
      '/api/': [
        {
          text: 'API 参考',
          items: [
            { text: '📚 API 索引', link: '/api/index' },
            { text: '🌉 XposedBridge', link: '/api/xposedbridge' },
            { text: '🛠️ XposedHelpers', link: '/api/xposedhelpers' },
            { text: '🎣 XC_MethodHook', link: '/api/method-hook' },
            { text: '🔁 XC_MethodReplacement', link: '/api/method-replacement' },
            { text: '📦 IXposedHookLoadPackage', link: '/api/hook-load-package' },
            { text: '🎨 XResources', link: '/api/xresources' }
          ]
        }
      ],
      '/deployment/': [
        {
          text: '部署',
          items: [
            { text: '🏗️ CI/CD', link: '/deployment/cicd' },
            { text: '🌍 GitHub Pages', link: '/deployment/github-pages' },
            { text: '🚢 发布', link: '/deployment/release' }
          ]
        }
      ],
      '/reference/': [
        {
          text: '参考',
          items: [
            { text: '📖 术语表', link: '/reference/glossary' },
            { text: '🔗 相关项目', link: '/reference/projects' },
            { text: '❓ FAQ', link: '/reference/faq' }
          ]
        },
        {
          text: '类参考(源码级)',
          collapsed: true,
          items: [
            { text: '📖 总索引', link: '/reference/classes/' },
            { text: '🔗 core · 引导 Hooker', link: '/reference/classes/core-hooker/' },
            { text: '🌉 core · 现代实现', link: '/reference/classes/core-impl/' },
            { text: '🧩 core · 经典 Xposed API', link: '/reference/classes/core-xposed/' },
            { text: '🧬 core · Native/JNI', link: '/reference/classes/core-native/' },
            { text: '🧰 core · 工具与入口', link: '/reference/classes/core-util/' },
            { text: '👻 daemon · 服务', link: '/reference/classes/daemon-service/' },
            { text: '🧲 magisk-loader', link: '/reference/classes/magisk/' },
            { text: '📜 services · AIDL', link: '/reference/classes/services-aidl/' },
            { text: '🤖 HookBridge', link: '/reference/classes/hookbridge/' },
            { text: '📱 app · Manager', link: '/reference/classes/app/' },
            { text: '⚙️ dex2oat', link: '/reference/classes/dex2oat/' },
            { text: '🕶️ hiddenapi', link: '/reference/classes/hiddenapi/' }
          ]
        },
        {
          text: '专题:功能点深度',
          collapsed: true,
          items: [
            { text: '📚 专题总索引', link: '/topics/' },
            { text: '🧬 引导 hook 链', link: '/topics/bootstrap-hooks' },
            { text: '🧱 去内联(deopt)', link: '/topics/deopt' },
            { text: '📂 dex 加载接管', link: '/topics/dex-loading' },
            { text: '🎨 资源 hook', link: '/topics/resource-hook' },
            { text: '🌱 zygote fork 钩子', link: '/topics/fork-callbacks' },
            { text: '🕶️ 入口类混淆', link: '/topics/obfuscation' },
            { text: '🧠 InMemoryDexClassLoader', link: '/topics/in-memory-dex' },
            { text: '🗄️ SQLite 配置存储', link: '/topics/sqlite-config' },
            { text: '🎯 作用域缓存', link: '/topics/scope-cache' },
            { text: '📑 模块入口清单', link: '/topics/module-manifest' },
            { text: '🔁 命令轮询与去重', link: '/topics/polling-dedup' },
            { text: '↩️ 返回值覆盖', link: '/topics/return-override' },
            { text: '📦 安全序列化', link: '/topics/value-dump-strategy' },
            { text: '📜 logcat 事件流', link: '/topics/logcat-events' },
            { text: '📡 openRemoteFile', link: '/topics/open-remote-file' },
            { text: '🔐 Binder 鉴权', link: '/topics/binder-auth' },
            { text: '📦 仓库加载', link: '/topics/repo-loader' },
            { text: '🎯 scope 适配器', link: '/topics/scope-adapter' }
          ]
        }
      ]
    },
    socialLinks: [
      { icon: 'github', link: 'https://github.com/LSPosed/LSPosed' }
    ],
    footer: {
      message: '基于 GPL-3.0 许可发布',
      copyright: 'Copyright © 2021 - 至今 LSPosed Contributors'
    },
    search: { provider: 'local' },
    outline: { level: [2, 3], label: '本页导航' },
    docFooter: { prev: '上一篇', next: '下一篇' },
    lastUpdatedText: '最后更新',
    returnToTopLabel: '回到顶部',
    sidebarMenuLabel: '菜单',
    darkModeSwitchLabel: '主题',
  }
}))

// REPO_BLOB 已通过 vite.define 注入为 __REPO_BLOB__;
// 文档内源码链接直接写完整 GitHub URL(见 docs/reference/classes/ 各页)。
