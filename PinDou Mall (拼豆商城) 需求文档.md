# PinDou Mall (拼豆商城) 需求文档

## 一、项目概述

### 1.1 项目背景

PinDou Mall（拼豆商城）是一个基于微服务架构的现代化电商平台，致力于为用户提供优质的在线购物体验。平台采用"拼购+积分"的创新模式，让用户在享受优惠的同时，通过豆币积分系统获得更多实惠。

**英文名称**: PinDou Mall / PinMall
 **品牌口号**: 拼出精彩，豆享生活
 **核心理念**: 社交电商 + 会员积分体系

### 1.2 目标用户

- 追求性价比的年轻消费者（18-35岁）
- 喜欢社交分享的购物达人
- 对积分权益敏感的会员用户
- 中小型商家和品牌方

### 1.3 核心功能

- 商品浏览与搜索
- 拼团购物
- 购物车与订单管理
- 豆币积分系统
- 支付与结算
- 用户中心与会员体系
- 商家入驻与管理

------

## 二、技术架构

### 2.1 整体架构

采用 **Spring Cloud 微服务架构**，实现服务的高可用、可扩展和易维护。

```
前端层 → API Gateway → 微服务集群 → 数据层
```

### 2.2 技术栈详情

#### 2.2.1 后端技术栈

```
技术分类技术选型用途说明
核心框架Spring Boot 2.7+微服务基础框架
微服务治理Spring Cloud Alibaba服务注册、配置管理、服务网关
服务注册中心Nacos服务注册与发现、配置中心
API 网关Spring Cloud Gateway统一入口、路由、限流、鉴权
负载均衡Spring Cloud LoadBalancer客户端负载均衡
服务熔断Sentinel流量控制、熔断降级
服务调用OpenFeign声明式 REST 客户端
链路追踪Spring Cloud Sleuth + Zipkin分布式链路追踪
数据库MySQL 8.0主数据存储
缓存Redis 6.0+分布式缓存、会话管理
消息队列Apache Kafka异步消息处理、削峰填谷
搜索引擎Elasticsearch 7.x商品搜索、日志分析
对象存储MinIO / 阿里云 OSS图片、文件存储
认证授权Spring Security + JWT安全认证
API 文档Knife4j (Swagger)接口文档自动生成
分库分表ShardingSphere-JDBC数据水平拆分
分布式事务Seata保证分布式事务一致性
定时任务XXL-Job分布式任务调度
数据库连接池Druid数据库连接池、SQL 监控
ORM 框架MyBatis Plus持久层框架
```

#### 2.2.2 前端技术栈

```
技术版本用途
Vue.js3.x前端框架
Vite最新版构建工具
Element Plus最新版UI 组件库
Pinia最新版状态管理
Vue Router4.x路由管理
Axios最新版HTTP 客户端
ECharts5.x数据可视化（商家后台）
```

#### 2.2.3 移动端技术栈

- **uni-app**: 跨平台开发（微信小程序、H5、App）
- **uView UI**: 移动端 UI 组件库

#### 2.2.4 DevOps 技术栈

```
技术用途
Docker容器化部署
Docker Compose本地开发环境
Kubernetes生产环境容器编排
JenkinsCI/CD 持续集成
GitLab代码版本管理
Prometheus + Grafana系统监控与告警
ELK (Elasticsearch + Logstash + Kibana)日志收集与分析
SkyWalkingAPM 应用性能监控
```

------

## 三、微服务模块设计

### 3.1 服务拆分

