# PinDou Mall 管理端 API 接口文档

## 文档说明

- **基础URL**: `http://localhost:8080/admin`
- **接口协议**: HTTP/HTTPS
- **数据格式**: JSON
- **字符编码**: UTF-8
- **Token验证**: 所有接口需在Header中携带 `Authorization: Bearer {adminToken}`

---

## 统一响应格式

### 成功响应

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {},
  "timestamp": 1701234567890
}
```

### 失败响应

```json
{
  "code": 40001,
  "message": "错误信息描述",
  "data": null,
  "timestamp": 1701234567890
}
```

---

## 一、管理员模块

### 1.1 管理员登录

**接口地址**: `POST /admin/login`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| username | String | 是 | 管理员账号 |
| password | String | 是 | 密码 |
| captcha | String | 是 | 验证码 |

**请求示例**:

```json
{
  "username": "admin",
  "password": "admin123",
  "captcha": "ABCD"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "adminId": 1,
    "username": "admin",
    "realName": "系统管理员",
    "roleId": 1,
    "roleName": "超级管理员",
    "permissions": ["user:view", "product:manage", "order:manage"],
    "token": "eyJhbGciOiJIUzUxMiJ9..."
  },
  "timestamp": 1701234567890
}
```

---

### 1.2 修改密码

**接口地址**: `PUT /admin/password`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| oldPassword | String | 是 | 旧密码 |
| newPassword | String | 是 | 新密码 |

---

### 1.3 管理员列表

**接口地址**: `GET /admin/list`

**是否需要认证**: 是

**权限要求**: `admin:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| keyword | String | 否 | 搜索关键词 |
| status | Integer | 否 | 状态: 1-启用 0-禁用 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 10,
    "list": [
      {
        "adminId": 1,
        "username": "admin",
        "realName": "系统管理员",
        "mobile": "13800138000",
        "roleId": 1,
        "roleName": "超级管理员",
        "status": 1,
        "lastLoginTime": "2024-12-02 10:00:00",
        "createdAt": "2024-01-01 00:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 1.4 添加管理员

**接口地址**: `POST /admin/add`

**是否需要认证**: 是

**权限要求**: `admin:add`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| username | String | 是 | 管理员账号 |
| password | String | 是 | 密码 |
| realName | String | 是 | 真实姓名 |
| mobile | String | 是 | 手机号 |
| roleId | Long | 是 | 角色ID |

---

### 1.5 编辑管理员

**接口地址**: `PUT /admin/update/{adminId}`

**是否需要认证**: 是

**权限要求**: `admin:edit`

---

### 1.6 删除管理员

**接口地址**: `DELETE /admin/delete/{adminId}`

**是否需要认证**: 是

**权限要求**: `admin:delete`

---

## 二、用户管理

### 2.1 用户列表

**接口地址**: `GET /user/list`

**是否需要认证**: 是

**权限要求**: `user:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| keyword | String | 否 | 搜索关键词(用户名/手机号) |
| level | Integer | 否 | 会员等级 |
| status | Integer | 否 | 状态: 1-正常 0-禁用 |
| startDate | String | 否 | 注册开始日期 |
| endDate | String | 否 | 注册结束日期 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 1000,
    "list": [
      {
        "userId": 1,
        "username": "testuser",
        "nickname": "测试用户",
        "mobile": "138****8000",
        "email": "test@pindoumall.com",
        "level": 1,
        "levelName": "新手会员",
        "points": 100,
        "totalAmount": 1500.00,
        "status": 1,
        "lastLoginTime": "2024-12-02 10:00:00",
        "createdAt": "2024-01-01 00:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 2.2 用户详情

**接口地址**: `GET /user/detail/{userId}`

**是否需要认证**: 是

**权限要求**: `user:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "userId": 1,
    "username": "testuser",
    "nickname": "测试用户",
    "mobile": "13800138000",
    "email": "test@pindoumall.com",
    "avatar": "https://cdn.pindoumall.com/avatar.png",
    "gender": 1,
    "birthday": "1990-01-01",
    "points": 100,
    "level": 1,
    "levelName": "新手会员",
    "totalAmount": 1500.00,
    "orderCount": 10,
    "status": 1,
    "lastLoginIp": "192.168.1.100",
    "lastLoginTime": "2024-12-02 10:00:00",
    "createdAt": "2024-01-01 00:00:00"
  },
  "timestamp": 1701234567890
}
```

---

### 2.3 禁用/启用用户

**接口地址**: `PUT /user/status/{userId}`

**是否需要认证**: 是

**权限要求**: `user:edit`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| status | Integer | 是 | 状态: 1-启用 0-禁用 |
| reason | String | 否 | 操作原因 |

---

### 2.4 重置用户密码

**接口地址**: `PUT /user/resetPassword/{userId}`

**是否需要认证**: 是

**权限要求**: `user:edit`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| newPassword | String | 是 | 新密码 |

---

### 2.5 用户积分调整

**接口地址**: `POST /user/adjustPoints`

**是否需要认证**: 是

**权限要求**: `user:edit`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| userId | Long | 是 | 用户ID |
| points | Integer | 是 | 积分(正数增加,负数扣减) |
| description | String | 是 | 调整说明 |

---

## 三、商品管理

### 3.1 商品列表

**接口地址**: `GET /product/list`

**是否需要认证**: 是

**权限要求**: `product:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| keyword | String | 否 | 商品名称/SPU编码 |
| categoryId | Long | 否 | 分类ID |
| brandId | Long | 否 | 品牌ID |
| status | Integer | 否 | 状态: 1-上架 0-下架 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 500,
    "list": [
      {
        "productId": 1,
        "spuCode": "SPU001",
        "productName": "iPhone 15 Pro 256GB",
        "categoryName": "手机通讯",
        "brandName": "Apple",
        "price": 7999.00,
        "stock": 100,
        "salesCount": 50,
        "status": 1,
        "createdAt": "2024-01-01 00:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 3.2 商品详情

**接口地址**: `GET /product/detail/{productId}`

**是否需要认证**: 是

**权限要求**: `product:view`

---

### 3.3 添加商品

**接口地址**: `POST /product/add`

**是否需要认证**: 是

**权限要求**: `product:add`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| spuCode | String | 是 | SPU编码 |
| productName | String | 是 | 商品名称 |
| categoryId | Long | 是 | 分类ID |
| brandId | Long | 否 | 品牌ID |
| price | Decimal | 是 | 售价 |
| originalPrice | Decimal | 否 | 原价 |
| stock | Integer | 是 | 库存 |
| mainImage | String | 是 | 主图URL |
| images | Array | 否 | 商品图片数组 |
| description | String | 是 | 商品描述 |
| detail | String | 是 | 详情(HTML) |
| isGroupBuy | Integer | 否 | 是否支持拼团 |
| groupPrice | Decimal | 否 | 拼团价 |
| groupNum | Integer | 否 | 成团人数 |
| skuList | Array | 否 | SKU列表 |

**SKU结构**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| skuCode | String | 是 | SKU编码 |
| skuName | String | 是 | SKU名称 |
| skuAttr | String | 否 | 规格属性JSON |
| price | Decimal | 是 | 价格 |
| stock | Integer | 是 | 库存 |
| image | String | 否 | SKU图片 |

---

### 3.4 编辑商品

**接口地址**: `PUT /product/update/{productId}`

**是否需要认证**: 是

**权限要求**: `product:edit`

---

### 3.5 删除商品

**接口地址**: `DELETE /product/delete/{productId}`

**是否需要认证**: 是

**权限要求**: `product:delete`

---

### 3.6 上架/下架商品

**接口地址**: `PUT /product/status/{productId}`

**是否需要认证**: 是

**权限要求**: `product:edit`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| status | Integer | 是 | 状态: 1-上架 0-下架 |

---

### 3.7 批量导入商品

**接口地址**: `POST /product/import`

**是否需要认证**: 是

**权限要求**: `product:import`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| file | File | 是 | Excel文件 |

---

### 3.8 商品分类管理

**接口地址**: `GET /product/category/tree`

**是否需要认证**: 是

**权限要求**: `category:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "categoryId": 1,
      "categoryName": "数码电器",
      "parentId": 0,
      "level": 1,
      "sortOrder": 1,
      "status": 1,
      "children": [
        {
          "categoryId": 2,
          "categoryName": "手机通讯",
          "parentId": 1,
          "level": 2,
          "sortOrder": 1,
          "status": 1,
          "children": []
        }
      ]
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 3.9 添加分类

**接口地址**: `POST /product/category/add`

**是否需要认证**: 是

**权限要求**: `category:add`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| categoryName | String | 是 | 分类名称 |
| parentId | Long | 是 | 父分类ID,0表示一级分类 |
| icon | String | 否 | 分类图标 |
| sortOrder | Integer | 否 | 排序号 |

---

### 3.10 品牌管理

**接口地址**: `GET /product/brand/list`

**是否需要认证**: 是

**权限要求**: `brand:view`

---

## 四、订单管理

### 4.1 订单列表

**接口地址**: `GET /order/list`

**是否需要认证**: 是

**权限要求**: `order:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| orderNo | String | 否 | 订单号 |
| userId | Long | 否 | 用户ID |
| orderStatus | Integer | 否 | 订单状态 |
| payStatus | Integer | 否 | 支付状态 |
| startDate | String | 否 | 开始日期 |
| endDate | String | 否 | 结束日期 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 5000,
    "list": [
      {
        "orderId": 1001,
        "orderNo": "202412020001",
        "userId": 1,
        "username": "testuser",
        "totalAmount": 7999.00,
        "payAmount": 7989.00,
        "orderStatus": 20,
        "orderStatusText": "待发货",
        "payStatus": 1,
        "payStatusText": "已支付",
        "paymentMethod": "WECHAT",
        "itemCount": 1,
        "receiverName": "张三",
        "receiverPhone": "138****8000",
        "paidAt": "2024-12-02 10:05:00",
        "createdAt": "2024-12-02 10:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 4.2 订单详情

**接口地址**: `GET /order/detail/{orderId}`

**是否需要认证**: 是

**权限要求**: `order:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "orderId": 1001,
    "orderNo": "202412020001",
    "userId": 1,
    "username": "testuser",
    "mobile": "138****8000",
    "totalAmount": 7999.00,
    "payAmount": 7989.00,
    "discountAmount": 0.00,
    "pointsAmount": 10.00,
    "freightAmount": 0.00,
    "orderStatus": 20,
    "orderStatusText": "待发货",
    "payStatus": 1,
    "paymentMethod": "WECHAT",
    "receiverName": "张三",
    "receiverPhone": "13800138000",
    "receiverAddress": "北京市朝阳区XXX小区1号楼",
    "buyerMessage": "请尽快发货",
    "items": [
      {
        "productId": 1,
        "productName": "iPhone 15 Pro 256GB",
        "skuId": 1,
        "skuName": "深空黑 256GB",
        "price": 7999.00,
        "quantity": 1,
        "totalAmount": 7999.00,
        "image": "https://cdn.pindoumall.com/iphone15.jpg"
      }
    ],
    "paidAt": "2024-12-02 10:05:00",
    "createdAt": "2024-12-02 10:00:00"
  },
  "timestamp": 1701234567890
}
```

---

### 4.3 订单发货

**接口地址**: `POST /order/ship`

**是否需要认证**: 是

**权限要求**: `order:ship`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| orderId | Long | 是 | 订单ID |
| logisticsCompany | String | 是 | 物流公司 |
| logisticsNo | String | 是 | 物流单号 |

---

### 4.4 订单备注

**接口地址**: `PUT /order/remark/{orderId}`

**是否需要认证**: 是

**权限要求**: `order:edit`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| remark | String | 是 | 备注内容 |

---

### 4.5 订单退款

**接口地址**: `POST /order/refund`

**是否需要认证**: 是

**权限要求**: `order:refund`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| orderId | Long | 是 | 订单ID |
| refundAmount | Decimal | 是 | 退款金额 |
| refundReason | String | 是 | 退款原因 |

---

### 4.6 订单导出

**接口地址**: `GET /order/export`

**是否需要认证**: 是

**权限要求**: `order:export`

**请求参数**: 同订单列表

**响应**: Excel文件流

---

## 五、营销管理

### 5.1 优惠券列表

**接口地址**: `GET /promotion/coupon/list`

**是否需要认证**: 是

**权限要求**: `coupon:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 50,
    "list": [
      {
        "couponId": 1,
        "couponName": "满100减10",
        "couponType": 1,
        "couponTypeText": "满减券",
        "minAmount": 100.00,
        "discountAmount": 10.00,
        "totalCount": 1000,
        "receivedCount": 500,
        "usedCount": 200,
        "startTime": "2024-12-01 00:00:00",
        "endTime": "2024-12-31 23:59:59",
        "status": 1,
        "createdAt": "2024-11-01 00:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 5.2 创建优惠券

**接口地址**: `POST /promotion/coupon/add`

**是否需要认证**: 是

**权限要求**: `coupon:add`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| couponName | String | 是 | 优惠券名称 |
| couponType | Integer | 是 | 类型: 1-满减券 2-折扣券 3-品类券 |
| minAmount | Decimal | 是 | 使用门槛金额 |
| discountAmount | Decimal | 否 | 优惠金额(满减券) |
| discountRate | Decimal | 否 | 折扣率(折扣券,如0.9表示9折) |
| totalCount | Integer | 是 | 发放总数 |
| limitPerUser | Integer | 是 | 每人限领数量 |
| startTime | String | 是 | 开始时间 |
| endTime | String | 是 | 结束时间 |
| categoryIds | Array | 否 | 适用分类ID数组(品类券) |

---

### 5.3 秒杀活动列表

**接口地址**: `GET /promotion/seckill/list`

**是否需要认证**: 是

**权限要求**: `seckill:view`

---

### 5.4 创建秒杀活动

**接口地址**: `POST /promotion/seckill/add`

**是否需要认证**: 是

**权限要求**: `seckill:add`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| activityName | String | 是 | 活动名称 |
| productId | Long | 是 | 商品ID |
| seckillPrice | Decimal | 是 | 秒杀价 |
| seckillStock | Integer | 是 | 秒杀库存 |
| limitPerUser | Integer | 是 | 每人限购数量 |
| startTime | String | 是 | 开始时间 |
| endTime | String | 是 | 结束时间 |

---

### 5.5 拼团活动列表

**接口地址**: `GET /promotion/groupbuy/list`

**是否需要认证**: 是

**权限要求**: `groupbuy:view`

---

## 六、统计分析

### 6.1 首页统计概览

**接口地址**: `GET /statistics/dashboard`

**是否需要认证**: 是

**权限要求**: `statistics:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "today": {
      "orderCount": 150,
      "orderAmount": 125000.00,
      "newUserCount": 50,
      "payUserCount": 80
    },
    "yesterday": {
      "orderCount": 120,
      "orderAmount": 98000.00,
      "newUserCount": 40,
      "payUserCount": 65
    },
    "month": {
      "orderCount": 3500,
      "orderAmount": 2800000.00,
      "newUserCount": 1200,
      "payUserCount": 1800
    },
    "total": {
      "userCount": 10000,
      "productCount": 500,
      "orderCount": 50000,
      "totalAmount": 50000000.00
    }
  },
  "timestamp": 1701234567890
}
```

---

### 6.2 销售趋势

**接口地址**: `GET /statistics/sales/trend`

**是否需要认证**: 是

**权限要求**: `statistics:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| startDate | String | 是 | 开始日期 |
| endDate | String | 是 | 结束日期 |
| type | String | 是 | 类型: day-按天 week-按周 month-按月 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "dates": ["2024-12-01", "2024-12-02", "2024-12-03"],
    "orderCounts": [120, 150, 130],
    "orderAmounts": [98000.00, 125000.00, 110000.00]
  },
  "timestamp": 1701234567890
}
```

---

### 6.3 商品销售排行

**接口地址**: `GET /statistics/product/rank`

**是否需要认证**: 是

**权限要求**: `statistics:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| startDate | String | 是 | 开始日期 |
| endDate | String | 是 | 结束日期 |
| type | String | 是 | 类型: sales-销量 amount-销售额 |
| limit | Integer | 否 | 返回数量,默认10 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "rank": 1,
      "productId": 1,
      "productName": "iPhone 15 Pro 256GB",
      "salesCount": 500,
      "salesAmount": 3999500.00
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 6.4 用户增长趋势

