# 拼豆商城 - 后端API接口文档

> **文档说明**: 本文档为后端接口静态文档，配合 Swagger 在线文档使用（双保险）
> 
> **Swagger 地址**: `http://localhost:{port}/swagger-ui.html`
> 
> **统一网关**: `http://localhost:8080`

---

## 一、通用说明

### 1.1 接口规范

| 项目 | 说明 |
|------|------|
| 请求方式 | RESTful 风格 (GET/POST/PUT/DELETE) |
| 数据格式 | JSON |
| 字符编码 | UTF-8 |
| 认证方式 | JWT Token (Header: Authorization: Bearer {token}) |

### 1.2 统一响应格式

```json
{
    "code": 200,
    "message": "操作成功",
    "data": { ... },
    "timestamp": 1702656000000
}
```

### 1.3 状态码说明

| 状态码 | 说明 |
|-------|------|
| 200 | 成功 |
| 400 | 请求参数错误 |
| 401 | 未登录/Token过期 |
| 403 | 无权限 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

---

## 二、用户服务 (8081)

### 2.1 用户注册

```
POST /api/user/register
```

**请求参数**:
```json
{
    "username": "testuser",
    "password": "test123456",
    "mobile": "13800138000",
    "verifyCode": "123456"
}
```

**响应**:
```json
{
    "code": 200,
    "message": "注册成功",
    "data": {
        "userId": 1,
        "username": "testuser"
    }
}
```

### 2.2 用户登录

```
POST /api/user/login
```

**请求参数**:
```json
{
    "username": "testuser",
    "password": "test123456"
}
```

**响应**:
```json
{
    "code": 200,
    "message": "登录成功",
    "data": {
        "token": "eyJhbGciOiJIUzI1NiIs...",
        "userId": 1,
        "username": "testuser",
        "nickname": "测试用户",
        "avatar": "https://..."
    }
}
```

### 2.3 获取用户信息

```
GET /api/user/info
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "userId": 1,
        "username": "testuser",
        "nickname": "测试用户",
        "mobile": "138****8000",
        "email": "test@example.com",
        "avatar": "https://...",
        "gender": 1,
        "birthday": "1990-01-01",
        "points": 1000,
        "level": 2
    }
}
```

### 2.4 修改用户信息

```
PUT /api/user/info
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "nickname": "新昵称",
    "avatar": "https://...",
    "gender": 1,
    "birthday": "1990-01-01"
}
```

---

## 三、商品服务 (8082)

### 3.1 商品列表

```
GET /api/product/list?page=1&size=20&categoryId=1&keyword=手机&sort=sales
```

**查询参数**:
| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| page | int | 否 | 页码，默认1 |
| size | int | 否 | 每页数量，默认20 |
| categoryId | long | 否 | 分类ID |
| keyword | string | 否 | 搜索关键词 |
| sort | string | 否 | 排序：sales/price/new |

**响应**:
```json
{
    "code": 200,
    "data": {
        "total": 100,
        "pages": 5,
        "list": [
            {
                "productId": 1,
                "productName": "iPhone 15 Pro",
                "price": 7999.00,
                "originalPrice": 8999.00,
                "mainImage": "https://...",
                "salesCount": 1000,
                "stock": 500,
                "isGroupBuy": 1,
                "groupPrice": 7499.00
            }
        ]
    }
}
```

### 3.2 商品详情

```
GET /api/product/{productId}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "productId": 1,
        "productName": "iPhone 15 Pro",
        "spuCode": "SP202312001",
        "categoryId": 101,
        "categoryName": "手机数码",
        "brandId": 1,
        "brandName": "Apple",
        "price": 7999.00,
        "originalPrice": 8999.00,
        "stock": 500,
        "salesCount": 1000,
        "mainImage": "https://...",
        "images": ["https://...", "https://..."],
        "description": "商品描述...",
        "isGroupBuy": 1,
        "groupPrice": 7499.00,
        "skuList": [
            {
                "skuId": 1,
                "skuName": "256G 黑色",
                "price": 7999.00,
                "stock": 100,
                "attrs": {"颜色": "黑色", "存储": "256G"}
            }
        ]
    }
}
```

### 3.3 商品分类

```
GET /api/product/category/tree
```

**响应**:
```json
{
    "code": 200,
    "data": [
        {
            "categoryId": 1,
            "categoryName": "手机数码",
            "icon": "https://...",
            "children": [
                {
                    "categoryId": 101,
                    "categoryName": "智能手机",
                    "children": []
                }
            ]
        }
    ]
}
```

---

