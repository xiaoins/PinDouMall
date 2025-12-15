# 🛒 PinDou Mall (拼豆商城)

<div align="center">

![PinDou Mall Logo](https://via.placeholder.com/200x80/4CAF50/FFFFFF?text=PinDou+Mall)

**拼出精彩，豆享生活**

一个基于 Spring Cloud Alibaba 的现代化微服务电商平台  
创新的"拼购+积分"商业模式

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.18-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2021.0.8-blue.svg)](https://spring.io/projects/spring-cloud)
[![Spring Cloud Alibaba](https://img.shields.io/badge/Spring%20Cloud%20Alibaba-2021.0.5.0-orange.svg)](https://github.com/alibaba/spring-cloud-alibaba)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

</div>

---

## 📖 项目简介

PinDou Mall(拼豆商城)是一个功能完善、架构先进的微服务电商平台,采用主流技术栈构建,具备高并发、高可用、可扩展的特性。

### 核心特色

- 🎯 **拼团购物**: 社交电商模式,邀请好友一起拼团享优惠
- 🪙 **豆币积分**: 完善的积分体系,购物返积分,积分可抵现
- 🏪 **商家入驻**: 支持第三方商家入驻,构建开放平台
- 📱 **多端支持**: Web端、移动端(uni-app)、管理后台全覆盖
- 🚀 **高性能**: 多级缓存、消息队列、分布式锁等技术保障系统性能
- 🔒 **高安全**: JWT认证、限流防刷、数据加密等安全机制

---

## 🏗️ 系统架构

### 技术架构图

```
┌─────────────────────────────────────────────────────────────┐
│                         客户端层                              │
│   Web前端(Vue3)  |  移动端(uni-app)  |  管理后台(Vue3)        │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                      接入层 & 网关                            │
│         Nginx 负载均衡  →  Spring Cloud Gateway               │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                       微服务层 (14个服务)                      │
│  用户 | 商品 | 订单 | 支付 | 营销 | 积分 | 搜索               │
│  购物车 | 评价 | 物流 | 消息 | 商家 | 统计 | ...              │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                    基础设施 & 中间件                          │
│  Nacos | Sentinel | Seata | Redis | Kafka | Elasticsearch   │
└─────────────────────────────────────────────────────────────┘
```

### 技术选型

| 技术分类 | 技术选型 | 版本 |
|---------|---------|------|
| 核心框架 | Spring Boot | 2.7.18 |
| 微服务框架 | Spring Cloud Alibaba | 2021.0.5.0 |
| 服务注册/配置 | Nacos | 2.2.0 |
| 网关 | Spring Cloud Gateway | - |
| 负载均衡 | Spring Cloud LoadBalancer | - |
| 服务调用 | OpenFeign | - |
| 熔断限流 | Sentinel | 1.8.6 |
| 分布式事务 | Seata | 1.6.1 |
| 数据库 | MySQL | 8.0.33 |
| ORM框架 | MyBatis Plus | 3.5.5 |
| 缓存 | Redis | 6.2.13 |
| 分布式锁 | Redisson | 3.25.0 |
| 消息队列 | Apache Kafka | 3.4.0 |
| 搜索引擎 | Elasticsearch | 7.17.15 |
| 对象存储 | MinIO | Latest |
| 分库分表 | ShardingSphere | 5.3.2 |
| 认证授权 | JWT + Spring Security | - |
| API文档 | Springdoc OpenAPI (Swagger) | 1.7.0 |
| 定时任务 | XXL-Job | 2.4.0 |

---

## 📦 微服务模块

| 服务名称 | 端口 | 描述 | 状态 |
|---------|------|------|------|
| pindoumall-gateway | 8080 | API网关服务 | ✅ 已完成 |
| pindoumall-user | 8081 | 用户服务 | ✅ 已完成 |
| pindoumall-product | 8082 | 商品服务 | ✅ 已完成 |
| pindoumall-order | 8083 | 订单服务 | ✅ 已完成 |
| pindoumall-payment | 8084 | 支付服务 | ✅ 已完成 |
| pindoumall-promotion | 8085 | 营销服务 | ✅ 已完成 |
| pindoumall-points | 8086 | 积分服务 | ✅ 已完成 |
| pindoumall-search | 8087 | 搜索服务 | ✅ 已完成 |
| pindoumall-cart | 8088 | 购物车服务 | ✅ 已完成 |
| pindoumall-review | 8089 | 评价服务 | ✅ 已完成 |
| pindoumall-logistics | 8090 | 物流服务 | ✅ 已完成 |
| pindoumall-message | 8091 | 消息服务 | ✅ 已完成 |
| pindoumall-merchant | 8092 | 商家服务 | ✅ 已完成 |
| pindoumall-statistics | 8093 | 统计服务 | ✅ 已完成 |

> 所有微服务已包含完整的 Entity、Mapper、Service、Controller、DTO、VO 代码

---

## 🚀 快速开始

### 环境要求

- **JDK**: 21
- **Maven**: 3.6+
- **Docker**: 20.0+
- **Docker Compose**: 1.29+

### 本地开发环境搭建

#### 1. 克隆项目

```bash
git clone https://github.com/yourusername/PinDouMall.git
cd PinDouMall
```

#### 2. 启动基础设施(Docker Compose)

**方式一：双击脚本（推荐）**
```bash
# 进入 scripts/docker 目录，双击运行
start-dev.bat          # 开发模式：只启动基础设施
# 或
deploy-all.bat         # 生产模式：打包+部署全部微服务
```

**方式二：手动命令**
```bash
cd scripts/docker
docker-compose up -d
```

这将启动以下服务:
- MySQL (3306)
- Redis (6379)
- Nacos (8848)
- Kafka (9092)
- Elasticsearch (9200)
- Kibana (5601)
- MinIO (9000/9001)

#### 3. 等待服务就绪

```bash
# 检查 Nacos 是否启动成功
curl http://localhost:8848/nacos

# 检查 MySQL 是否就绪
docker logs pindoumall-mysql
```

#### 4. 初始化数据库

**方式一：自动初始化（推荐）**

Docker Compose已经配置了SQL脚本自动挂载，MySQL容器启动时会自动执行 `scripts/sql` 目录下的所有SQL文件。

验证数据库是否初始化成功：

```bash
# 进入MySQL容器
docker exec -it pindoumall-mysql mysql -uroot -proot123456

# 查看数据库
SHOW DATABASES;

# 查看用户表
USE pindoumall_user;
SHOW TABLES;
SELECT * FROM t_user;
```

**方式二：手动导入**

如果使用自己的MySQL服务器，可以手动导入SQL脚本（共12个数据库脚本）：

```bash
# 核心服务数据库（必需）
mysql -h localhost -u root -p pindoumall_user < scripts/sql/init-user.sql
mysql -h localhost -u root -p pindoumall_product < scripts/sql/init-product.sql
mysql -h localhost -u root -p pindoumall_cart < scripts/sql/init-cart.sql
mysql -h localhost -u root -p pindoumall_order < scripts/sql/init-order.sql
mysql -h localhost -u root -p pindoumall_payment < scripts/sql/init-payment.sql

# 营销与积分服务
mysql -h localhost -u root -p pindoumall_promotion < scripts/sql/init-promotion.sql
mysql -h localhost -u root -p pindoumall_points < scripts/sql/init-points.sql

# 扩展服务
mysql -h localhost -u root -p pindoumall_search < scripts/sql/init-search.sql
mysql -h localhost -u root -p pindoumall_review < scripts/sql/init-review.sql
mysql -h localhost -u root -p pindoumall_logistics < scripts/sql/init-logistics.sql
mysql -h localhost -u root -p pindoumall_message < scripts/sql/init-message.sql
mysql -h localhost -u root -p pindoumall_merchant < scripts/sql/init-merchant.sql
mysql -h localhost -u root -p pindoumall_statistics < scripts/sql/init-statistics.sql
```

📚 **详细说明请参考**: [docs/数据库快速启动指南.md](docs/数据库快速启动指南.md)

#### 5. 编译项目

```bash
cd ../../
mvn clean install -DskipTests
```

#### 6. 启动微服务(按顺序)

```bash
# 1. 启动网关服务
cd pindoumall-gateway
mvn spring-boot:run

# 2. 启动用户服务
cd ../pindoumall-user
mvn spring-boot:run

# 3. 启动商品服务
cd ../pindoumall-product
mvn spring-boot:run

# 4. 启动购物车服务
cd ../pindoumall-cart
mvn spring-boot:run

# 5. 启动订单服务
cd ../pindoumall-order
mvn spring-boot:run
```

#### 7. 访问服务

- **Nacos控制台**: http://localhost:8848/nacos (nacos/nacos)
- **API网关**: http://localhost:8080
- **Swagger API文档**:
  - 网关服务: http://localhost:8080/swagger-ui.html
  - 用户服务: http://localhost:8081/swagger-ui.html
  - 商品服务: http://localhost:8082/swagger-ui.html
  - 订单服务: http://localhost:8083/swagger-ui.html
  - 支付服务: http://localhost:8084/swagger-ui.html
  - 营销服务: http://localhost:8085/swagger-ui.html
  - 积分服务: http://localhost:8086/swagger-ui.html
  - 搜索服务: http://localhost:8087/swagger-ui.html
  - 购物车服务: http://localhost:8088/swagger-ui.html
  - 评价服务: http://localhost:8089/swagger-ui.html
  - 物流服务: http://localhost:8090/swagger-ui.html
  - 消息服务: http://localhost:8091/swagger-ui.html
  - 商家服务: http://localhost:8092/swagger-ui.html
  - 统计服务: http://localhost:8093/swagger-ui.html
- **Kibana**: http://localhost:5601
- **MinIO控制台**: http://localhost:9001 (admin/admin123456)

---

## 📚 项目文档

### 核心文档
- [需求文档](PinDou%20Mall%20(拼豆商城)%20需求文档.md)
- [设计文档](.qoder/quests/requirement-document-development.md)
- [项目开发完成总结](docs/项目开发完成总结.md) ⭐
- [模块补全说明](docs/模块补全说明.md)
- [后端API接口文档](docs/后端API接口文档.md) 🔥

### API接口文档
- [API接口文档 - 用户端](docs/API接口文档-用户端.md)
- [API接口文档 - 管理端](docs/API接口文档-管理端.md)
- [Swagger使用指南](docs/Swagger使用指南.md)

### 支付相关
- [支付宝支付接入指南](docs/支付宝支付接入指南.md) 🔥
- [支付接口使用说明](docs/支付接口使用说明.md)
- [BCrypt密码哈希值说明](docs/BCrypt密码哈希值说明.md)

### 数据库相关
- [数据库快速启动指南](docs/数据库快速启动指南.md)
- [数据库迁移指南](docs/数据库迁移指南.md)

### 常见问题
- [测试账号说明](docs/测试账号说明.md) 🔥
- [常见问题-密码验证错误](docs/常见问题-密码验证错误.md)

---

## 🔐 默认账号密码

### 测试用户

- **用户名**: `testuser`
- **密码**: `test123456`
- **手机号**: `13800138000`

⚠️ **重要说明**: SQL脚本中使用固定的BCrypt哈希值，确保所有开发者使用相同的测试密码。详见：[测试账号说明](docs/测试账号说明.md)

### 中间件

| 服务 | 账号 | 密码 |
|------|-----|------|
| MySQL | root | root123456 |
| Redis | - | redis123456 |
| Nacos | nacos | nacos |
| MinIO | admin | admin123456 |

---

## 📊 核心功能

### 已完成功能

#### 基础架构
- ✅ 项目基础架构搭建（14个微服务模块）
- ✅ 公共模块(统一响应、异常处理、工具类)
- ✅ 数据库表结构设计（12个数据库完整设计）
- ✅ Docker Compose本地开发环境
- ✅ Springdoc OpenAPI (Swagger) 接口文档

#### 核心业务服务（完整实现）
- ✅ 用户服务（注册、登录、JWT认证、BCrypt加密）
- ✅ 商品服务（商品管理、分类管理、库存管理）
- ✅ 购物车服务（购物车CRUD、Redis缓存）
- ✅ 订单服务（订单流程、状态管理）
- ✅ 支付服务（支付宝支付完整框架，预留接口）

#### 营销与积分（数据库设计完成）
- ✅ 营销服务（拼团、优惠券、秒杀数据库设计）
- ✅ 积分服务（积分账户、积分流水、签到规则）

#### 扩展服务（数据库设计完成）
- ✅ 搜索服务（商品搜索、热词管理）
- ✅ 评价服务（商品评价、图片管理）
- ✅ 物流服务（物流跟踪、物流公司管理）
- ✅ 消息服务（站内信、短信、推送）
- ✅ 商家服务（商家入驻、门店管理）
- ✅ 统计服务（销售统计、用户行为分析）

### 待完善功能

- 🚧 营销服务业务逻辑开发（拼团/优惠券/秒杀）
- 🚧 积分服务业务逻辑开发
- 🚧 搜索服务Elasticsearch集成
- 🚧 支付宝支付正式对接（需配置应用密钥）
- 🚧 物流服务第三方API对接
- 🚧 消息服务推送功能集成

---

## 👨‍💻 开发规范

### Git提交规范

遵循 Conventional Commits 规范:

```
<type>(<scope>): <subject>

feat: 新功能
fix: 修复bug
docs: 文档更新
style: 代码格式调整
refactor: 代码重构
test: 测试相关
chore: 构建工具或辅助工具变动
```

### 代码规范

- 遵循阿里巴巴Java开发手册
- 使用Lombok简化代码
- 统一异常处理
- 日志使用SLF4J
- 配置文件使用YAML格式

---

## 🛠️ 常见问题

### Q1: Docker容器启动失败?

**A**: 检查端口是否被占用,确保3306、6379、8848等端口空闲。

### Q2: Nacos连接失败?

**A**: 等待Nacos完全启动(约30-60秒),可通过 `docker logs pindoumall-nacos` 查看日志。

### Q3: MySQL初始化脚本未执行?

**A**: 首次启动会自动执行,如需重新初始化,删除 `docker/mysql-data` 目录后重启容器。

### Q4: 测试账号密码正确但登录失败?

**A**: 请查看：[常见问题-密码验证错误](docs/常见问题-密码验证错误.md)，可能原因：
- BCrypt验证方法错误（使用equals而不是PasswordUtil.matches）
- 数据库中的哈希值被修改
- 字符编码问题

---

## 📝 开发路线图

### 阶段一: 基础框架 (✅ 已完成)
- [x] 项目脚手架搭建
- [x] 公共模块开发
- [x] 数据库设计（12个数据库完整设计）
- [x] Docker环境配置
- [x] 14个微服务模块创建

### 阶段二: 核心功能 (✅ 已完成)
- [x] 用户服务完善
- [x] 商品服务开发
- [x] 购物车服务
- [x] 订单服务
- [x] API网关集成
- [x] 支付服务框架（支付宝预留接口）

### 阶段三: 高级功能 (🚧 进行中)
- [x] 支付系统框架搭建
- [x] 拼团营销功能（数据库设计完成）
- [x] 积分系统（数据库设计完成）
- [x] 搜索服务（数据库设计完成）
- [ ] 营销服务业务逻辑开发
- [ ] 积分服务业务逻辑开发
- [ ] Elasticsearch搜索集成
- [ ] 支付宝正式对接

### 阶段四: 优化上线 (⏳ 计划中)
- [ ] 性能优化（缓存优化、SQL优化）
- [ ] 压力测试（JMeter测试）
- [ ] 监控告警（Prometheus + Grafana）
- [ ] CI/CD流程（Jenkins/GitHub Actions）
- [ ] 前端开发（Vue3 + uni-app）

---

## 🤝 贡献指南

欢迎贡献代码、提出建议和问题!

1. Fork 本项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'feat: Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 提交 Pull Request

---

## 📄 开源协议

本项目采用 [Apache 2.0](LICENSE) 协议开源。

---

## 📧 联系方式

- **项目负责人**: xiaoins
- **邮箱**: sulei1124@qq.com.com
- **官网**: https://www.pindoumall.com (待上线)

---

<div align="center">

**⭐ 如果这个项目对您有帮助,请给我们一个Star! ⭐**

Made with ❤️ by PinDou Mall Team

</div>

---

## 🐳 Docker 部署

### 快速部署脚本

```bash
cd scripts/docker

# 开发模式：只启动基础设施，在 IDEA 中运行微服务
start-dev.bat

# 生产模式：一键打包 + 构建镜像 + 启动全部
deploy-all.bat

# 停止所有服务
stop-all.bat
```

### Docker 文件结构

```
scripts/docker/
├── docker-compose.yml      # 完整配置（基础设施 + 14个微服务）
├── start-dev.bat           # 开发模式启动脚本
├── deploy-all.bat          # 生产模式部署脚本
└── stop-all.bat            # 停止所有服务

各微服务模块/
├── Dockerfile              # Docker 镜像构建文件
└── src/main/resources/
    └── application-docker.yml  # Docker 环境配置
```

### 服务端口一览

| 服务类型 | 端口 | 说明 |
|---------|------|------|
| API 网关 | 8080 | 统一入口 |
| 用户服务 | 8081 | 认证登录 |
| 商品服务 | 8082 | 商品管理 |
| 订单服务 | 8083 | 订单流程 |
| 支付服务 | 8084 | 支付对接 |
| 营销服务 | 8085 | 拼团/优惠券 |
| 积分服务 | 8086 | 豆币系统 |
| 搜索服务 | 8087 | ES搜索 |
| 购物车 | 8088 | 购物车 |
| 评价服务 | 8089 | 商品评价 |
| 物流服务 | 8090 | 物流跟踪 |
| 消息服务 | 8091 | 站内信/推送 |
| 商家服务 | 8092 | 商家入驻 |
| 统计服务 | 8093 | 数据报表 |