**接口地址**: `GET /statistics/user/growth`

**是否需要认证**: 是

**权限要求**: `statistics:view`

---

### 6.5 订单状态分布

**接口地址**: `GET /statistics/order/status`

**是否需要认证**: 是

**权限要求**: `statistics:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "pending": 150,
    "paid": 1200,
    "shipped": 800,
    "completed": 3000,
    "cancelled": 100
  },
  "timestamp": 1701234567890
}
```

---

## 七、系统设置

### 7.1 系统配置

**接口地址**: `GET /system/config`

**是否需要认证**: 是

**权限要求**: `system:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "siteName": "拼豆商城",
    "siteLogo": "https://cdn.pindoumall.com/logo.png",
    "customerService": "400-888-8888",
    "defaultFreight": 10.00,
    "freeFreightAmount": 99.00,
    "pointsRate": 0.01,
    "pointsMaxRate": 0.30
  },
  "timestamp": 1701234567890
}
```

---

### 7.2 更新系统配置

**接口地址**: `PUT /system/config`

**是否需要认证**: 是

**权限要求**: `system:edit`

---

### 7.3 角色管理

**接口地址**: `GET /system/role/list`

**是否需要认证**: 是

**权限要求**: `role:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "roleId": 1,
      "roleName": "超级管理员",
      "roleCode": "SUPER_ADMIN",
      "description": "拥有所有权限",
      "status": 1,
      "createdAt": "2024-01-01 00:00:00"
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 7.4 权限列表

**接口地址**: `GET /system/permission/tree`

**是否需要认证**: 是

**权限要求**: `permission:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "permissionId": 1,
      "permissionName": "用户管理",
      "permissionCode": "user",
      "type": "MENU",
      "children": [
        {
          "permissionId": 2,
          "permissionName": "查看用户",
          "permissionCode": "user:view",
          "type": "BUTTON",
          "children": []
        }
      ]
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 7.5 操作日志

