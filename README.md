# 校园消费画像系统 - 服务端 (Server)

基于 Spring Boot 构建的后端服务，为校园消费画像系统提供 API 支持。

## 项目结构

本项目采用标准的分层架构：

```
com.campus.server
├── common          # 通用工具和共享组件
│   ├── result      # 统一 API 响应封装 (Result<T>)
│   └── util        # 工具类 (例如 DateUtils)
├── config          # 配置类 (例如用于 CORS 的 WebConfig)
├── controller      # REST API 控制器 (处理 HTTP 请求)
├── dto             # 数据传输对象 (客户端输入的数据)
├── entity          # 实体类 (映射数据库表)
├── exception       # 全局异常处理 (BizException, GlobalExceptionHandler)
├── mapper          # 数据访问层 (MyBatis Mapper 接口)
├── service         # 业务逻辑层 (接口及其实现)
└── vo              # 视图对象 (输出给客户端的数据)
```

## 环境要求

- **Java**: JDK 17 或更高版本
- **Maven**: 3.6+ (项目中已包含 Maven Wrapper `mvnw`)
- **Database**: MySQL 8.0+

## 配置说明

应用使用 `application.yml` 进行配置管理，并支持多环境配置：

- **application.yml**: 主配置文件，设置激活的环境 (active profile)。
- **application-dev.yml**: 开发环境配置 (默认)。
  - 端口: `8080`
  - 数据库: `localhost:3306/campus_db`
  - MyBatis 配置: Mapper XML 路径及别名包
- **application-prod.yml**: 生产环境配置。

### 数据库设置

1. 创建一个名为 `campus_db` 的 MySQL 数据库。
2. 运行 `doc/sql/schema.sql` (需自行创建或根据 Entity 生成) 初始化表结构。
3. 如果您的数据库用户名或密码不是默认的 (`root`/`123456`)，请修改 `src/main/resources/application-dev.yml`。

## 启动指南


### 1. 运行应用

您可以直接使用 Maven wrapper 运行应用：

```bash
# Windows
cd Server
.\mvnw spring-boot:run

服务器将在 `http://localhost:8080` 启动。
API 基础路径: `http://localhost:8080/api`

## 主要特性

- **用户管理**: 基础的用户 CRUD 操作。
- **MyBatis ORM**: 使用 MyBatis 进行灵活的数据库操作。
- **统一响应**: 所有 API 均以标准的 `Result` 格式返回数据。
- **全局异常处理**: 集中式错误处理，确保 API 错误响应格式一致。
- **CORS 支持**: 已配置允许前端跨域请求。
