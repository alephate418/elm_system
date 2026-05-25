# 饿了么校园版 - 后端管理系统

基于 Spring Boot + Vue 3 的外卖订餐系统，包含商家管理、订单管理、用户管理等功能。

## 技术栈

### 后端
- **框架**: Spring Boot 3.5.6
- **数据库**: MySQL 8.0+
- **ORM**: MyBatis Plus 3.5.14
- **语言**: Java 21

### 前端
- **框架**: Vue 3 + Vite 6
- **UI组件**: Element Plus
- **路由**: Vue Router 4
- **状态管理**: Pinia
- **样式**: UnoCSS

## 环境要求

| 依赖 | 版本要求 |
|------|----------|
| JDK | 21+ |
| MySQL | 8.0+ |
| Node.js | 22+ |
| npm/pnpm | 最新版 |

## 快速开始

### 1. 克隆项目

```bash
git clone <仓库地址>
cd 软件中级实训大作业
```

### 2. 数据库配置

#### 2.1 创建数据库

打开 MySQL 客户端，执行以下命令：

```sql
CREATE DATABASE IF NOT EXISTS elm_second DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE elm_second;
```

#### 2.2 导入数据

执行项目中的 SQL 脚本：

```bash
# 方法一：使用 MySQL 命令行
mysql -u root -p elm_second < elm_SpringBoot/src/main/resources/elm.sql

# 方法二：在 MySQL Workbench 中打开 elm.sql 文件并执行
```

#### 2.3 修改数据库连接配置

编辑 `elm_SpringBoot/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/elm_second?useSSL=false&useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: your_username   # 替换为你的 MySQL 用户名（通常是 root）
    password: your_password   # 替换为你的 MySQL 密码
```

### 3. 启动后端服务

```bash
cd elm_SpringBoot

# 使用 Maven 运行
mvn spring-boot:run

# 或打包后运行
mvn clean package
java -jar target/elm_SpringBoot-1.0-SNAPSHOT.jar
```

后端服务启动后访问地址：`http://localhost:8080`

### 4. 启动前端服务

```bash
cd elem_frontend

# 安装依赖
pnpm install

# 启动开发服务器
pnpm run dev
```

前端服务启动后访问地址：`http://localhost:5173`

## 项目结构

```
软件中级实训大作业/
├── elm_SpringBoot/              # 后端项目
│   ├── src/main/java/com/elm/
│   │   ├── controller/          # REST API 控制层
│   │   ├── service/             # 业务逻辑层
│   │   ├── mapper/              # 数据访问层
│   │   ├── entity/              # 实体类
│   │   ├── config/              # 配置类
│   │   └── ElmApplication.java  # 启动类
│   ├── src/main/resources/
│   │   ├── mapper/              # MyBatis XML 映射文件
│   │   ├── application.yml      # 应用配置
│   │   └── elm.sql              # 数据库初始化脚本
│   └── pom.xml                  # Maven 依赖配置
│
└── elem_frontend/               # 前端项目
    ├── src/
    │   ├── api/                 # API 请求封装
    │   ├── view/                # 页面组件
    │   ├── router/              # 路由配置
    │   ├── stores/              # 状态管理
    │   └── utils/               # 工具函数
    ├── package.json             # 前端依赖配置
    └── vite.config.js           # Vite 配置
```

## API 接口

| 模块 | 接口 | 方法 | 描述 |
|------|------|------|------|
| 用户 | `/api/user/login` | POST | 用户登录 |
| 用户 | `/api/user/register` | POST | 用户注册 |
| 商家 | `/api/business/list` | GET | 获取商家列表 |
| 商家 | `/api/business/{id}` | GET | 获取商家详情 |
| 食品 | `/api/food/list/{businessId}` | GET | 获取商家食品列表 |
| 订单 | `/api/order/create` | POST | 创建订单 |
| 订单 | `/api/order/list/{userId}` | GET | 获取用户订单列表 |

## 测试账户

| 用户名 | 密码 | 类型 |
|--------|------|------|
| 11111111111 | 123 | 用户 |
| 12345671111 | 123 | 用户 |
| 12345672222 | 123 | 用户 |

## 注意事项

1. **端口占用**：确保 8080（后端）和 5173（前端）端口未被占用
2. **数据库连接**：确保 MySQL 服务正常运行，用户名密码配置正确
3. **跨域配置**：后端已配置跨域，开发环境下无需额外配置
4. **图片资源**：商家和食品图片存储在数据库中（Base64 格式）

## 开发说明

### 后端开发

```bash
cd elm_SpringBoot
mvn spring-boot:run  # 启动开发服务器
mvn test             # 运行测试
```

### 前端开发

```bash
cd elem_frontend
pnpm run dev         # 启动开发服务器
pnpm run build       # 生产构建
pnpm run preview     # 预览构建结果
```

## License

MIT License