## 四、购物车服务 (8088)

### 4.1 获取购物车

```
GET /api/cart/list
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "totalCount": 3,
        "totalAmount": 15997.00,
        "items": [
            {
                "cartId": 1,
                "productId": 1,
                "skuId": 1,
                "productName": "iPhone 15 Pro",
                "productImage": "https://...",
                "skuAttr": "256G 黑色",
                "price": 7999.00,
                "quantity": 2,
                "selected": true,
                "stock": 100
            }
        ]
    }
}
```

### 4.2 添加购物车

```
POST /api/cart/add
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "productId": 1,
    "skuId": 1,
    "quantity": 1
}
```

### 4.3 更新购物车数量

```
PUT /api/cart/update
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "cartId": 1,
    "quantity": 3
}
```

### 4.4 删除购物车商品

```
DELETE /api/cart/delete?cartIds=1,2,3
Header: Authorization: Bearer {token}
```

### 4.5 更新选中状态

```
PUT /api/cart/select
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "cartId": 1,
    "selected": true
}
```

---

## 五、订单服务 (8083)

### 5.1 创建订单

```
POST /api/order/create
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "addressId": 1,
    "items": [
        {
            "productId": 1,
            "skuId": 1,
            "quantity": 2
        }
    ],
    "couponId": 100,
    "pointsAmount": 50,
    "buyerMessage": "请尽快发货"
}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "orderId": 1734567890123456789,
        "orderNo": "202312150001",
        "totalAmount": 15998.00,
        "payAmount": 15898.00,
        "discountAmount": 100.00
    }
}
```

### 5.2 订单列表

```
GET /api/order/list?page=1&size=10&status=10
Header: Authorization: Bearer {token}
```

**查询参数**:
| 参数 | 说明 |
|------|------|
| status | 10-待支付 20-待发货 30-待收货 40-已完成 50-已取消 |

**响应**:
```json
{
    "code": 200,
    "data": {
        "total": 50,
        "list": [
            {
                "orderId": 1734567890123456789,
                "orderNo": "202312150001",
                "orderStatus": 10,
                "orderStatusText": "待支付",
                "totalAmount": 15998.00,
                "payAmount": 15898.00,
                "itemCount": 2,
                "createdAt": "2023-12-15 10:00:00",
                "items": [
                    {
                        "productName": "iPhone 15 Pro",
                        "productImage": "https://...",
                        "skuAttr": "256G 黑色",
                        "price": 7999.00,
                        "quantity": 2
                    }
                ]
            }
        ]
    }
}
```

### 5.3 订单详情

```
GET /api/order/{orderId}
Header: Authorization: Bearer {token}
```

### 5.4 取消订单

```
POST /api/order/cancel/{orderId}
Header: Authorization: Bearer {token}
```

### 5.5 确认收货

```
POST /api/order/confirm/{orderId}
Header: Authorization: Bearer {token}
```

---

## 六、支付服务 (8084)

### 6.1 创建支付

```
POST /api/payment/create
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "orderId": 1734567890123456789,
    "paymentMethod": "ALIPAY"
}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "paymentId": 1,
        "paymentNo": "PAY202312150001",
        "payAmount": 15898.00,
        "payUrl": "https://openapi.alipay.com/..."
    }
}
```

### 6.2 查询支付状态

```
GET /api/payment/status/{paymentNo}
Header: Authorization: Bearer {token}
```

---

## 七、积分服务 (8086)

### 7.1 获取积分账户

```
GET /api/points/account
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "userId": 1,
        "totalPoints": 5000,
        "availablePoints": 4500,
        "frozenPoints": 500,
        "level": 2
    }
}
```

### 7.2 积分流水

```
GET /api/points/records?page=1&size=20
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "total": 100,
        "list": [
            {
                "recordId": 1,
                "points": 20,
                "balance": 5000,
                "type": 1,
                "typeText": "签到奖励",
                "description": "连续签到第7天",
                "createdAt": "2023-12-15 08:00:00"
            }
        ]
    }
}
```

### 7.3 每日签到

```
POST /api/points/sign-in
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "points": 20,
        "continuousDays": 7,
        "message": "连续签到第7天，获得20豆币"
    }
}
```

---

## 八、物流服务 (8090)

### 8.1 查询物流

