# 项目上传至 GitHub 计划

## 项目概述
- **项目名称**: money (审批管理系统)
- **项目结构**: 多模块项目
  - `DemoApp/` - Spring Boot 后端
  - `demo-app-frontend/` - Vue.js PC 前端
  - `demo-app-mobile/` - Vue.js 移动端
- **当前状态**: 未初始化 Git 仓库

---

## 执行步骤

### 步骤 1: 初始化本地 Git 仓库
在根目录执行：
```bash
cd /Users/alexwu/Downloads/AI大模型/traeDemo/money
git init
```

### 步骤 2: 创建 .gitignore 文件
需要为不同模块创建合适的 .gitignore 文件，排除不需要版本控制的文件：

**根目录 .gitignore**：
```
# IDE
.idea/
*.iml
.vscode/settings.json

# OS
.DS_Store
Thumbs.db
```

**DemoApp/.gitignore**（Java/Maven）：
```
# Maven
target/
*.jar
*.war
*.ear

# IDE
.classpath
.project
.settings/

# Logs
*.log
logs/

# Local config
application-local.yml
application-dev.yml
```

**前端项目 .gitignore**（Vue.js）：
```
# Dependencies
node_modules/

# Build
dist/

# Local env files
.env.local
.env.*.local

# Log files
npm-debug.log*
yarn-debug.log*
yarn-error.log*
```

### 步骤 3: 添加文件到 Git 暂存区
```bash
git add .
```

### 步骤 4: 提交初始代码
```bash
git commit -m "Initial commit: 审批管理系统

包含模块:
- DemoApp: Spring Boot 后端服务
- demo-app-frontend: Vue.js PC 前端
- demo-app-mobile: Vue.js 移动端"
```

### 步骤 5: 在 GitHub 创建远程仓库
**方案 A: 使用 GitHub CLI (gh)**
```bash
# 检查是否已登录
git auth status

# 创建私有仓库
git repo create money --private --source=. --remote=origin --push

# 或创建公开仓库
git repo create money --public --source=. --remote=origin --push
```

**方案 B: 使用 GitHub 网页 + 命令行**
1. 访问 https://github.com/new
2. 填写仓库名称: `money`
3. 选择 Public 或 Private
4. 不勾选 "Initialize this repository with a README"
5. 点击 "Create repository"
6. 执行命令：
```bash
git remote add origin https://github.com/用户名/money.git
git branch -M main
git push -u origin main
```

### 步骤 6: 验证上传
```bash
# 查看远程仓库地址
git remote -v

# 查看提交历史
git log --oneline
```

---

## 注意事项

1. **敏感信息检查**
   - 确保没有提交数据库密码、API 密钥等敏感信息
   - 检查 `application.yml` 中的配置

2. **大文件处理**
   - 如果项目中有大文件，考虑使用 Git LFS

3. **后续开发工作流**
   ```bash
   # 日常开发流程
   git add .
   git commit -m "描述信息"
   git push origin main
   ```

---

## 需要用户确认的事项

1. **GitHub 仓库名称**: 是否使用 `money` 作为仓库名？
2. **仓库可见性**: 公开(Public) 还是 私有(Private)？
3. **GitHub 账号**: 是否已配置好 Git 用户名和邮箱？
   ```bash
   git config --global user.name "Your Name"
   git config --global user.email "your.email@example.com"
   ```
4. **GitHub CLI**: 是否已安装 `gh` 命令行工具？（可选）