**接口地址**: `GET /system/log/operation`

**是否需要认证**: 是

**权限要求**: `log:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| adminId | Long | 否 | 管理员ID |
| module | String | 否 | 操作模块 |
| startDate | String | 否 | 开始日期 |
| endDate | String | 否 | 结束日期 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 1000,
    "list": [
      {
        "logId": 1,
        "adminId": 1,
        "adminName": "admin",
        "module": "商品管理",
        "operation": "添加商品",
        "method": "POST",
        "url": "/admin/product/add",
        "ip": "192.168.1.100",
        "location": "北京市",
        "params": "{...}",
        "result": "成功",
        "executeTime": 120,
        "createdAt": "2024-12-02 10:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

## 八、内容管理

### 8.1 轮播图管理

**接口地址**: `GET /content/banner/list`

**是否需要认证**: 是

**权限要求**: `banner:view`

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "bannerId": 1,
      "bannerName": "首页轮播图1",
      "imageUrl": "https://cdn.pindoumall.com/banner/1.jpg",
      "linkUrl": "/product/detail/1",
      "position": "HOME",
      "sortOrder": 1,
      "status": 1,
      "startTime": "2024-12-01 00:00:00",
      "endTime": "2024-12-31 23:59:59"
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 8.2 添加轮播图

**接口地址**: `POST /content/banner/add`

**是否需要认证**: 是

**权限要求**: `banner:add`

---

### 8.3 公告管理

**接口地址**: `GET /content/notice/list`

**是否需要认证**: 是

**权限要求**: `notice:view`

---

## 九、财务管理

### 9.1 提现申请列表

**接口地址**: `GET /finance/withdraw/list`

**是否需要认证**: 是

**权限要求**: `finance:view`

---

### 9.2 审核提现

**接口地址**: `PUT /finance/withdraw/audit/{withdrawId}`

**是否需要认证**: 是

**权限要求**: `finance:audit`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| status | Integer | 是 | 状态: 2-通过 3-拒绝 |
| auditRemark | String | 否 | 审核备注 |

---

### 9.3 对账单

**接口地址**: `GET /finance/statement`

**是否需要认证**: 是

**权限要求**: `finance:view`

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| startDate | String | 是 | 开始日期 |
| endDate | String | 是 | 结束日期 |

---

## 附录

### A. 权限代码说明

| 模块 | 权限代码 | 说明 |
|------|---------|------|
| 管理员 | admin:view | 查看管理员 |
| 管理员 | admin:add | 添加管理员 |
| 管理员 | admin:edit | 编辑管理员 |
| 管理员 | admin:delete | 删除管理员 |
| 用户 | user:view | 查看用户 |
| 用户 | user:edit | 编辑用户 |
| 商品 | product:view | 查看商品 |
| 商品 | product:add | 添加商品 |
| 商品 | product:edit | 编辑商品 |
| 商品 | product:delete | 删除商品 |
| 订单 | order:view | 查看订单 |
| 订单 | order:ship | 订单发货 |
| 订单 | order:refund | 订单退款 |
| 营销 | coupon:view | 查看优惠券 |
| 营销 | coupon:add | 创建优惠券 |
| 统计 | statistics:view | 查看统计 |
| 系统 | system:view | 查看系统配置 |
| 系统 | system:edit | 编辑系统配置 |

### B. 数据导出说明

所有列表接口均支持导出Excel功能,只需在URL后添加 `&export=true` 参数即可。

示例:
```
GET /admin/order/list?pageNum=1&pageSize=10&export=true
```

### C. 批量操作说明

支持批量操作的接口,请求参数中使用 `ids` 数组传递多个ID:

```json
{
  "ids": [1, 2, 3, 4, 5],
  "operation": "delete"
}
```

---

**文档版本**: v1.0  
**最后更新**: 2024-12-02  
**维护团队**: PinDou Mall 后端团队
