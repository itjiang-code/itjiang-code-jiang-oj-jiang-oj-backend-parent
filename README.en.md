# Jiang-OJ Online Judge System

An online judge system based on the Spring Cloud microservices architecture, supporting user management, problem management, code submission, and automated evaluation.

## Project Architecture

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
                    │  (Message Queue) │
                    └─────────────────┘
```

## Core Modules

| Module | Port | Description |
|--------|------|-------------|
| `jiang-oj-gateway` | 8101 | API Gateway for unified routing and authentication |
| `jiang-oj-user-service` | 8102 | User service for login and registration |
| `jiang-oj-question-service` | 8103 | Problem service for problem management and submission |
| `jiang-oj-judge-service` | 8104 | Judge service for code execution and evaluation |
| `jiang-oj-common` | - | Common components, utilities, and exception handling |
| `jiang-oj-model` | - | Data models, entities, DTOs, and enums |
| `jiang-oj-service-client` | - | Feign clients for service-to-service communication |

## Technology Stack

- **Framework**: Spring Boot 2.7 / Spring Cloud
- **Service Governance**: OpenFeign, Nacos Discovery
- **Database**: MySQL + MyBatis-Plus
- **Message Queue**: RabbitMQ
- **Containerization**: Docker / Docker Compose

## Quick Start

### Prerequisites

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- RabbitMQ 3.x

### 1. Initialize the Database

```bash
mysql -u root -p
```