| 服务名称 | 服务标识 | 端口 | 职责描述 | 实现状态 |
|---------|---------|------|---------|----------|
| 网关服务 | gateway-service | 8080 | 统一入口、路由转发、鉴权、限流 | ✅ 已完成 |
| 用户服务 | user-service | 8081 | 用户注册、登录、个人信息管理 | ✅ 已完成 |
| 商品服务 | product-service | 8082 | 商品管理、分类、库存管理 | ✅ 已完成 |
| 订单服务 | order-service | 8083 | 订单创建、查询、状态管理 | ✅ 已完成 |
| 支付服务 | payment-service | 8084 | 支付接口对接、支付回调处理 | ✅ 已完成 |
| 营销服务 | promotion-service | 8085 | 拼团、优惠券、秒杀活动 | ✅ 已完成 |
| 积分服务 | points-service | 8086 | 豆币积分、签到、任务系统 | ✅ 已完成 |
| 搜索服务 | search-service | 8087 | 商品搜索、智能推荐 | ✅ 已完成 |
| 购物车服务 | cart-service | 8088 | 购物车增删改查 | ✅ 已完成 |
| 评价服务 | review-service | 8089 | 商品评价、晒单 | ✅ 已完成 |
| 物流服务 | logistics-service | 8090 | 物流跟踪、发货管理 | ✅ 已完成 |
| 消息服务 | message-service | 8091 | 站内信、短信、推送通知 | ✅ 已完成 |
| 商家服务 | merchant-service | 8092 | 商家入驻、店铺管理 | ✅ 已完成 |
| 统计服务 | statistics-service | 8093 | 数据统计、报表分析 | ✅ 已完成 |

### 3.2 数据库设计

#### 3.2.1 数据库拆分策略

- **user_db**: 用户、会员、地址信息
- **product_db**: 商品、分类、品牌、库存
- **order_db**: 订单、订单明细（分库分表）
- **payment_db**: 支付记录、退款记录
- **promotion_db**: 活动、优惠券、拼团
- **points_db**: 积分账户、积分流水
- **logistics_db**: 物流信息
- **merchant_db**: 商家、店铺信息

#### 3.2.2 核心表设计示例

**用户表 (t_user)**

sql

