

# Jiang-OJ 在线判题系统

一套基于 Spring Cloud 微服务架构的在线判题系统，支持用户管理、题目管理、代码提交与自动评测功能。

## 项目架构

```
┌─────────────────────────────────────────────────────────────┐
│                        API Gateway                          │
│                    (jiang-oj-gateway)                       │
└─────────────────────┬───────────────────────────────────────┘
                      │
     ┌────────────────┼────────────────┐
     ▼                ▼                ▼
┌─────────┐    ┌───────────┐    ┌─────────────┐
│  User   │    │ Question  │    │   Judge      │
│ Service │    │  Service  │    │   Service    │
│(8102)   │    │  (8103)   │    │   (8104)     │
└─────────┘    └─────┬─────┘    └──────┬──────┘
                     │                 │
                     └────────┬────────┘
                              ▼
                    ┌─────────────────┐
                    │   RabbitMQ      │
                    │  (消息队列)      │
                    └─────────────────┘
```

## 核心模块

| 模块 | 端口 | 说明 |
|------|------|------|
| `jiang-oj-gateway` | 8101 | API 网关，统一路由与认证 |
| `jiang-oj-user-service` | 8102 | 用户服务，登录注册 |
| `jiang-oj-question-service` | 8103 | 题目服务，题目管理与提交 |
| `jiang-oj-judge-service` | 8104 | 判题服务，代码执行与评测 |
| `jiang-oj-common` | - | 公共组件，工具类/异常处理 |
| `jiang-oj-model` | - | 数据模型，实体/DTO/枚举 |
| `jiang-oj-service-client` | - | Feign 客户端，服务调用 |

## 技术栈

- **框架**: Spring Boot 2.7 / Spring Cloud
- **服务治理**: OpenFeign、Nacos Discovery
- **数据库**: MySQL + MyBatis-Plus
- **消息队列**: RabbitMQ
- **容器化**: Docker / Docker Compose

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- RabbitMQ 3.x

### 1. 初始化数据库

```bash
mysql -u root -p