```
GET /api/logistics/order/{orderId}
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "orderId": 1734567890123456789,
        "logisticsCompany": "顺丰速运",
        "logisticsNo": "SF1234567890",
        "status": 3,
        "statusText": "派送中",
        "receiverName": "张三",
        "receiverPhone": "138****8000",
        "receiverAddress": "广东省深圳市...",
        "tracks": [
            {
                "time": "2023-12-15 14:00:00",
                "content": "快件正在派送中，派送员：李师傅 电话：139****9999"
            },
            {
                "time": "2023-12-15 08:00:00",
                "content": "快件已到达【深圳南山区营业部】"
            }
        ]
    }
}
```

---

## 九、评价服务 (8089)

### 9.1 商品评价列表

```
GET /api/review/product/{productId}?page=1&size=10
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "total": 500,
        "avgRating": 4.8,
        "goodRate": 98,
        "list": [
            {
                "reviewId": 1,
                "userId": 100,
                "nickname": "用户***",
                "avatar": "https://...",
                "rating": 5,
                "content": "非常满意，物流很快",
                "images": ["https://...", "https://..."],
                "skuAttr": "256G 黑色",
                "createdAt": "2023-12-10 10:00:00",
                "replyContent": "感谢您的支持！",
                "replyTime": "2023-12-10 14:00:00"
            }
        ]
    }
}
```

### 9.2 发布评价

```
POST /api/review/create
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "orderId": 1734567890123456789,
    "productId": 1,
    "rating": 5,
    "content": "非常满意，物流很快",
    "images": ["https://...", "https://..."],
    "anonymous": false
}
```

---

## 十、消息服务 (8091)

### 10.1 消息列表

```
GET /api/message/list?page=1&size=20&type=1
Header: Authorization: Bearer {token}
```

**查询参数**:
| 参数 | 说明 |
|------|------|
| type | 1-系统通知 2-订单消息 3-促销消息 |

### 10.2 标记已读

```
POST /api/message/read/{messageId}
Header: Authorization: Bearer {token}
```

### 10.3 未读消息数

```
GET /api/message/unread-count
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "total": 5,
        "system": 2,
        "order": 3,
        "promotion": 0
    }
}
```

---

## 十一、商家服务 (8092)

### 11.1 商家入驻申请

```
POST /api/merchant/apply
Header: Authorization: Bearer {token}
```

**请求参数**:
```json
{
    "merchantName": "品牌旗舰店",
    "contactName": "张经理",
    "contactPhone": "13800138000",
    "businessLicense": "https://...",
    "idCardFront": "https://...",
    "idCardBack": "https://..."
}
```

### 11.2 商家店铺列表

```
GET /api/merchant/shops
Header: Authorization: Bearer {token}
```

---

## 十二、搜索服务 (8087)

### 12.1 商品搜索

```
GET /api/search/product?keyword=手机&page=1&size=20
```

### 12.2 热搜词

```
GET /api/search/hot
```

**响应**:
```json
{
    "code": 200,
    "data": [
        {"keyword": "iPhone 15", "count": 10000},
        {"keyword": "华为Mate60", "count": 8000}
    ]
}
```

### 12.3 搜索历史

```
GET /api/search/history
Header: Authorization: Bearer {token}
```

---

## 十三、统计服务 (8093)

### 13.1 数据概览（商家后台）

```
GET /api/statistics/dashboard
Header: Authorization: Bearer {token}
```

**响应**:
```json
{
    "code": 200,
    "data": {
        "todayOrders": 100,
        "todaySales": 50000.00,
        "todayVisitors": 1000,
        "totalOrders": 10000,
        "totalSales": 5000000.00,
        "totalUsers": 50000
    }
}
```

---

## Swagger 在线文档

每个服务启动后可访问 Swagger UI：

| 服务 | Swagger 地址 |
|------|-------------|
| 用户服务 | http://localhost:8081/swagger-ui.html |
| 商品服务 | http://localhost:8082/swagger-ui.html |
| 订单服务 | http://localhost:8083/swagger-ui.html |
| 支付服务 | http://localhost:8084/swagger-ui.html |
| 营销服务 | http://localhost:8085/swagger-ui.html |
| 积分服务 | http://localhost:8086/swagger-ui.html |
| 搜索服务 | http://localhost:8087/swagger-ui.html |
| 购物车服务 | http://localhost:8088/swagger-ui.html |
| 评价服务 | http://localhost:8089/swagger-ui.html |
| 物流服务 | http://localhost:8090/swagger-ui.html |
| 消息服务 | http://localhost:8091/swagger-ui.html |
| 商家服务 | http://localhost:8092/swagger-ui.html |
| 统计服务 | http://localhost:8093/swagger-ui.html |

---

**文档版本**: v1.0  
**最后更新**: 2024-12-15  
**维护人员**: PinDou Mall Team
