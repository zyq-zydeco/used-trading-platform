# 闲转 - 二手交易平台

基于 Spring Boot 框架开发的轻量化 C2C 二手交易平台，支持商品发布、浏览、交易等核心功能。

## 技术栈

| 分类 | 技术 | 版本 |
| :--- | :--- | :--- |
| 后端框架 | Spring Boot | 2.7.14 |
| 持久层 | MyBatis + Spring Data JPA | 2.3.1 |
| 缓存 | Redis | 7.x |
| 数据库 | MySQL | 8.0+ |
| 前端模板 | Thymeleaf | - |
| 构建工具 | Maven | 3.8+ |
| 语言 | Java | 8 |

## 功能特性

- **用户管理**：注册、登录、信息管理、余额充值
- **商品管理**：发布、浏览、搜索、分类筛选
- **订单交易**：创建订单、在线支付、确认发货、确认收货
- **购物车**：多商品添加、批量结算
- **后台管理**：用户管理、商品管理、数据统计
- **性能优化**：Redis缓存、超时订单自动取消

## 快速开始

### 环境要求

- JDK 8+
- Maven 3.8+
- MySQL 8.0+
- Redis 7.x（可选，用于缓存优化）

### 1. 克隆项目

```bash
git clone https://github.com/zyq-zydeco/used-trading-platform.git
cd used-trading-platform
```

### 2. 配置数据库

创建数据库：

```sql
CREATE DATABASE trading_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 修改配置文件

编辑 `src/main/resources/application.properties`：

```properties
# 数据库配置
spring.datasource.url=jdbc:mysql://localhost:3306/trading_platform?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf-8&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_password

# Redis配置（可选）
spring.redis.host=localhost
spring.redis.port=6379
spring.redis.password=
```

### 4. 启动Redis（可选）

如果需要使用Redis缓存功能：

```powershell
# Windows
cd "C:\Program Files\Redis"
.\redis-server.exe redis.windows.conf

# Linux/Mac
redis-server
```

### 5. 启动项目

```bash
mvn spring-boot:run
```

或打包后运行：

```bash
mvn clean package
java -jar target/used-trading-platform-1.0.0.jar
```

### 6. 访问项目

打开浏览器访问：http://localhost:8080

## 项目结构

```
src/main/java/com/example/usedtradingplatform/
├── TradingApplication.java          # 启动类
├── config/                          # 配置类
│   ├── RedisConfig.java            # Redis配置
│   ├── SecurityConfig.java         # 安全配置
│   ├── WebConfig.java              # Web配置
│   ├── LoginInterceptor.java       # 登录拦截器
│   └── SchedulerConfig.java        # 定时任务配置
├── controller/                      # 控制器
│   ├── ProductController.java      # 商品管理
│   ├── OrderController.java        # 订单管理
│   ├── OrderApiController.java     # 订单API
│   ├── UserController.java         # 用户管理
│   └── AdminController.java        # 后台管理
├── service/                         # 服务层
│   ├── ProductService.java         # 商品服务
│   ├── OrderService.java           # 订单服务
│   ├── UserService.java            # 用户服务
│   └── RedisCacheService.java      # Redis缓存服务
├── mapper/                          # 数据访问层
│   ├── ProductMapper.java          # 商品Mapper
│   ├── OrderMapper.java            # 订单Mapper
│   ├── UserMapper.java             # 用户Mapper
│   └── CategoryMapper.java         # 分类Mapper
├── entity/                          # 实体类
│   ├── Product.java                # 商品实体
│   ├── Order.java                  # 订单实体
│   ├── User.java                   # 用户实体
│   └── Category.java               # 分类实体
├── dto/                             # 数据传输对象
│   ├── LoginDTO.java               # 登录DTO
│   ├── RegisterDTO.java            # 注册DTO
│   └── ProductQueryDTO.java        # 商品查询DTO
└── task/                            # 定时任务
    └── OrderScheduler.java         # 订单调度任务
```

## 核心功能说明

### 1. 用户注册登录

- 用户注册时密码使用 BCrypt 加密存储
- 登录验证基于 Session 实现

### 2. 商品发布

- 支持单图上传
- 商品状态：在售、已下架、已发货、已完成

### 3. 订单交易流程

```
待付款 → 已付款 → 已发货 → 已完成
     ↓
   已取消（超时自动取消）
```

### 4. Redis缓存优化

- 商品详情缓存（1小时）
- 商品列表缓存（1小时）
- 用户信息缓存（30分钟）
- 缓存穿透防护（空值标识）

### 5. 定时任务

- 每分钟检查超时订单（30分钟未付款自动取消）

## API接口

### 订单接口

| 接口 | 方法 | 描述 |
| :--- | :--- | :--- |
| `/api/order/{id}/pay` | POST | 支付订单 |
| `/api/order/{id}/ship` | POST | 确认发货 |
| `/api/order/{id}/confirm` | POST | 确认收货 |
| `/api/order/{id}/cancel` | POST | 取消订单 |

## 数据库表结构

### 核心表

- `user` - 用户表
- `product` - 商品表
- `orders` - 订单表
- `category` - 分类表
- `message` - 消息表

## 配置说明

### Redis配置

```properties
# Redis主机
spring.redis.host=localhost
# Redis端口
spring.redis.port=6379
# 连接池配置
spring.redis.jedis.pool.max-active=20
spring.redis.jedis.pool.max-idle=10
spring.redis.jedis.pool.min-idle=5
# 缓存过期时间
spring.cache.redis.time-to-live=3600000ms
```

## 常见问题

### Q1: 启动失败提示端口被占用

```bash
# 查找占用8080端口的进程
netstat -ano | findstr "8080"
# 杀死进程（替换PID）
taskkill /F /PID <PID>
```

### Q2: Redis连接失败

确保Redis服务已启动：

```powershell
# Windows
cd "C:\Program Files\Redis"
.\redis-server.exe

# 或作为服务启动
redis-server --service-install
redis-server --service-start
```

### Q3: 商品图片无法显示

确保上传目录存在：

```bash
mkdir d:\used-trading-platform\uploads
```

## 开发指南

### 代码规范

- 使用 Lombok 简化实体类（可选）
- 使用 @Transactional 管理事务
- 使用 @Slf4j 进行日志记录

### 缓存策略

- 商品查询优先走缓存
- 商品更新/删除时清除相关缓存
- 使用空值标识防止缓存穿透

## License

MIT License

## 贡献

欢迎提交 Issue 和 Pull Request！
