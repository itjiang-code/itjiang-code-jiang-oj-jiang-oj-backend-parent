# jiang-oj-question-service

[![Build Status](https://img.shields.io/github/actions/workflow/status/jiang-oj/jiang-oj-backend-parent/build.yml?branch=main)](https://github.com/jiang-oj/jiang-oj-backend-parent/actions)
[![JDK Version](https://img.shields.io/badge/JDK-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Latest Version](https://img.shields.io/github/v/tag/jiang-oj/jiang-oj-backend-parent?label=version)](https://github.com/jiang-oj/jiang-oj-backend-parent/releases)
[![License](https://img.shields.io/github/license/jiang-oj/jiang-oj-backend-parent)](https://github.com/jiang-oj/jiang-oj-backend-parent/blob/main/LICENSE)
[![Docker Image](https://img.shields.io/docker/v/jiangoj/jiang-oj-question-service?label=docker)](https://hub.docker.com/r/jiangoj/jiang-oj-question-service)

## 📖 服务概述

jiang-oj-question-service 是 jiang-oj 分布式微服务项目中的题目管理服务，负责题目的创建、编辑、查询和管理。该服务作为在线评测系统的核心组成部分，提供了完整的题目生命周期管理功能，支持题目内容、标签、判题用例和判题配置的管理。

在微服务架构中，题目服务是连接用户和判题服务的桥梁，它不仅管理题目的基本信息，还负责将用户的代码提交发送到判题服务进行评测。通过独立的题目服务，实现了题目管理逻辑的集中化和标准化，为整个系统提供了高质量的题目资源。

## ✨ 核心特性

- **题目管理**：支持题目的创建、编辑、删除和查询
- **题目详情**：提供题目的详细信息，包括标题、内容、标签、难度等
- **判题用例管理**：支持判题用例的配置和管理
- **判题配置管理**：支持判题配置的设置，如时间限制、内存限制等
- **题目提交**：接收用户的代码提交，并发送到判题服务进行评测
- **题目统计**：提供题目的提交数、通过数等统计信息

## 🏗️ 架构与依赖

### 服务架构分层

```mermaid
flowchart TD
    A[网关服务] -->|HTTP请求| B[题目服务]
    B -->|存储数据| C[MySQL]
    B -->|缓存| D[Redis]
    B -->|发送消息| E[RabbitMQ]
    B -->|注册服务| F[Nacos]
    B -->|Feign调用| G[用户服务]
    H[判题服务] -->|Feign调用| B
```

### 技术栈明细

| 技术 | 版本 | 用途 |
|------|------|------|
| Java | 17 | 开发语言 |
| Spring Boot | 3.0.5 | 应用框架 |
| Spring Cloud | 2022.0.2 | 微服务框架 |
| MyBatis-Plus | 3.5.3.1 | ORM框架 |
| MySQL | 8.0 | 数据存储 |
| Redis | 7.0.10 | 缓存 |
| RabbitMQ | 3.12.0 | 消息队列 |
| Nacos | 2.1.1 | 服务注册与发现 |
| Knife4j | 4.4.0 | API 文档 |

### 强依赖组件

- **MySQL 8.0+**：存储题目数据和提交记录
- **Redis 7.0+**：缓存和会话管理
- **RabbitMQ 3.12+**：发送判题请求
- **Nacos 2.1+**：服务注册与发现

### 微服务集群上下游依赖

- **上游依赖服务**：
  - 网关服务（jiang-oj-gateway）：接收外部请求
  - 用户服务（jiang-oj-user-service）：获取用户信息

- **下游被依赖服务**：
  - 判题服务（jiang-oj-judge-service）：接收判题请求

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 7.0+
- RabbitMQ 3.12+
- Nacos 2.1+

### 本地开发环境搭建

1. **克隆代码**

```bash
git clone https://github.com/jiang-oj/jiang-oj-backend-parent.git
cd jiang-oj-backend-parent/jiang-oj-question-service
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
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest
```

4. **启动服务**

```bash
java -jar target/jiang-oj-question-service-0.0.1-SNAPSHOT.jar
```

### 验证启动成功

- 健康检查地址：`http://localhost:8103/actuator/health`
- Swagger文档地址：`http://localhost:8103/api/question/doc.html`

## 📦 部署指南

### Docker Compose部署

1. **构建镜像**

```bash
cd jiang-oj-question-service
mvn clean package -DskipTests
docker build -t jiangoj/jiang-oj-question-service:latest .
```

2. **编写docker-compose.yml**

```yaml
version: '3'
services:
  jiang-oj-question-service:
    image: jiangoj/jiang-oj-question-service:latest
    container_name: jiang-oj-question-service
    ports:
      - "8103:8103"
    networks:
      - mynetwork
    depends_on:
      - mysql
      - redis
      - rabbitmq
      - nacos
    environment:
      - SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR=nacos:8848
      - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/jiang_oj?useUnicode=true&characterEncoding=utf-8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=GMT%2b8
      - SPRING_DATASOURCE_USERNAME=root
      - SPRING_DATASOURCE_PASSWORD=root
      - SPRING_REDIS_HOST=redis
      - SPRING_RABBITMQ_HOST=rabbitmq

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
cp target/jiang-oj-question-service-0.0.1-SNAPSHOT.jar /opt/jiang-oj/
```

3. **创建启动脚本**

```bash
cat > /opt/jiang-oj/start.sh << 'EOF'
#!/bin/bash
java -jar /opt/jiang-oj/jiang-oj-question-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
EOF
chmod +x /opt/jiang-oj/start.sh
```

4. **启动服务**

```bash
/opt/jiang-oj/start.sh
```

## 📚 API文档

### 接口文档访问地址

- Knife4j文档：`http://{host}:8103/api/question/doc.html`
- OpenAPI文档：`http://{host}:8103/api/question/v3/api-docs`

### 核心接口清单

| 接口路径 | 请求方式 | 功能描述 | 权限要求 |
|---------|---------|---------|---------|
| `/api/question/add` | POST | 创建题目 | 管理员 |
| `/api/question/edit` | PUT | 编辑题目 | 管理员 |
| `/api/question/delete` | DELETE | 删除题目 | 管理员 |
| `/api/question/list` | GET | 获取题目列表 | 普通用户 |
| `/api/question/detail` | GET | 获取题目详情 | 普通用户 |
| `/api/question/submit/add` | POST | 提交代码 | 普通用户 |
| `/api/question/submit/list` | GET | 获取提交列表 | 普通用户 |
| `/api/question/submit/detail` | GET | 获取提交详情 | 普通用户 |

### 接口调用示例

**创建题目**

```bash
curl -X POST "http://localhost:8103/api/question/add" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "两数之和",
    "content": "给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出和为目标值 target 的那两个整数，并返回它们的数组下标。",
    "tags": "[\"数组\", \"哈希表\"]",
    "answer": "class Solution { public int[] twoSum(int[] nums, int target) { return new int[0]; } }",
    "judgeCase": "[{\"input\": \"[2,7,11,15]\", \"output\": \"[0,1]\"}]",
    "judgeConfig": "{\"timeLimit\": 1000, \"memoryLimit\": 1048576}"
  }'
```

**提交代码**

```bash
curl -X POST "http://localhost:8103/api/question/submit/add" \
  -H "Content-Type: application/json" \
  -d '{
    "questionId": 1,
    "language": "java",
    "code": "class Solution { public int[] twoSum(int[] nums, int target) { return new int[0]; } }"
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
| `spring.rabbitmq.host` | String | 是 | - | RabbitMQ主机地址 |
| `spring.rabbitmq.port` | Integer | 否 | 5672 | RabbitMQ端口 |
| `spring.rabbitmq.username` | String | 是 | - | RabbitMQ用户名 |
| `spring.rabbitmq.password` | String | 是 | - | RabbitMQ密码 |
| `codesandbox.type` | String | 是 | - | 代码沙箱类型（remote/local） |

### 环境变量配置

| 环境变量 | 对应配置项 | 说明 |
|---------|-----------|------|
| `SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR` | `spring.cloud.nacos.discovery.server-addr` | Nacos服务地址 |
| `SPRING_DATASOURCE_URL` | `spring.datasource.url` | 数据库连接地址 |
| `SPRING_DATASOURCE_USERNAME` | `spring.datasource.username` | 数据库用户名 |
| `SPRING_DATASOURCE_PASSWORD` | `spring.datasource.password` | 数据库密码 |
| `SPRING_REDIS_HOST` | `spring.redis.host` | Redis主机地址 |
| `SPRING_RABBITMQ_HOST` | `spring.rabbitmq.host` | RabbitMQ主机地址 |
| `SPRING_RABBITMQ_USERNAME` | `spring.rabbitmq.username` | RabbitMQ用户名 |
| `SPRING_RABBITMQ_PASSWORD` | `spring.rabbitmq.password` | RabbitMQ密码 |
| `CODESANDBOX_TYPE` | `codesandbox.type` | 代码沙箱类型 |

## 📊 监控与可观测性

### 健康检查

- 健康检查端点：`/actuator/health`
- 信息端点：`/actuator/info`
- metrics端点：`/actuator/metrics`

### 核心监控指标

- `jvm.memory.used`：JVM内存使用情况
- `jvm.threads.live`：活跃线程数
- `http.server.requests`：HTTP请求统计
- `rabbitmq.listener`：RabbitMQ监听器状态
- `question.submit.count`：题目提交次数
- `question.accepted.count`：题目通过次数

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

- **题目提交量**：短时间内提交量激增
- **判题失败率**：失败率超过20%
- **消息队列积压**：队列消息数超过1000
- **数据库连接异常**：数据库连接失败

## ❓ 常见问题(FAQ)

### 1. 题目创建失败

**问题**：创建题目时提示失败

**解决方案**：
- 检查题目参数是否符合要求
- 确认数据库连接是否正常
- 验证用户权限是否足够

### 2. 代码提交失败

**问题**：提交代码时提示失败

**解决方案**：
- 检查代码是否符合语法要求
- 确认RabbitMQ服务是否正常
- 验证题目是否存在

### 3. 判题结果查询失败

**问题**：查询判题结果时提示失败

**解决方案**：
- 检查提交ID是否正确
- 确认数据库连接是否正常
- 验证用户是否有权限查看该提交

### 4. 服务注册失败

**问题**：服务无法注册到Nacos

**解决方案**：
- 检查Nacos服务是否正常运行
- 确认Nacos连接配置是否正确
- 验证网络连接是否畅通

### 5. 缓存异常

**问题**：题目信息缓存异常

**解决方案**：
- 检查Redis服务是否正常运行
- 确认Redis连接配置是否正确
- 验证缓存键是否存在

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