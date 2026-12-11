# 🏗️ CI/CD

LSPosed 用 GitHub Actions 做 CI/CD。

## 📜 框架构建(core.yml)

`.github/workflows/core.yml` —— 构建框架本身,产出 Riru/Zygisk 各 flavor 的 debug/release Magisk zip,产物在 Actions(仅 debug)/Releases(稳定版)。

## 📜 文档站部署(deploy-docs.yml)

`.github/workflows/deploy-docs.yml` —— 部署本 VitePress 文档站到 GitHub Pages。

### 触发
- `push` 到 `master` 且改动 `website/**` 或本 workflow。
- `workflow_dispatch`(手动)。

### 任务
1. **build**:checkout → setup-node 20 → `npm install` → `npm run build` → 上传 `website/.vitepress/dist` 为 Pages artifact。
2. **deploy**:`actions/deploy-pages@v4` 部署,产出 Pages URL。

```yaml
permissions:
  contents: read
  pages: write
  id-token: write
concurrency:
  group: pages
  cancel-in-progress: true
```

## 📜 Crowdin(crowdin.yml)

本地化同步。

## 📚 延伸

- [🌍 GitHub Pages](./github-pages.md)
- [🚢 发布](./release.md)

## 📊 文档站 CI/CD 流程(mermaid)

```mermaid
flowchart LR
    Push[push master<br/>改 website/**] --> Trigger[deploy-docs.yml 触发]
    Trigger --> Build[build job]
    Build --> CO[checkout]
    CO --> Node[setup-node 20]
    Node --> NPM[npm install]
    NPM --> VP[npm run build<br/>vitepress build]
    VP --> Art[upload-pages-artifact<br/>.vitepress/dist]
    Art --> Dep[deploy job]
    Dep --> Pages[deploy-pages@v4<br/>发布到 GitHub Pages]
    Pages --> URL[https://owner.github.io/repo/]
```

## 📊 框架构建 vs 文档构建

```mermaid
flowchart TB
    subgraph Core["core.yml (框架)"]
        C1[push/PR] --> C2[gradle zipAll]
        C2 --> C3[Riru/Zygisk 各 flavor zip]
        C3 --> C4[Actions artifact / Releases]
    end
    subgraph Docs["deploy-docs.yml (文档)"]
        D1[push 改 website/**] --> D2[npm build]
        D2 --> D3[GitHub Pages]
    end
    subgraph Crowd["crowdin.yml (本地化)"]
        CR1[Crowdin 同步] --> CR2[app strings.xml]
    end
```
