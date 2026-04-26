# jiang-oj-service-client

[![Build Status](https://img.shields.io/github/actions/workflow/status/jiang-oj/jiang-oj-backend-parent/build.yml?branch=main)](https://github.com/jiang-oj/jiang-oj-backend-parent/actions)
[![JDK Version](https://img.shields.io/badge/JDK-17-blue.svg)](https://openjdk.org/projects/jdk/17/)
[![Latest Version](https://img.shields.io/github/v/tag/jiang-oj/jiang-oj-backend-parent?label=version)](https://github.com/jiang-oj/jiang-oj-backend-parent/releases)
[![License](https://img.shields.io/github/license/jiang-oj/jiang-oj-backend-parent)](https://github.com/jiang-oj/jiang-oj-backend-parent/blob/main/LICENSE)

## 📖 服务概述

jiang-oj-service-client 是 jiang-oj 分布式微服务项目中的服务客户端模块，提供了各微服务之间的远程调用接口。该模块通过 Feign 客户端实现了服务间的通信，为整个微服务集群提供了统一的服务调用方式，简化了服务间的交互逻辑。

在微服务架构中，服务客户端是服务间通信的重要桥梁，它封装了服务调用的细节，提供了类型安全的接口定义，使得服务间的调用更加简洁和可靠。通过集中管理服务客户端接口，实现了服务间依赖的清晰管理和版本控制。

## ✨ 核心特性

- **Feign客户端**：基于Feign实现的服务间调用接口
- **服务发现**：集成Nacos实现服务的自动发现
- **负载均衡**：集成Ribbon实现服务调用的负载均衡
- **统一接口**：为各服务提供统一的调用接口
- **类型安全**：基于Java接口定义，提供类型安全的服务调用

## 🏗️ 架构与依赖

### 服务架构分层

```mermaid
flowchart TD
    A[用户服务] -->|Feign调用| B[服务客户端]
    C[题目服务] -->|Feign调用| B
    D[判题服务] -->|Feign调用| B
    B -->|服务发现| E[Nacos]
    B -->|调用| F[用户服务]
    B -->|调用| G[题目服务]
    B -->|调用| H[判题服务]
```

### 技术栈明细

| 技术 | 版本 | 用途 |
|------|------|------|
| Java | 17 | 开发语言 |
| Spring Boot | 3.0.5 | 应用框架 |
| Spring Cloud | 2022.0.2 | 微服务框架 |
| Spring Cloud OpenFeign | 4.0.5 | 服务调用框架 |
| Nacos | 2.1.1 | 服务注册与发现 |
| Ribbon | 4.0.5 | 负载均衡 |

### 强依赖组件

- **Nacos 2.1+**：服务注册与发现
- **目标服务**：用户服务、题目服务、判题服务

### 微服务集群上下游依赖

- **上游依赖服务**：
  - 无

- **下游被依赖服务**：
  - 用户服务（jiang-oj-user-service）：提供用户相关接口
  - 题目服务（jiang-oj-question-service）：提供题目相关接口
  - 判题服务（jiang-oj-judge-service）：提供判题相关接口

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.8+
- Nacos 2.1+

### 本地开发环境搭建

1. **克隆代码**

```bash
git clone https://github.com/jiang-oj/jiang-oj-backend-parent.git
cd jiang-oj-backend-parent/jiang-oj-service-client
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
```

4. **集成到其他服务**

在需要调用其他服务的项目中添加依赖：

```xml
<dependency>
    <groupId>com.itjiang</groupId>
    <artifactId>jiang-oj-service-client</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

## 📦 部署指南

### 集成到其他服务

1. **添加依赖**

在其他服务的pom.xml文件中添加服务客户端依赖：

```xml
<dependency>
    <groupId>com.itjiang</groupId>
    <artifactId>jiang-oj-service-client</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```

2. **启用Feign客户端**

在服务的启动类上添加 `@EnableFeignClients` 注解：

```java
@SpringBootApplication
@EnableFeignClients(basePackages = "com.itjiang.jiangojserviceclient.service")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

3. **使用Feign客户端**

在需要调用其他服务的地方注入相应的Feign客户端：

```java
@Autowired
private UserFeignClient userFeignClient;

@Autowired
private QuestionFeignClient questionFeignClient;

@Autowired
private JudgeFeignClient judgeFeignClient;
```

## 📚 API文档

### 核心接口清单

#### UserFeignClient

| 接口方法 | 请求方式 | 路径 | 功能描述 |
|---------|---------|------|---------|
| `getUserById` | GET | `/api/user/inner/get/id` | 根据ID获取用户信息 |
| `getUserByAccount` | GET | `/api/user/inner/get/account` | 根据账号获取用户信息 |

#### QuestionFeignClient

| 接口方法 | 请求方式 | 路径 | 功能描述 |
|---------|---------|------|---------|
| `getQuestionById` | GET | `/api/question/inner/get/id` | 根据ID获取题目信息 |
| `updateQuestionSubmitStat` | PUT | `/api/question/inner/update/submit/stat` | 更新题目提交统计 |

#### JudgeFeignClient

| 接口方法 | 请求方式 | 路径 | 功能描述 |
|---------|---------|------|---------|
| `execute` | POST | `/api/judge/inner/execute` | 执行判题 |

### 接口调用示例

**调用用户服务**

```java
User user = userFeignClient.getUserById(1L);
System.out.println("User: " + user.getUserName());
```

**调用题目服务**

```java
Question question = questionFeignClient.getQuestionById(1L);
System.out.println("Question: " + question.getTitle());
```

**调用判题服务**

```java
QuestionSubmitAddRequest request = new QuestionSubmitAddRequest();
request.setQuestionId(1L);
request.setUserId(1L);
request.setLanguage("java");
request.setCode("class Solution { public int[] twoSum(int[] nums, int target) { return new int[0]; } }");
QuestionSubmit questionSubmit = judgeFeignClient.execute(request);
System.out.println("Submit ID: " + questionSubmit.getId());
```

## ⚙️ 核心配置说明

### 配置中心配置

| 配置项 | 类型 | 必填 | 默认值 | 说明 |
|-------|------|------|--------|------|
| `spring.cloud.nacos.discovery.server-addr` | String | 是 | - | Nacos服务地址 |

### 本地配置

| 配置项 | 类型 | 必填 | 默认值 | 说明 |
|-------|------|------|--------|------|
| `spring.cloud.openfeign.client.config.default.connect-timeout` | Integer | 否 | 10000 | 连接超时时间（毫秒） |
| `spring.cloud.openfeign.client.config.default.read-timeout` | Integer | 否 | 60000 | 读取超时时间（毫秒） |

### 环境变量配置

| 环境变量 | 对应配置项 | 说明 |
|---------|-----------|------|
| `SPRING_CLOUD_NACOS_DISCOVERY_SERVER_ADDR` | `spring.cloud.nacos.discovery.server-addr` | Nacos服务地址 |

## 📊 监控与可观测性

### 健康检查

服务客户端作为依赖模块，健康检查由使用它的服务负责。

### 核心监控指标

- `feign.client.requests`：Feign客户端请求统计
- `ribbon.requests`：Ribbon负载均衡请求统计

### 链路追踪

服务客户端支持集成SkyWalking进行分布式链路追踪，配置由使用它的服务负责。

## ❓ 常见问题(FAQ)

### 1. 服务调用失败

**问题**：使用Feign客户端调用服务失败

**解决方案**：
- 检查目标服务是否正常运行
- 确认Nacos服务注册是否成功
- 验证服务客户端配置是否正确

### 2. 服务发现失败

**问题**：Feign客户端无法发现目标服务

**解决方案**：
- 检查Nacos服务是否正常运行
- 确认目标服务是否已注册到Nacos
- 验证服务名称是否正确

### 3. 超时错误

**问题**：服务调用超时

**解决方案**：
- 检查目标服务响应时间是否过长
- 调整Feign客户端的超时配置
- 确认网络连接是否正常

### 4. 依赖冲突

**问题**：集成服务客户端后出现依赖冲突

**解决方案**：
- 检查版本兼容性
- 排除冲突的依赖
- 使用统一的依赖管理

### 5. 序列化错误

**问题**：服务调用时出现序列化/反序列化错误

**解决方案**：
- 检查数据模型是否一致
- 确认序列化配置是否正确
- 验证网络传输是否正常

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