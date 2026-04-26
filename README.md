# jiang-oj-backend-parent

[![Build Status](https://img.shields.io/github/actions/workflow/status/jiang-oj/jiang-oj-backend-parent/build.yml?branch=main)](https://github.com/jiang-oj/jiang-oj-backend-parent/actions)
[![JDK Version](https://img.shields.io/badge/JDK-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Latest Version](https://img.shields.io/github/v/tag/jiang-oj/jiang-oj-backend-parent?label=version)](https://github.com/jiang-oj/jiang-oj-backend-parent/releases)
[![License](https://img.shields.io/github/license/jiang-oj/jiang-oj-backend-parent)](https://github.com/jiang-oj/jiang-oj-backend-parent/blob/main/LICENSE)

## 📖 项目概述

jiang-oj-backend-parent 是一个基于 Spring Cloud 微服务架构的在线评测系统后端项目，提供了完整的代码评测、题目管理和用户管理功能。该项目采用模块化设计，将不同功能拆分为独立的微服务，通过 Nacos 实现服务注册与发现，通过 RabbitMQ 实现异步消息通信，为用户提供高效、可靠的在线评测服务。

## ✨ 核心特性

- **微服务架构**：基于 Spring Cloud 的分布式微服务架构，各服务独立部署和扩展
- **在线评测**：支持多种编程语言的代码执行和结果评估
- **题目管理**：完整的题目生命周期管理，包括创建、编辑、查询和统计
- **用户系统**：用户注册、登录、权限管理和会话管理
- **API 网关**：统一的请求路由、负载均衡和权限验证
- **消息队列**：基于 RabbitMQ 的异步消息处理，提高系统吞吐量
- **服务发现**：基于 Nacos 的服务注册与发现，实现服务的动态管理
- **缓存机制**：集成 Redis 实现缓存，提高系统性能

## 🏗️ 架构设计

### 微服务架构图

```mermaid
flowchart TD
    A[前端应用] -->|HTTP请求| B[网关服务]
    B -->|路由转发| C[用户服务]
    B -->|路由转发| D[题目服务]
    B -->|路由转发| E[判题服务]
    D -->|发送消息| F[RabbitMQ]
    F -->|消费消息| E
    C -->|存储数据| G[MySQL]
    D -->|存储数据| G
    E -->|存储数据| G
    C -->|缓存| H[Redis]
    D -->|缓存| H
    E -->|缓存| H
    C -->|注册服务| I[Nacos]
    D -->|注册服务| I
    E -->|注册服务| I
    B -->|服务发现| I
    E -->|执行代码| J[代码沙箱]
```

### 技术栈总览

| 技术 | 版本 | 用途 |
|------|------|------|
| Java | 17 | 开发语言 |
| Spring Boot | 3.0.5 | 应用框架 |
| Spring Cloud | 2022.0.2 | 微服务框架 |
| Spring Cloud Gateway | 4.0.5 | 网关框架 |
| Spring Cloud OpenFeign | 4.0.5 | 服务调用框架 |
| MyBatis-Plus | 3.5.3.1 | ORM框架 |
| MySQL | 8.0 | 数据存储 |
| Redis | 7.0.10 | 缓存 |
| RabbitMQ | 3.12.0 | 消息队列 |
| Nacos | 2.1.1 | 服务注册与发现 |
| Sentinel | 2.2.0 | 流量控制 |
| Knife4j | 4.4.0 | API 文档 |

## 📁 项目结构

```
jiang-oj-backend-parent/
├── jiang-oj-common/           # 通用模块
│   ├── src/main/java/com/itjiang/common/  # 通用代码
│   └── pom.xml               # 通用模块依赖
├── jiang-oj-model/            # 数据模型模块
│   ├── src/main/java/com/itjiang/model/   # 数据模型
│   └── pom.xml               # 模型模块依赖
├── jiang-oj-gateway/          # 网关服务
│   ├── src/main/             # 源代码
│   ├── Dockerfile            # Docker构建文件
│   └── pom.xml               # 网关服务依赖
├── jiang-oj-user-service/     # 用户服务
│   ├── src/main/             # 源代码
│   ├── Dockerfile            # Docker构建文件
│   └── pom.xml               # 用户服务依赖
├── jiang-oj-question-service/ # 题目服务
│   ├── src/main/             # 源代码
│   ├── Dockerfile            # Docker构建文件
│   └── pom.xml               # 题目服务依赖
├── jiang-oj-judge-service/    # 判题服务
│   ├── src/main/             # 源代码
│   ├── Dockerfile            # Docker构建文件
│   └── pom.xml               # 判题服务依赖
├── jiang-oj-service-client/   # 服务客户端
│   ├── src/main/             # 源代码
│   └── pom.xml               # 服务客户端依赖
├── mysql-init/                # 数据库初始化脚本
│   └── create_table.sql      # 表结构和初始数据
├── docker-compose.env.yml     # 环境服务Docker配置
├── docker-compose.service.yml # 业务服务Docker配置
├── pom.xml                   # 父项目依赖
└── README.md                 # 项目说明文档
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- Docker 20.0+
- Docker Compose 1.29+

### 本地开发环境搭建

1. **克隆代码**

```bash
git clone https://github.com/jiang-oj/jiang-oj-backend-parent.git
cd jiang-oj-backend-parent
```

2. **编译构建**

```bash
mvn clean package -DskipTests
```

3. **启动环境服务**

```bash
docker-compose -f docker-compose.env.yml up -d
```

4. **启动业务服务**

```bash
docker-compose -f docker-compose.service.yml up -d
```

5. **验证服务启动**

- 网关服务：`http://localhost:8101/actuator/health`
- 用户服务：`http://localhost:8102/actuator/health`
- 题目服务：`http://localhost:8103/actuator/health`
- 判题服务：`http://localhost:8104/actuator/health`

6. **访问API文档**

- 网关聚合文档：`http://localhost:8101/doc.html`

## 📦 部署指南

### Docker Compose部署

1. **构建镜像**

```bash
mvn clean package -DskipTests
```

2. **启动所有服务**

```bash
# 先启动环境服务
docker-compose -f docker-compose.env.yml up -d

# 再启动业务服务
docker-compose -f docker-compose.service.yml up -d
```

3. **停止服务**

```bash
# 停止业务服务
docker-compose -f docker-compose.service.yml down

# 停止环境服务
docker-compose -f docker-compose.env.yml down
```

### 生产环境部署

1. **配置环境变量**

根据生产环境的实际情况，修改 `docker-compose.env.yml` 和 `docker-compose.service.yml` 文件中的环境变量配置。

2. **调整资源限制**

根据服务器资源情况，调整容器的资源限制，如内存、CPU等。

3. **配置网络**

确保服务之间的网络通信正常，配置合适的网络策略。

4. **设置监控**

部署监控系统，如 Prometheus 和 Grafana，监控服务运行状态。

## 📚 API文档

### 接口文档访问地址

- **网关聚合文档**：`http://{host}:8101/doc.html`
- **用户服务文档**：`http://{host}:8102/api/user/doc.html`
- **题目服务文档**：`http://{host}:8103/api/question/doc.html`
- **判题服务文档**：`http://{host}:8104/api/judge/doc.html`

### 核心接口说明

#### 网关服务
- **路由规则**：基于路径的请求路由，将请求转发到对应的微服务
- **权限验证**：统一的认证授权机制，确保 API 访问安全

#### 用户服务
- **用户管理**：注册、登录、信息修改、账户注销
- **权限控制**：基于角色的权限管理

#### 题目服务
- **题目管理**：创建、编辑、删除、查询题目
- **代码提交**：接收用户的代码提交，发送到判题服务

#### 判题服务
- **代码执行**：执行用户提交的代码
- **结果评估**：评估代码执行结果，生成判题报告

## ⚙️ 核心配置说明

### 环境服务配置

| 服务 | 配置文件 | 核心配置项 |
|------|---------|------------|
| MySQL | docker-compose.env.yml | MYSQL_ROOT_PASSWORD, MYSQL_DATABASE |
| Redis | docker-compose.env.yml | 端口映射 |
| RabbitMQ | docker-compose.env.yml | RABBITMQ_DEFAULT_USER, RABBITMQ_DEFAULT_PASS |
| Nacos | docker-compose.env.yml | MODE, PREFER_HOST_MODE |

### 业务服务配置

| 服务 | 配置文件 | 核心配置项 |
|------|---------|------------|
| 网关服务 | application.yml | spring.cloud.nacos.discovery.server-addr, spring.cloud.gateway.routes |
| 用户服务 | application.yml | spring.cloud.nacos.discovery.server-addr, spring.datasource.url, spring.redis.host |
| 题目服务 | application.yml | spring.cloud.nacos.discovery.server-addr, spring.datasource.url, spring.redis.host, spring.rabbitmq.host |
| 判题服务 | application.yml | spring.cloud.nacos.discovery.server-addr, spring.datasource.url, spring.redis.host, spring.rabbitmq.host |

## 📊 监控与可观测性

### 健康检查

- **网关服务**：`/actuator/health`
- **用户服务**：`/actuator/health`
- **题目服务**：`/actuator/health`
- **判题服务**：`/actuator/health`

### 核心监控指标

- **JVM指标**：内存使用、线程状态
- **HTTP指标**：请求量、响应时间、错误率
- **数据库指标**：连接池状态、查询性能
- **消息队列指标**：队列长度、消费速率
- **业务指标**：用户注册量、题目提交量、判题成功率

### 链路追踪

服务支持集成 SkyWalking 进行分布式链路追踪，配置示例：

```yaml
spring:
  sleuth:
    sampler:
      probability: 1.0
  zipkin:
    base-url: http://localhost:9411
```

## ❓ 常见问题(FAQ)

### 1. 服务启动失败

**问题**：服务启动时出现错误

**解决方案**：
- 检查环境服务是否正常运行
- 确认配置文件中的连接信息是否正确
- 查看服务日志，定位具体错误原因

### 2. 数据库连接失败

**问题**：服务无法连接到数据库

**解决方案**：
- 检查MySQL服务是否正常运行
- 确认数据库连接配置是否正确
- 验证数据库用户权限是否足够

### 3. 服务注册失败

**问题**：服务无法注册到Nacos

**解决方案**：
- 检查Nacos服务是否正常运行
- 确认Nacos连接配置是否正确
- 验证网络连接是否畅通

### 4. 判题服务执行失败

**问题**：代码执行失败或超时

**解决方案**：
- 检查代码沙箱服务是否正常运行
- 确认代码是否符合语法要求
- 验证判题配置是否合理

### 5. 消息队列积压

**问题**：RabbitMQ队列消息积压

**解决方案**：
- 检查判题服务是否正常运行
- 调整消息消费速率
- 考虑增加判题服务实例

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

## 📞 联系方式

- **项目地址**：https://github.com/jiang-oj/jiang-oj-backend-parent
- **问题反馈**：https://github.com/jiang-oj/jiang-oj-backend-parent/issues

## 🌟 致谢

感谢所有为项目做出贡献的开发者和用户！