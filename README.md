# MT5 后台管理系统

## 🛠 技术栈
- **Frontend**: Vue3 + Element Plus + Axios + Vue Router
- **Backend**: Java 17 + Spring Boot 3.x + MyBatis-Plus + RESTful API
- **Database**: MySQL 8.0
- **容器化**: Docker + Docker Compose

## 🚀 启动指南 (How to Run)

1. 确保 Docker Desktop 已启动。
2. 在根目录执行：
   ```bash
   docker compose up --build
   ```
3. 等待容器启动完成（首次构建约需 3-5 分钟）。

## 🔗 服务地址 (Services)
| 服务 | 地址 |
| :--- | :--- |
| 前端页面 | http://localhost:3000 |
| 后端 API | http://localhost:8965/api/users |
| MySQL | localhost:3366 (user: root / pass: root123456) |

## 🧪 测试账号
- Admin: admin / 123456

## 📋 功能说明

### 左侧导航栏
- 用户管理（默认展开）：用户列表、开户认证、用户冻结、绑卡申请、邀请记录
- 财务管理、交易管理、代理管理、结算管理、营销管理、Banner管理、菜单管理、权限管控、角色管理、系统配置

### 用户列表页面
- **筛选区域**：账号、用户名、真实姓名、账户类型、账户状态、注册时间、开户时间、关键词搜索
- **表格展示**：25+ 列完整展示，支持水平滚动、分页（10/20/50/100条）、跳页
- **操作按钮**：编辑（弹窗修改）、冻结/解冻、解绑卡

### 认证与安全
- JWT 登录 / 注册 / 退出登录
- 路由守卫自动拦截未登录访问
- Token 过期自动跳转登录页

### 数据说明
- 初始化包含 8 条示例数据
- 账户类型：真实 / 模拟 / 代理
- 账户状态：正常 / 冻结 / 禁用 / 归档
- 杠杆倍数默认 1:100

## 🗂 项目结构
```
label-3965/
├── docker-compose.yml              # Docker 容器编排
├── backend/
│   ├── Dockerfile
│   ├── pom.xml
│   ├── settings.xml                # Maven 阿里云镜像
│   ├── db/
│   │   └── init.sql                # 数据库初始化 + 种子数据
│   └── src/main/java/com/mt5/admin/
│       ├── Mt5AdminApplication.java
│       ├── common/                 # 统一响应 Result
│       ├── config/                 # CORS / JWT / MyBatis-Plus / 拦截器
│       ├── controller/             # RESTful API (15个控制器)
│       ├── dto/                    # LoginDTO / UserQueryDTO
│       ├── entity/                 # 全部实体类 (15张表)
│       ├── exception/              # 全局异常处理
│       ├── mapper/                 # MyBatis-Plus Mapper
│       └── service/                # 业务逻辑层
└── frontend/
    ├── Dockerfile
    ├── nginx.conf                  # Nginx + API 反向代理
    ├── package.json
    └── src/
        ├── main.js
        ├── App.vue
        ├── router/                 # 路由配置 + 导航守卫
        ├── api/                    # Axios API 封装
        ├── utils/                  # request.js (Token 拦截器)
        ├── styles/                 # 深色导航 + 浅色内容区
        └── views/
            ├── Layout.vue          # 侧边栏布局 + 退出登录
            ├── login/              # 登录 / 注册页面
            ├── user/               # 用户列表 / 开户认证 / 冻结 / 绑卡 / 邀请
            ├── finance/            # 财务管理
            ├── trade/              # 交易管理
            ├── agent/              # 代理管理
            ├── settlement/         # 结算管理
            ├── marketing/          # 营销管理
            ├── banner/             # Banner管理
            ├── menu/               # 菜单管理
            ├── permission/         # 权限管控
            ├── role/               # 角色管理
            └── system/             # 系统配置
```