```sql
CREATE TABLE t_user (
    user_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    mobile VARCHAR(11) UNIQUE,
    email VARCHAR(100),
    nickname VARCHAR(50),
    avatar VARCHAR(255),
    gender TINYINT DEFAULT 0 COMMENT '0-未知 1-男 2-女',
    birthday DATE,
    points INT DEFAULT 0 COMMENT '豆币积分',
    level TINYINT DEFAULT 1 COMMENT '会员等级',
    status TINYINT DEFAULT 1 COMMENT '1-正常 0-禁用',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_mobile (mobile),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

**商品表 (t_product)**

sql

```sql
CREATE TABLE t_product (
    product_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    spu_code VARCHAR(50) UNIQUE NOT NULL,
    product_name VARCHAR(200) NOT NULL,
    category_id BIGINT NOT NULL,
    brand_id BIGINT,
    merchant_id BIGINT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    original_price DECIMAL(10,2),
    stock INT DEFAULT 0,
    sales_count INT DEFAULT 0,
    main_image VARCHAR(255),
    images TEXT COMMENT 'JSON数组',
    description TEXT,
    status TINYINT DEFAULT 1 COMMENT '1-上架 0-下架',
    is_group_buy TINYINT DEFAULT 0 COMMENT '是否支持拼团',
    group_price DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category_id),
    INDEX idx_merchant (merchant_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

**订单表 (t_order)** - 支持分表

sql

```sql
CREATE TABLE t_order (
    order_id BIGINT PRIMARY KEY,
    order_no VARCHAR(32) UNIQUE NOT NULL,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    pay_amount DECIMAL(10,2) NOT NULL,
    discount_amount DECIMAL(10,2) DEFAULT 0,
    points_amount DECIMAL(10,2) DEFAULT 0 COMMENT '豆币抵扣',
    order_status TINYINT NOT NULL COMMENT '10-待支付 20-待发货 30-待收货 40-已完成 50-已取消',
    pay_status TINYINT DEFAULT 0 COMMENT '0-未支付 1-已支付',
    payment_method VARCHAR(20),
    paid_at TIMESTAMP NULL,
    shipped_at TIMESTAMP NULL,
    completed_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user (user_id),
    INDEX idx_status (order_status),
    INDEX idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

**积分流水表 (t_points_record)**

sql

~~~sql
CREATE TABLE t_points_record (
    record_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    points INT NOT NULL COMMENT '正数为增加，负数为扣减',
    balance INT NOT NULL COMMENT '操作后余额',
    type TINYINT NOT NULL COMMENT '1-签到 2-购物 3-评价 4-兑换 5-过期 6-退款',
    relation_id BIGINT COMMENT '关联业务ID',
    description VARCHAR(200),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_user (user_id),
    INDEX idx_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

---

## 四、核心业务功能详细设计

### 4.1 用户系统

#### 4.1.1 注册登录
- **注册方式**: 手机号 + 验证码、邮箱注册、第三方登录（微信、支付宝）
- **登录方式**: 账号密码、手机验证码、扫码登录
- **安全机制**: 
  - JWT Token 认证
  - 验证码防刷（Redis 限流）
  - 密码加密存储（BCrypt）
  - 登录日志记录

#### 4.1.2 会员体系
| 等级 | 名称 | 升级条件 | 权益 |
|------|------|---------|------|
| LV1 | 新手会员 | 注册即得 | 基础购物权限 |
| LV2 | 银牌会员 | 累计消费 1000 元 | 9.5 折优惠、生日礼包 |
| LV3 | 金牌会员 | 累计消费 5000 元 | 9 折优惠、专属客服 |
| LV4 | 钻石会员 | 累计消费 20000 元 | 8.5 折优惠、免运费 |
| LV5 | 至尊会员 | 累计消费 50000 元 | 8 折优惠、全部特权 |

#### 4.1.3 个人中心
- 个人资料管理
- 收货地址管理
- 订单中心
- 豆币积分账户
- 优惠券中心
- 我的收藏
- 浏览历史
- 账户安全设置

### 4.2 商品系统

#### 4.2.1 商品分类
- **三级分类结构**: 一级分类 → 二级分类 → 三级分类
- **热门分类**: 首页展示、定期更新
- **品牌管理**: 品牌入驻、品牌馆

#### 4.2.2 商品搜索
基于 **Elasticsearch** 实现：
- 全文搜索（商品名称、描述）
- 多条件筛选（价格、品牌、分类、销量）
- 智能排序（综合、价格、销量、新品）
- 搜索建议（自动补全）
- 搜索历史记录
- 热搜词统计

#### 4.2.3 库存管理
- **实时库存**: Redis 缓存 + MySQL 持久化
- **库存扣减**: 预扣库存（下单时）+ 定时释放（未支付）
- **库存预警**: 低库存自动通知商家
- **分布式锁**: Redisson 防止超卖

### 4.3 订单系统

#### 4.3.1 订单流程
```
购物车 → 确认订单 → 支付 → 发货 → 收货 → 评价
```

#### 4.3.2 订单状态机
| 状态码 | 状态名称 | 可执行操作 |
|-------|---------|-----------|
| 10 | 待支付 | 取消订单、去支付 |
| 20 | 待发货 | 申请退款 |
| 30 | 待收货 | 查看物流、确认收货 |
| 40 | 已完成 | 评价、申请售后 |
| 50 | 已取消 | 删除订单 |
| 60 | 售后中 | 查看进度 |

#### 4.3.3 分布式事务处理
使用 **Seata** 确保以下场景的事务一致性：
- 创建订单 + 扣减库存 + 扣减积分
- 取消订单 + 恢复库存 + 退还积分
- 支付成功 + 更新订单状态 + 增加销量

### 4.4 支付系统

#### 4.4.1 支付方式
- 微信支付（扫码、H5、小程序、APP）
- 支付宝支付（扫码、网页、APP）
- 豆币积分抵扣（最高可抵扣 30%）

#### 4.4.2 支付流程
```
创建支付单 → 调用支付平台 → 用户支付 → 支付回调 → 
更新订单状态 → Kafka 异步通知 → 发货
~~~

#### 4.4.3 支付安全

- 接口签名验证
- 回调幂等性处理（Redis 去重）
- 支付金额校验
- 异常订单监控

### 4.5 营销系统

#### 4.5.1 拼团功能

- **发起拼团**: 团长下单，生成拼团链接

- **参与拼团**: 通过分享链接参团

- 成团规则

  :

  - 2-5 人成团（可配置）
  - 24 小时内成团
  - 成团后统一发货
  - 拼团失败自动退款

- **价格优惠**: 拼团价格比单买优惠 10-30%

#### 4.5.2 优惠券系统

```
券类型使用规则发放方式
满减券满 100 减 10注册赠送、活动领取
折扣券全场 9 折会员专属
品类券指定品类可用定向发放
新人券新用户专享自动发放
```

#### 4.5.3 秒杀活动

- 技术方案

  :

  - Redis 缓存秒杀商品库存
  - Kafka 异步处理订单
  - Sentinel 限流防止系统崩溃
  - Redisson 分布式锁防止超卖

- **活动配置**: 时间段、商品、库存、限购数量

### 4.6 豆币积分系统

#### 4.6.1 积分获取

```
获取方式积分数量说明
每日签到5-20 豆币连续签到奖励递增
完成订单消费金额的 1%确认收货后发放
评价晒单10-50 豆币文字 10，图片 50
邀请好友50 豆币好友首单后发放
参与活动不定运营活动奖励
```

#### 4.6.2 积分使用

- **抵扣购物**: 100 豆币 = 1 元（最高抵扣 30%）
- **积分兑换**: 兑换优惠券、实物礼品
- **积分有效期**: 1 年（年底清零或延期）

#### 4.6.3 积分流水

- 实时记录每笔积分变动
- 支持积分流水查询
- 异常积分回滚机制

### 4.7 物流系统

#### 4.7.1 物流对接

- 对接主流快递公司（顺丰、圆通、中通、韵达等）
- 统一物流查询接口
- 电子面单自动生成

#### 4.7.2 物流跟踪

- 物流状态实时更新
- 用户端物流可视化
- 物流异常预警

### 4.8 评价系统

#### 4.8.1 评价功能

- 文字评价（必填）
- 图片晒单（最多 9 张）
- 评分系统（商品质量、物流速度、服务态度）
- 匿名评价选项
- 追加评价（15 天内）

#### 4.8.2 评价展示

- 好评率统计
- 评价标签自动提取（AI 分析）
- 评价排序（默认、最新、好评、差评）
- 商家回复功能

------

## 五、非功能性需求

### 5.1 性能要求

```
指标目标值
系统并发量支持 10000+ QPS
接口响应时间95% 请求 < 200ms
数据库查询单表查询 < 50ms
页面加载时间首屏 < 1s
秒杀活动支持 50000+ 并发
```

### 5.2 可用性要求

- **系统可用性**: 99.9%
- **服务降级**: 核心服务优先保障
- **故障恢复**: RTO < 5 分钟
- **数据备份**: 每日全量备份 + 实时增量备份

### 5.3 安全要求

- **接口安全**: HTTPS + 签名验证
- **数据加密**: 敏感信息加密存储
- **SQL 注入防护**: MyBatis 预编译
- **XSS 防护**: 前端输入过滤
- **CSRF 防护**: Token 验证
- **限流防刷**: Sentinel 流量控制
- **数据脱敏**: 日志中隐藏敏感信息

### 5.4 扩展性要求

- **水平扩展**: 支持服务实例动态增减
- **数据库扩展**: 支持分库分表
- **缓存扩展**: Redis 集群模式
- **消息队列**: Kafka 分区扩展

------

## 六、系统集成与中间件

### 6.1 缓存策略

#### 6.1.1 Redis 使用场景

```
场景数据类型过期时间
用户 SessionString7 天
验证码String5 分钟
商品详情缓存Hash1 小时
商品库存String永久（同步更新）
购物车Hash30 天
热门搜索词ZSet1 天
限流计数器String按需设置
分布式锁String30 秒
```

#### 6.1.2 缓存更新策略

- **Cache Aside**: 查询先读缓存，未命中读 DB 并写入缓存
- **缓存预热**: 系统启动时加载热点数据
- **缓存穿透**: 布隆过滤器 + 空值缓存
- **缓存击穿**: 互斥锁 + 热点数据永不过期
- **缓存雪崩**: 过期时间加随机值

### 6.2 消息队列使用

#### 6.2.1 Kafka Topic 设计

```
Topic 名称用途消费者
order-created订单创建事件库存服务、积分服务
payment-success支付成功事件订单服务、消息服务
order-shipped订单发货事件消息服务
points-change积分变动事件统计服务
user-action用户行为埋点推荐服务、统计服务
```

#### 6.2.2 消息处理保障

- **幂等性**: 消息 ID + Redis 去重
- **可靠性**: 消息持久化 + ACK 机制
- **顺序性**: 同一 Key 路由到同一分区
- **重试机制**: 失败消息进入死信队列

### 6.3 分布式事务方案

使用 **Seata AT 模式**:

java

~~~java
@GlobalTransactional
public void createOrder(OrderDTO orderDTO) {
    // 1. 创建订单
    orderService.create(orderDTO);
    
    // 2. 扣减库存（远程调用）
    productService.reduceStock(orderDTO.getItems());
    
    // 3. 扣减积分（远程调用）
    pointsService.deduct(orderDTO.getUserId(), orderDTO.getPointsAmount());
}
```

---

## 七、部署架构

### 7.1 开发环境
- Docker Compose 一键启动所有服务
- 本地 MySQL、Redis、Kafka、Nacos

### 7.2 测试环境
- 单节点部署
- 使用测试数据库

### 7.3 生产环境
```
用户 → CDN → Nginx (负载均衡) → API Gateway → 
微服务集群 (Kubernetes) → 数据库主从 + Redis 集群 + Kafka 集群
~~~

#### 7.3.1 服务器配置建议

```
服务类型配置数量
API Gateway4C8G2 台
业务服务4C8G每个服务 2-3 个实例
MySQL 主库8C16G + SSD1 台
MySQL 从库8C16G + SSD2 台
Redis 集群4C8G6 节点（3 主 3 从）
Kafka 集群4C16G3 节点
Elasticsearch8C16G3 节点
Nacos4C8G3 节点
```

------

## 八、监控与运维

### 8.1 监控体系

- **系统监控**: Prometheus + Grafana（CPU、内存、磁盘、网络）
- **应用监控**: SkyWalking（服务调用链、接口性能）
- **业务监控**: 自定义大盘（订单量、支付成功率、GMV）
- **日志监控**: ELK（错误日志、慢查询）
- **告警**: 钉钉/企业微信机器人

### 8.2 日志规范

java

```java
// 统一日志格式
log.info("订单创建成功, orderNo: {}, userId: {}, amount: {}", 
    orderNo, userId, amount);
```

- **日志级别**: ERROR、WARN、INFO、DEBUG
- **日志收集**: Filebeat → Logstash → Elasticsearch
- **日志保留**: 30 天

------

## 九、项目里程碑

### 阶段一：基础功能（1-2 个月）

- [x] 技术架构搭建
- [x] 用户注册登录
- [x] 商品浏览与搜索
- [x] 购物车功能
- [x] 订单基础流程

### 阶段二：支付与营销（2-3 个月）

- [x] 支付系统对接
- [x] 拼团功能
- [x] 优惠券系统
- [x] 豆币积分系统

### 阶段三：商家与运营（3-4 个月）

- [x] 商家入驻系统
- [x] 商家后台
- [ ] 运营管理后台
- [x] 数据统计报表

### 阶段四：优化与上线（4-5 个月）

- [ ] 性能优化
- [ ] 安全加固
- [ ] 压力测试
- [ ] 灰度发布
- [ ] 正式上线

------

## 十、风险评估与应对

### 10.1 技术风险

```
风险影响应对措施
分布式事务复杂高引入 Seata，充分测试
高并发性能瓶颈高多级缓存、限流降级
数据一致性问题高最终一致性方案 + 补偿机制
微服务调用链长中链路追踪 + 超时控制
```

### 10.2 业务风险

```
风险影响应对措施
用户数据泄露高数据加密 + 权限控制
恶意刷单中风控系统 + 人工审核
库存超卖高分布式锁 + 库存预警
支付异常高异常订单监控 + 自动补偿
```

## 十一、附录

### 11.1 开发规范

- **代码规范**: 阿里

- 巴巴 Java 开发手册

  - **Git 提交规范**: Conventional Commits
  - **接口文档**: Knife4j 自动生成
  - **数据库规范**: 表名小写下划线、必须有主键和索引

  ### 11.2 联系方式

  - **项目经理**: xiaoins
  - **技术负责人**: xiaoins
  - **产品经理**: xiaoins

  ------

  **文档版本**: v1.1
   **最后更新**: 2024-12-15
   **文档状态**: 开发中
  
  ### 更新日志
  
  | 版本 | 日期 | 更新内容 |
  |------|------|----------|
  | v1.0 | 2024-12-02 | 初始版本 |
  | v1.1 | 2024-12-15 | 完善全部微服务模块实现（物流、商家、消息、积分、评论、搜索、统计、购物车、订单） |