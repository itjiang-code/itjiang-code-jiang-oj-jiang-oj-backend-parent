# jiang-oj-gateway

[![Build Status](https://img.shields.io/github/actions/workflow/status/jiang-oj/jiang-oj-backend-parent/build.yml?branch=main)](https://github.com/jiang-oj/jiang-oj-backend-parent/actions)
[![JDK Version](https://img.shields.io/badge/JDK-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Latest Version](https://img.shields.io/github/v/tag/jiang-oj/jiang-oj-backend-parent?label=version)](https://github.com/jiang-oj/jiang-oj-backend-parent/releases)
[![License](https://img.shields.io/github/license/jiang-oj/jiang-oj-backend-parent)](https://github.com/jiang-oj/jiang-oj-backend-parent/blob/main/LICENSE)
[![Docker Image](https://img.shields.io/docker/v/jiangoj/jiang-oj-gateway?label=docker)](https://hub.docker.com/r/jiangoj/jiang-oj-gateway)

## 📖 服务概述

jiang-oj-gateway 是 jiang-oj 分布式微服务项目中的网关服务，作为整个系统的统一入口，负责请求路由、负载均衡、权限验证和流量控制。该服务采用 Spring Cloud Gateway 实现，为前端应用提供统一的 API 访问入口，确保微服务集群的安全和稳定。

在微服务架构中，网关服务是系统的门户，所有外部请求都通过网关进入系统内部。它不仅负责请求的路由和转发，还承担着认证授权、限流熔断、日志监控等重要职责，是整个微服务集群的安全屏障和流量管控中心。

## ✨ 核心特性

- **请求路由**：基于路径的请求路由，将请求转发到对应的微服务
- **负载均衡**：集成 Ribbon 实现服务实例的负载均衡
- **权限验证**：统一的认证授权机制，确保 API 访问安全
- **流量控制**：集成 Sentinel 实现限流和熔断，保护后端服务
- **API 文档聚合**：集成 Knife4j 实现所有微服务 API 文档的统一访问

## 🏗️ 架构与依赖

### 服务架构分层

```mermaid
flowchart TD
    A[前端应用] -->|HTTP请求| B[网关服务]
    B -->|路由转发| C[用户服务]
    B -->|路由转发| D[题目服务]
    B -->|路由转发| E[判题服务]
    B -->|服务发现| F[Nacos]
```

### 技术栈明细

| 技术 | 版本 | 用途 |
|------|------|------|
| Java | 17 | 开发语言 |
| Spring Boot | 3.0.5 | 应用框架 |
| Spring Cloud | 2022.0.2 | 微服务框架 |
| Spring Cloud Gateway | 4.0.5 | 网关框架 |
| Nacos | 2.1.1 | 服务注册与发现 |
| Sentinel | 2.2.0 | 流量控制 |
| Knife4j | 4.4.0 | API 文档 |

### 强依赖组件

- **Nacos 2.1+**：服务注册与发现
- **后端微服务**：用户服务、题目服务、判题服务

### 微服务集群上下游依赖

- **上游依赖服务**：
  - 无

- **下游被依赖服务**：
  - 用户服务（jiang-oj-user-service）
  - 题目服务（jiang-oj-question-service）
  - 判题服务（jiang-oj-judge-service）

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- Nacos 2.1+

### 本地开发环境搭建

1. **克隆代码**

```bash
git clone https://github.com/jiang-oj/jiang-oj-backend-parent.git
cd jiang-oj-backend-parent/jiang-oj-gateway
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
    gateway:
      routes:
        - id: jiang-oj-user-service
          uri: lb://jiang-oj-user-service
          predicates:
            - Path=/api/user/**
        - id: jiang-oj-question-service
          uri: lb://jiang-oj-question-service
          predicates:
            - Path=/api/question/**
        - id: jiang-oj-judge-service
          uri: lb://jiang-oj-judge-service
          predicates:
            - Path=/api/judge/**
```

4. **启动服务**

```bash
java -jar target/jiang-oj-gateway-0.0.1-SNAPSHOT.jar
```

### 验证启动成功

- 健康检查地址：`http://localhost:8101/actuator/health`
- API文档地址：`http://localhost:8101/doc.html`

## 📦 部署指南

### Docker Compose部署

1. **构建镜像**

```bash
cd jiang-oj-gateway
mvn clean package -DskipTests
docker build -t jiangoj/jiang-oj-gateway:latest .
```

2. **编写docker-compose.yml**

```yaml
version: '3'
services:
  jiang-oj-gateway:
    image: jiangoj/jiang-oj-gateway:latest
    container_name: jiang-oj-gateway
    ports:
      - "8101:8101"
    networks:
      - mynetwork
    depends_on:
      - nacos
    environment:
      - SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR=nacos:8848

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
cp target/jiang-oj-gateway-0.0.1-SNAPSHOT.jar /opt/jiang-oj/
```

3. **创建启动脚本**

```bash
cat > /opt/jiang-oj/start.sh << 'EOF'
#!/bin/bash
java -jar /opt/jiang-oj/jiang-oj-gateway-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
EOF
chmod +x /opt/jiang-oj/start.sh
```

4. **启动服务**

```bash
/opt/jiang-oj/start.sh
```

## 📚 API文档

### 接口文档访问地址

- Knife4j文档：`http://{host}:8101/doc.html`

### 路由规则

| 路由ID | 路径匹配 | 目标服务 |
|--------|---------|----------|
| jiang-oj-user-service | /api/user/** | 用户服务 |
| jiang-oj-question-service | /api/question/** | 题目服务 |
| jiang-oj-judge-service | /api/judge/** | 判题服务 |

### 接口调用通用规范

- **统一响应体**：所有接口返回统一格式的响应，包含code、data、message字段
- **鉴权方式**：通过请求头中的token进行鉴权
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
| `spring.cloud.gateway.routes` | List | 是 | - | 路由规则配置 |
| `server.port` | Integer | 否 | 8101 | 服务端口 |

### 环境变量配置

| 环境变量 | 对应配置项 | 说明 |
|---------|-----------|------|
| `SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR` | `spring.cloud.nacos.discovery.server-addr` | Nacos服务地址 |
| `SERVER_PORT` | `server.port` | 服务端口 |

## 📊 监控与可观测性

### 健康检查

- 健康检查端点：`/actuator/health`
- 信息端点：`/actuator/info`
- metrics端点：`/actuator/metrics`

### 核心监控指标

- `jvm.memory.used`：JVM内存使用情况
- `jvm.threads.live`：活跃线程数
- `http.server.requests`：HTTP请求统计
- `gateway.requests`：网关请求统计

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

- **请求超时**：请求处理时间超过500ms
- **请求失败率**：失败率超过5%
- **服务不可用**：健康检查失败

## ❓ 常见问题(FAQ)

### 1. 路由转发失败

**问题**：请求通过网关转发到后端服务失败

**解决方案**：
- 检查后端服务是否正常运行
- 确认Nacos服务注册是否成功
- 验证路由配置是否正确

### 2. 权限验证失败

**问题**：请求被网关拒绝，提示无权限

**解决方案**：
- 检查请求头中是否包含有效的token
- 确认用户是否有相应的权限
- 验证权限过滤器配置是否正确

### 3. 服务注册失败

**问题**：网关服务无法注册到Nacos

**解决方案**：
- 检查Nacos服务是否正常运行
- 确认Nacos连接配置是否正确
- 验证网络连接是否畅通

### 4. 限流触发

**问题**：请求被限流，返回429错误

**解决方案**：
- 检查请求频率是否过高
- 调整限流配置参数
- 考虑增加服务实例以提高处理能力

### 5. API文档无法访问

**问题**：无法访问Knife4j文档页面

**解决方案**：
- 检查Knife4j配置是否正确
- 确认后端服务是否已注册到Nacos
- 验证网关路由配置是否包含API文档路径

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