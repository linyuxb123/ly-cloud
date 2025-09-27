# ly-cloud 微服务组件平台

## 项目简介

ly-cloud 是一个自定义的微服务组件全家桶平台，支持 RPC 调用、客户端负载均衡、配置中心、注册中心和网关等功能。该项目旨在解决企业级 toB 项目中服务端不方便引入过多第三方微服务组件，但又需要频繁进行服务内部系统间调用的问题。同时，它还解决了服务配置文件与项目隔离，在线配置灰度发布等需求。

项目几乎实现了微服务组件的全部功能，包括服务注册与发现、配置管理、远程过程调用、API网关等核心功能，是一个轻量级、自主可控的微服务解决方案。

## 设计理念

### 1. 自主可控
ly-cloud 项目完全自主实现，不依赖于如 Spring Cloud 等第三方微服务框架，所有核心功能均由项目团队自主研发。这使得项目更加轻量级，避免了第三方框架可能带来的兼容性问题和安全风险。

### 2. 模块化设计
项目采用模块化设计，将不同的微服务功能拆分为独立的模块：
- **配置中心 (ly-cloud-config)**：统一管理所有服务的配置信息
- **注册中心**：管理服务的注册与发现
- **RPC 调用 (ly-cloud-rpc)**：实现服务间的远程调用
- **网关 (ly-cloud-gateway)**：统一入口，路由转发，认证授权
- **管理后台 (ly-cloud-admin)**：提供可视化界面管理整个微服务集群

### 3. 灰度发布支持
项目支持配置的灰度发布功能，可以针对特定 IP 或集群进行配置下发，实现渐进式部署和 A/B 测试。

### 4. 多环境支持
支持多环境配置管理，包括测试环境、预发布环境和生产环境，每个环境可以有独立的配置。

## 核心功能模块

### 1. 配置中心 (ly-cloud-config)
- 分布式配置管理
- 实时配置更新
- 灰度发布支持
- 多环境配置隔离

### 2. 注册中心
- 服务注册与发现
- 服务健康检查
- 服务权重管理
- 服务元数据管理

### 3. RPC 调用 (ly-cloud-rpc)
- 服务接口自动代理
- 客户端负载均衡
- 版本调度支持
- 自定义负载均衡策略

### 4. 网关 (ly-cloud-gateway)
- 动态路由
- 跨域支持
- 认证鉴权
- 链路日志

### 5. 管理后台 (ly-cloud-admin)
- 可视化配置管理
- 服务状态监控
- 用户权限管理
- 配置变更历史

## 项目结构

```
ly-cloud/
├── doc/                     # 文档和数据库脚本
├── ly-cloud-admin/          # 管理后台模块
├── ly-cloud-common/         # 公共依赖模块
├── ly-cloud-config/         # 配置中心模块
│   ├── ly-cloud-config-samples/           # 配置中心示例
│   └── ly-cloud-config-spring-boot-starter/ # 配置中心starter
├── ly-cloud-gateway/        # 网关模块
│   ├── ly-cloud-gateway-samples/          # 网关示例
│   └── ly-cloud-gateway-spring-boot-starter/ # 网关starter
├── ly-cloud-rpc/            # RPC模块
│   ├── ly-cloud-rpc-samples/              # RPC示例
│   └── ly-cloud-rpc-spring-boot-starter/  # RPC starter
└── ly-cloud-samples/        # 综合示例模块
```

## 技术架构

### 核心技术栈
- JDK 17
- Spring Boot 3.2.3
- Maven 3.9.3
- MySQL 8.x
- Lombok
- Apache Commons
- Hutool
- Fastjson2

### 数据库设计
项目使用 MySQL 作为数据存储，主要包含以下表：
- `ly_conf_env`：环境表，管理不同环境配置
- `ly_conf_cluster`：集群表，管理集群信息
- `ly_conf_project`：项目表，管理接入的项目
- `ly_conf_node`：节点配置表，存储具体配置项
- `ly_conf_server`：服务注册表，管理注册的服务实例
- `ly_cloud_user`：用户表，管理系统用户

## 快速开始

### 1. 环境准备
- JDK 17+
- Maven 3.9.3+
- MySQL 8.x

### 2. 数据库初始化
执行 [doc/ly_cloud.sql](doc/ly_cloud.sql) 文件创建数据库和表结构。

### 3. 编译打包
各个模块可以独立打包编译：
```bash
mvn clean install -DskipTests
```

### 4. 启动管理后台
```bash
cd ly-cloud-admin
mvn spring-boot:run
```

## 使用指南

### 1. 配置中心使用

#### 客户端引入依赖
```xml
<dependency>
    <groupId>top.linyuxb.cloud</groupId>
    <artifactId>ly-cloud-config-spring-boot-starter</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

#### 配置文件设置
```yaml
ly-config:
  open: true
  env: test                    # 环境标识
  app: your-app-name          # 应用标识
  url: jdbc:mysql://localhost:3306/ly_cloud?useUnicode=true&characterEncoding=utf8
  username: root              # 数据库用户名
  password: your-password     # 数据库密码
  user: client                # 客户端用户
  user-password: client-pwd   # 客户端密码
