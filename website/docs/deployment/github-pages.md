# 🌍 GitHub Pages

文档站基于 VitePress,由 GitHub Actions 构建并部署到 GitHub Pages。

## ✅ 启用 Pages

仓库 → Settings → Pages → Source 选 **GitHub Actions**(不是 branch)。`deploy-docs.yml` 会自动部署。

## 🌐 访问 URL

`https://<owner>.github.io/<repo>/`(默认)。可在 Pages 设置自定义域名。

## 🧪 本地预览

```bash
cd website
npm install
npm run dev       # 开发服务器,热更新
npm run build     # 产物在 .vitepress/dist
npm run preview   # 预览构建产物
```

## 🔄 自动部署

push 到 master 且改了 `website/**` 即触发,见 [CI/CD](./cicd.md)。

## 📚 延伸

- [🏗️ CI/CD](./cicd.md)
- [🔨 构建项目](../development/build.md)

## 📊 本地开发循环(mermaid)

```mermaid
flowchart LR
    Edit[编辑 docs/*.md] --> Dev[npm run dev<br/>热更新 5173]
    Dev --> Preview[浏览器实时预览]
    Edit --> Build[npm run build]
    Build --> Dist[.vitepress/dist]
    Dist --> Prev[npm run preview 4173]
    Push[push master] --> CI[deploy-docs.yml]
    CI --> Live[线上 Pages 站]
```
