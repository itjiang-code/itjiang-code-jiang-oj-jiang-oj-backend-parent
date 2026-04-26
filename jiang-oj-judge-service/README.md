# jiang-oj-judge-service

[![Build Status](https://img.shields.io/github/actions/workflow/status/jiang-oj/jiang-oj-backend-parent/build.yml?branch=main)](https://github.com/jiang-oj/jiang-oj-backend-parent/actions)
[![JDK Version](https://img.shields.io/badge/JDK-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Latest Version](https://img.shields.io/github/v/tag/jiang-oj/jiang-oj-backend-parent?label=version)](https://github.com/jiang-oj/jiang-oj-backend-parent/releases)
[![License](https://img.shields.io/github/license/jiang-oj/jiang-oj-backend-parent)](https://github.com/jiang-oj/jiang-oj-backend-parent/blob/main/LICENSE)
[![Docker Image](https://img.shields.io/docker/v/jiangoj/jiang-oj-judge-service?label=docker)](https://hub.docker.com/r/jiangoj/jiang-oj-judge-service)

## 📖 服务概述

jiang-oj-judge-service 是 jiang-oj 分布式微服务项目中的判题核心服务，负责代码执行、结果评估和判题处理。该服务作为整个在线评测系统的核心组件，承接所有用户提交代码的判题任务，确保代码执行的安全性、准确性和高效性。

在微服务集群中，该服务专注于判题领域的职责，通过消息队列接收判题请求，使用代码沙箱执行用户代码，应用判题策略评估结果，并将结果持久化存储。服务采用松耦合设计，与用户服务和题目服务通过Feign进行通信，实现了判题逻辑的独立部署和水平扩展。

## ✨ 核心特性

- **代码执行与判题**：支持多种编程语言的代码执行和结果评估
- **判题策略管理**：提供可扩展的判题策略框架，支持不同类型题目的判题逻辑
- **消息队列处理**：通过RabbitMQ接收和处理判题请求，实现异步判题
- **代码沙箱集成**：支持远程代码沙箱执行，确保执行环境的安全性
- **判题结果管理**：存储和查询判题结果，提供完整的判题历史记录

## 🏗️ 架构与依赖

### 服务架构分层

```mermaid
flowchart TD
    A[网关服务] -->|HTTP请求| B[判题服务]
    C[题目服务] -->|消息队列| B
    B -->|Feign调用| D[用户服务]
    B -->|执行代码| E[代码沙箱]
    B -->|存储结果| F[MySQL]
    B -->|缓存| G[Redis]
    B -->|注册服务| H[Nacos]
    B -->|消息队列| I[RabbitMQ]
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

### 强依赖组件

- **MySQL 8.0+**：存储判题结果和相关数据
- **Redis 7.0+**：缓存和会话管理
- **RabbitMQ 3.12+**：接收和处理判题请求
- **Nacos 2.1+**：服务注册与发现
- **代码沙箱服务**：执行用户代码（远程或本地）

### 微服务集群上下游依赖

- **上游依赖服务**：
  - 用户服务（jiang-oj-user-service）：获取用户信息
  - 题目服务（jiang-oj-question-service）：获取题目信息和判题用例
  - 网关服务（jiang-oj-gateway）：接收外部请求

- **下游被依赖服务**：
  - 无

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
cd jiang-oj-backend-parent/jiang-oj-judge-service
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
java -jar target/jiang-oj-judge-service-0.0.1-SNAPSHOT.jar
```

### 验证启动成功

- 健康检查地址：`http://localhost:8104/actuator/health`
- Swagger文档地址：`http://localhost:8104/api/judge/doc.html`

## 📦 部署指南

### Docker Compose部署

1. **构建镜像**

```bash
cd jiang-oj-judge-service
mvn clean package -DskipTests
docker build -t jiangoj/jiang-oj-judge-service:latest .
```

2. **编写docker-compose.yml**

```yaml
version: '3'
services:
  jiang-oj-judge-service:
    image: jiangoj/jiang-oj-judge-service:latest
    container_name: jiang-oj-judge-service
    ports:
      - "8104:8104"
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
cp target/jiang-oj-judge-service-0.0.1-SNAPSHOT.jar /opt/jiang-oj/
```

3. **创建启动脚本**

```bash
cat > /opt/jiang-oj/start.sh << 'EOF'
#!/bin/bash
java -jar /opt/jiang-oj/jiang-oj-judge-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
EOF
chmod +x /opt/jiang-oj/start.sh
```

4. **启动服务**

```bash
/opt/jiang-oj/start.sh
```

## 📚 API文档

### 接口文档访问地址

- Knife4j文档：`http://{host}:8104/api/judge/doc.html`
- OpenAPI文档：`http://{host}:8104/api/judge/v3/api-docs`

### 核心接口清单

| 接口路径 | 请求方式 | 功能描述 | 权限要求 |
|---------|---------|---------|---------|
| `/api/judge/inner/execute` | POST | 内部执行判题 | 内部服务 |
| `/api/judge/question_submit/list` | GET | 获取判题记录列表 | 普通用户 |
| `/api/judge/question_submit/detail` | GET | 获取判题详情 | 普通用户 |

### 接口调用示例

**执行判题请求**

```bash
curl -X POST "http://localhost:8104/api/judge/inner/execute" \
  -H "Content-Type: application/json" \
  -d '{
    "questionId": 1,
    "userId": 2,
    "language": "java",
    "code": "class Solution { public int[] twoSum(int[] nums, int target) { return new int[0]; } }"
  }'
```

**响应示例**

```json
{
  "code": 0,
  "data": {
    "id": 1,
    "questionId": 1,
    "userId": 2,
    "language": "java",
    "code": "class Solution { public int[] twoSum(int[] nums, int target) { return new int[0]; } }",
    "status": 0,
    "judgeInfo": null,
    "createTime": "2026-04-26T10:00:00Z",
    "updateTime": "2026-04-26T10:00:00Z"
  },
  "message": "success"
}
```

### 接口调用通用规范

- **统一响应体**：所有接口返回统一格式的响应，包含code、data、message字段
- **鉴权方式**：通过网关服务进行统一鉴权，内部接口使用服务间认证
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
| `spring.cloud.nacos.discovery.service` | String | 否 | 服务名 | 注册到Nacos的服务名 |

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
-  metrics端点：`/actuator/metrics`

### 核心监控指标

- `jvm.memory.used`：JVM内存使用情况
- `jvm.threads.live`：活跃线程数
- `http.server.requests`：HTTP请求统计
- `rabbitmq.listener`：RabbitMQ监听器状态
- `codesandbox.execute.count`：代码执行次数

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

- **代码执行超时**：执行时间超过10秒
- **代码执行失败率**：失败率超过20%
- **消息队列积压**：队列消息数超过1000
- **服务响应时间**：平均响应时间超过500ms

## ❓ 常见问题(FAQ)

### 1. 代码沙箱执行失败

**问题**：代码执行时报错 "Code sandbox execution failed"

**解决方案**：
- 检查代码沙箱服务是否正常运行
- 确认网络连接是否畅通
- 检查代码沙箱配置是否正确

### 2. 判题结果状态一直为"待判题"

**问题**：提交代码后，判题状态一直显示为"待判题"

**解决方案**：
- 检查RabbitMQ服务是否正常
- 确认消息队列是否有积压
- 检查判题服务是否正在运行

### 3. 数据库连接失败

**问题**：启动服务时出现数据库连接失败

**解决方案**：
- 检查MySQL服务是否正常运行
- 确认数据库连接配置是否正确
- 验证数据库用户权限是否足够

### 4. Nacos服务注册失败

**问题**：服务无法注册到Nacos

**解决方案**：
- 检查Nacos服务是否正常运行
- 确认Nacos连接配置是否正确
- 验证网络连接是否畅通

### 5. 代码执行超时

**问题**：代码执行时间过长，超过限制

**解决方案**：
- 优化用户代码，减少时间复杂度
- 检查判题配置中的时间限制是否合理
- 确认代码沙箱的执行环境是否正常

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