```

#### 使用配置值
通过 [@LyConfigurationValue](https://github.com/linyuxb/ly-cloud/blob/main/ly-cloud-config/ly-cloud-config-spring-boot-starter/src/main/java/top/linyuxb/lycloud/config/starter/annotation/LyConfigurationValue.java) 注解使用配置值：

```java
@Component
public class MyService {
    
    @LyConfigurationValue("${user.name:默认用户名}")
    private String userName;
    
    @LyConfigurationValue("${user.age}")
    private Integer userAge;
}
```

### 2. RPC 调用使用

#### 服务端引入依赖
```xml
<dependency>
    <groupId>top.linyuxb.cloud</groupId>
    <artifactId>ly-cloud-rpc-spring-boot-starter</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

#### 定义服务接口
首先定义服务接口（通常放在一个单独的模块中供客户端和服务端共同依赖）：

```java
@LyRpcServer(name = "userService")
public interface UserService {
    
    @LyRpcMethod
    User getUserById(Long id);
    
    @LyRpcMethod
    List<User> getUsersByName(String name);
}
```

#### 服务端实现服务
```java
@LyRpcService
public class UserServiceImpl implements UserService {
    
    @Override
    public User getUserById(Long id) {
        // 实现业务逻辑
        return user;
    }
    
    @Override
    public List<User> getUsersByName(String name) {
        // 实现业务逻辑
        return users;
    }
}
```

在 application.yml 中配置 RPC 服务端：
```yaml
ly-rpc-server:
  open: true
  classes: com.example.service  # 扫描@Service注解的包路径
  user: admin
  password: 123456
```

#### 客户端引用服务
```java
@RestController
public class UserController {
    
    @LyRpcReference(version = "1.0.0")
    private UserService userService;
    
    @GetMapping("/user/{id}")
    @LyRpcRibbon(ribbonType = LyRpcRobinType.ROUND_ROBIN, retry = 3)
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
```

在 application.yml 中配置 RPC 客户端：
```yaml
ly-rpc-client:
  open: true
  type: register  # register 或 simple
  env: test
  app: user-service
  register-type: 1
  user: admin
  password: 123456
```

### 3. 网关使用

#### 引入依赖
```xml
<dependency>
    <groupId>top.linyuxb.cloud</groupId>
    <artifactId>ly-cloud-gateway-spring-boot-starter</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

#### 配置路由规则
```yaml
ly-gateway:
  open: true
  routes:
    - id: user-service
      uri: lb://user-service
      predicates:
        - Path=/user/**
      filters:
        - StripPrefix=1
```

### 4. 管理后台使用

管理后台提供了Web界面来管理整个微服务系统：

1. 启动 ly-cloud-admin 模块
2. 访问 http://localhost:8080
3. 使用默认账号登录：
   - 用户名：admin
   - 密码：123456（默认密码，实际使用中请修改）

通过管理后台可以：
- 管理环境配置
- 管理集群信息
- 管理项目配置
- 管理配置节点
- 查看服务注册信息
- 管理用户权限

## 配置说明

### 配置类型
1. **全量生效**：所有实例都使用该配置
2. **指定IP生效**：仅指定IP的实例使用该配置
3. **指定集群生效**：仅指定集群的实例使用该配置

### 灰度发布流程
1. 在管理后台创建或修改配置项
2. 选择配置类型为"指定IP生效"或"指定集群生效"
3. 输入目标IP或集群信息
4. 保存配置，系统会自动刷新到指定实例

### 负载均衡策略
RPC模块支持多种负载均衡策略：

1. **轮询（ROUND_ROBIN）**：默认策略，按顺序选择服务实例
2. **随机（RANDOM）**：随机选择服务实例
3. **加权随机（WEIGHT_RANDOM）**：根据服务权重随机选择实例
4. **IP哈希（IP_HASH）**：根据客户端IP进行哈希计算，确保相同IP总是访问同一实例

使用方式：
```java
@GetMapping("/user")
@LyRpcRibbon(ribbonType = LyRpcRobinType.RANDOM)
public User getUser() {
    return userService.getUser();
}
```

## 最佳实践

### 1. 环境隔离
建议为不同环境（开发、测试、预发布、生产）创建独立的环境配置，确保配置隔离。

### 2. 配置管理
- 重要配置建议使用"全量生效"类型
- 实验性配置使用"指定IP生效"或"指定集群生效"进行灰度发布
- 定期清理无用配置项

### 3. 服务治理
- 合理设置服务权重，实现负载均衡
- 监控服务健康状态，及时发现异常
- 使用版本调度功能，实现服务的平滑升级

### 4. 安全建议
- 修改默认管理员密码
- 为不同服务设置不同的认证用户和密码
- 在生产环境中关闭不必要的调试日志
- 定期备份数据库

### 5. 性能优化
- 合理设置服务权重，避免某些实例过载
- 使用连接池管理数据库连接
- 合理配置缓存策略
- 监控系统性能指标，及时发现瓶颈

## 贡献指南

1. Fork 本仓库
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 许可证

本项目采用 MIT 许可证，详情请见 [LICENSE](LICENSE) 文件。

## 联系方式

如有任何问题或建议，请通过以下方式联系我们：
- 提交 Issue
- 发送邮件至项目维护者