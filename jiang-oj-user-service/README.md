# jiang-oj-user-service

[![Build Status](https://img.shields.io/github/actions/workflow/status/jiang-oj/jiang-oj-backend-parent/build.yml?branch=main)](https://github.com/jiang-oj/jiang-oj-backend-parent/actions)
[![JDK Version](https://img.shields.io/badge/JDK-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Latest Version](https://img.shields.io/github/v/tag/jiang-oj/jiang-oj-backend-parent?label=version)](https://github.com/jiang-oj/jiang-oj-backend-parent/releases)
[![License](https://img.shields.io/github/license/jiang-oj/jiang-oj-backend-parent)](https://github.com/jiang-oj/jiang-oj-backend-parent/blob/main/LICENSE)
[![Docker Image](https://img.shields.io/docker/v/jiangoj/jiang-oj-user-service?label=docker)](https://hub.docker.com/r/jiangoj/jiang-oj-user-service)

## 📖 服务概述

jiang-oj-user-service 是 jiang-oj 分布式微服务项目中的用户中心服务，负责用户账户管理、身份认证和权限控制。该服务作为整个系统的基础服务，为其他服务提供用户信息和认证支持，确保系统的安全性和用户数据的一致性。

在微服务架构中，用户服务是核心的基础服务之一，它不仅管理用户的基本信息，还负责用户的注册、登录、权限验证等功能。通过统一的用户服务，实现了用户数据的集中管理和认证授权的标准化，为整个系统提供了安全可靠的用户基础。

## ✨ 核心特性

- **用户账户管理**：支持用户注册、登录、信息修改和账户注销
- **身份认证**：基于Session的认证机制，确保用户身份的真实性
- **权限控制**：基于角色的权限管理，支持不同角色的权限控制
- **用户信息查询**：提供用户信息的查询和管理功能
- **会话管理**：使用Redis存储会话信息，确保会话的可靠性和一致性

## 🏗️ 架构与依赖

### 服务架构分层

```mermaid
flowchart TD
    A[网关服务] -->|HTTP请求| B[用户服务]
    B -->|存储数据| C[MySQL]
    B -->|缓存会话| D[Redis]
    B -->|注册服务| E[Nacos]
    F[其他服务] -->|Feign调用| B
```

### 技术栈明细

| 技术 | 版本 | 用途 |
|------|------|------|
| Java | 17 | 开发语言 |
| Spring Boot | 3.0.5 | 应用框架 |
| Spring Cloud | 2022.0.2 | 微服务框架 |
| MyBatis-Plus | 3.5.3.1 | ORM框架 |
| MySQL | 8.0 | 数据存储 |
| Redis | 7.0.10 | 缓存和会话管理 |
| Nacos | 2.1.1 | 服务注册与发现 |
| Knife4j | 4.4.0 | API 文档 |

### 强依赖组件

- **MySQL 8.0+**：存储用户数据
- **Redis 7.0+**：缓存和会话管理
- **Nacos 2.1+**：服务注册与发现

### 微服务集群上下游依赖

- **上游依赖服务**：
  - 网关服务（jiang-oj-gateway）：接收外部请求

- **下游被依赖服务**：
  - 题目服务（jiang-oj-question-service）：获取用户信息
  - 判题服务（jiang-oj-judge-service）：获取用户信息

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 7.0+
- Nacos 2.1+

### 本地开发环境搭建

1. **克隆代码**

```bash
git clone https://github.com/jiang-oj/jiang-oj-backend-parent.git
cd jiang-oj-backend-parent/jiang-oj-user-service
```

2. **编译构建**

```bash
mvn clean package -DskipTests
```

3. **修改配置文件**

编辑 `src/main/resources/application.yml` 文件，修改以下核心配置：

```yaml
spring:
  cloud:
    nacos:
      discovery:
        server-addr: localhost:8848
  datasource:
    url: jdbc:mysql://localhost:3306/jiang_oj?useUnicode=true&characterEncoding=utf-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=GMT%2b8
    username: root
    password: root
  data:
    redis:
      host: localhost
      port: 6379
```

4. **启动服务**

```bash
java -jar target/jiang-oj-user-service-0.0.1-SNAPSHOT.jar
```

### 验证启动成功

- 健康检查地址：`http://localhost:8102/actuator/health`
- Swagger文档地址：`http://localhost:8102/api/user/doc.html`

## 📦 部署指南

### Docker Compose部署

1. **构建镜像**

```bash
cd jiang-oj-user-service
mvn clean package -DskipTests
docker build -t jiangoj/jiang-oj-user-service:latest .
```

2. **编写docker-compose.yml**

```yaml
version: '3'
services:
  jiang-oj-user-service:
    image: jiangoj/jiang-oj-user-service:latest
    container_name: jiang-oj-user-service
    ports:
      - "8102:8102"
    networks:
      - mynetwork
    depends_on:
      - mysql
      - redis
      - nacos
    environment:
      - SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR=nacos:8848
      - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/jiang_oj?useUnicode=true&characterEncoding=utf-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=GMT%2b8
      - SPRING_DATASOURCE_USERNAME=root
      - SPRING_DATASOURCE_PASSWORD=root
      - SPRING_REDIS_HOST=redis

networks:
  mynetwork:
    external: true
```

3. **启动服务**

```bash
docker-compose up -d
```

### Jar包部署

1. **编译构建**

```bash
mvn clean package -DskipTests
```

2. **复制jar包到部署目录**

```bash
cp target/jiang-oj-user-service-0.0.1-SNAPSHOT.jar /opt/jiang-oj/
```

3. **创建启动脚本**

```bash
cat > /opt/jiang-oj/start.sh << 'EOF'
#!/bin/bash
java -jar /opt/jiang-oj/jiang-oj-user-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
EOF
chmod +x /opt/jiang-oj/start.sh
```

4. **启动服务**

```bash
/opt/jiang-oj/start.sh
```

## 📚 API文档

### 接口文档访问地址

- Knife4j文档：`http://{host}:8102/api/user/doc.html`
- OpenAPI文档：`http://{host}:8102/api/user/v3/api-docs`

### 核心接口清单

| 接口路径 | 请求方式 | 功能描述 | 权限要求 |
|---------|---------|---------|---------|
| `/api/user/register` | POST | 用户注册 | 无 |
| `/api/user/login` | POST | 用户登录 | 无 |
| `/api/user/logout` | POST | 用户登出 | 已登录 |
| `/api/user/info` | GET | 获取用户信息 | 已登录 |
| `/api/user/update` | PUT | 更新用户信息 | 已登录 |
| `/api/user/admin/list` | GET | 获取用户列表 | 管理员 |
| `/api/user/admin/delete` | DELETE | 删除用户 | 管理员 |

### 接口调用示例

**用户注册**

```bash
curl -X POST "http://localhost:8102/api/user/register" \
  -H "Content-Type: application/json" \
  -d '{
    "userAccount": "test",
    "userPassword": "123456",
    "userName": "测试用户"
  }'
```

**用户登录**

```bash
curl -X POST "http://localhost:8102/api/user/login" \
  -H "Content-Type: application/json" \
  -d '{
    "userAccount": "test",
    "userPassword": "123456"
  }'
```

### 接口调用通用规范

- **统一响应体**：所有接口返回统一格式的响应，包含code、data、message字段
- **鉴权方式**：通过Cookie中的sessionId进行鉴权
- **错误码规则**：
  - 0：成功
  - 40000：参数错误
  - 40100：未登录
  - 40300：无权限
  - 50000：服务器内部错误

## ⚙️ 核心配置说明

### 配置中心配置

| 配置项 | 类型 | 必填 | 默认值 | 说明 |
|-------|------|------|--------|------|
| `spring.cloud.nacos.discovery.server-addr` | String | 是 | - | Nacos服务地址 |

### 本地配置

| 配置项 | 类型 | 必填 | 默认值 | 说明 |
|-------|------|------|--------|------|
| `spring.datasource.url` | String | 是 | - | 数据库连接地址 |
| `spring.datasource.username` | String | 是 | - | 数据库用户名 |
| `spring.datasource.password` | String | 是 | - | 数据库密码 |
| `spring.redis.host` | String | 是 | - | Redis主机地址 |
| `spring.redis.port` | Integer | 否 | 6379 | Redis端口 |
| `server.servlet.session.cookie.max-age` | Integer | 否 | 2592000 | 会话超时时间（秒） |

### 环境变量配置

| 环境变量 | 对应配置项 | 说明 |
|---------|-----------|------|
| `SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR` | `spring.cloud.nacos.discovery.server-addr` | Nacos服务地址 |
| `SPRING_DATASOURCE_URL` | `spring.datasource.url` | 数据库连接地址 |
| `SPRING_DATASOURCE_USERNAME` | `spring.datasource.username` | 数据库用户名 |
| `SPRING_DATASOURCE_PASSWORD` | `spring.datasource.password` | 数据库密码 |
| `SPRING_REDIS_HOST` | `spring.redis.host` | Redis主机地址 |
| `SERVER_SERVLET_SESSION_COOKIE_MAX-AGE` | `server.servlet.session.cookie.max-age` | 会话超时时间 |

## 📊 监控与可观测性

### 健康检查

- 健康检查端点：`/actuator/health`
- 信息端点：`/actuator/info`
- metrics端点：`/actuator/metrics`

### 核心监控指标

- `jvm.memory.used`：JVM内存使用情况
- `jvm.threads.live`：活跃线程数
- `http.server.requests`：HTTP请求统计
- `redis.commands.processed`：Redis命令处理数
- `user.login.count`：用户登录次数

### 链路追踪

服务支持集成SkyWalking进行分布式链路追踪，配置示例：

```yaml
spring:
  sleuth:
    sampler:
      probability: 1.0
  zipkin:
    base-url: http://localhost:9411
```

### 告警指标建议

- **登录失败率**：失败率超过10%
- **注册请求量**：短时间内注册请求量激增
- **数据库连接异常**：数据库连接失败
- **Redis连接异常**：Redis连接失败

## ❓ 常见问题(FAQ)

### 1. 登录失败

**问题**：用户登录失败，提示用户名或密码错误

**解决方案**：
- 检查用户名和密码是否正确
- 确认用户账号是否已被禁用
- 验证数据库连接是否正常

### 2. 注册失败

**问题**：用户注册失败，提示账号已存在

**解决方案**：
- 检查是否使用了已存在的账号
- 确认数据库连接是否正常
- 验证注册参数是否符合要求

### 3. 会话失效

**问题**：用户登录后不久会话就失效

**解决方案**：
- 检查Redis服务是否正常运行
- 确认会话超时时间配置是否合理
- 验证Cookie设置是否正确

### 4. 权限不足

**问题**：用户操作时提示权限不足

**解决方案**：
- 检查用户角色是否正确
- 确认操作是否需要管理员权限
- 验证权限配置是否正确

### 5. 服务注册失败

**问题**：服务无法注册到Nacos

**解决方案**：
- 检查Nacos服务是否正常运行
- 确认Nacos连接配置是否正确
- 验证网络连接是否畅通

## 🤝 贡献规范

### 分支规范

- `main`：主分支，用于发布稳定版本
- `develop`：开发分支，用于集成新功能
- `feature/xxx`：功能分支，用于开发新功能
- `fix/xxx`：修复分支，用于修复bug

### PR提交规范

- **标题**：简要描述修改内容，使用英文
- **描述**：详细说明修改内容、解决的问题、测试情况
- **关联**：关联相关的issue

### 代码规范

- 遵循Java代码规范（Google Style）
- 使用Lombok简化代码
- 编写单元测试，确保代码质量
- 提交前运行代码格式化工具

## 📄 许可证

本项目采用Apache-2.0开源协议。

[Apache-2.0 License](https://opensource.org/licenses/Apache-2.0)