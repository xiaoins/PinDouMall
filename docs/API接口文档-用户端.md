# PinDou Mall 用户端 API 接口文档

## 文档说明

- **基础URL**: `http://localhost:8080/api`
- **接口协议**: HTTP/HTTPS
- **数据格式**: JSON
- **字符编码**: UTF-8
- **Token验证**: 除登录注册外，其他接口需在Header中携带 `Authorization: Bearer {token}`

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

### 常用状态码

| 状态码 | 说明 |
|-------|------|
| 200 | 成功 |
| 40001 | 业务异常 |
| 40101 | 未登录 |
| 40102 | Token无效 |
| 40103 | Token已过期 |
| 40301 | 无权限访问 |
| 50001 | 系统内部错误 |

---

## 一、用户模块

### 1.1 发送验证码

**接口地址**: `POST /user/sendCode`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| mobile | String | 是 | 手机号 |
| type | String | 是 | 类型: REGISTER-注册, LOGIN-登录 |

**请求示例**:

```json
{
  "mobile": "13800138000",
  "type": "REGISTER"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "验证码已发送",
  "data": null,
  "timestamp": 1701234567890
}
```

---

### 1.2 用户注册

**接口地址**: `POST /user/register`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| username | String | 是 | 用户名(4-16位字母数字下划线) |
| password | String | 是 | 密码(6-20位) |
| mobile | String | 是 | 手机号 |
| verifyCode | String | 是 | 验证码 |
| nickname | String | 否 | 昵称 |

**请求示例**:

```json
{
  "username": "zhangsan",
  "password": "123456",
  "mobile": "13800138000",
  "verifyCode": "123456",
  "nickname": "张三"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "注册成功",
  "data": {
    "userId": 1001,
    "username": "zhangsan",
    "nickname": "张三",
    "mobile": "138****8000",
    "token": "eyJhbGciOiJIUzUxMiJ9..."
  },
  "timestamp": 1701234567890
}
```

---

### 1.3 用户登录

**接口地址**: `POST /user/login`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| username | String | 是 | 用户名或手机号 |
| password | String | 是 | 密码 |

**请求示例**:

```json
{
  "username": "testuser",
  "password": "test123456"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "userId": 1,
    "username": "testuser",
    "nickname": "测试用户",
    "avatar": "https://cdn.pindoumall.com/default-avatar.png",
    "mobile": "138****8000",
    "level": 1,
    "points": 100,
    "token": "eyJhbGciOiJIUzUxMiJ9..."
  },
  "timestamp": 1701234567890
}
```

---

### 1.4 获取用户信息

**接口地址**: `GET /user/info`

**是否需要认证**: 是

**请求参数**: 无

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "userId": 1,
    "username": "testuser",
    "nickname": "测试用户",
    "avatar": "https://cdn.pindoumall.com/default-avatar.png",
    "mobile": "138****8000",
    "email": "test@pindoumall.com",
    "gender": 1,
    "points": 100,
    "level": 1,
    "levelName": "新手会员",
    "totalAmount": 0.00
  },
  "timestamp": 1701234567890
}
```

---

### 1.5 修改用户信息

**接口地址**: `PUT /user/update`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| nickname | String | 否 | 昵称 |
| avatar | String | 否 | 头像URL |
| gender | Integer | 否 | 性别: 0-未知 1-男 2-女 |
| birthday | String | 否 | 生日(yyyy-MM-dd) |
| email | String | 否 | 邮箱 |

**请求示例**:

```json
{
  "nickname": "新昵称",
  "gender": 1,
  "birthday": "1990-01-01"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null,
  "timestamp": 1701234567890
}
```

---

### 1.6 修改密码

**接口地址**: `PUT /user/password`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| oldPassword | String | 是 | 旧密码 |
| newPassword | String | 是 | 新密码 |

**请求示例**:

```json
{
  "oldPassword": "123456",
  "newPassword": "654321"
}
```

---

## 二、商品模块

### 2.1 商品分类列表

**接口地址**: `GET /product/category/tree`

**是否需要认证**: 否

**请求参数**: 无

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "categoryId": 1,
      "categoryName": "数码电器",
      "icon": "https://cdn.pindoumall.com/category/1.png",
      "children": [
        {
          "categoryId": 2,
          "categoryName": "手机通讯",
          "icon": null,
          "children": []
        }
      ]
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 2.2 商品列表(分页)

**接口地址**: `GET /product/list`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 | 默认值 |
|-------|------|-----|------|-------|
| pageNum | Integer | 否 | 页码 | 1 |
| pageSize | Integer | 否 | 每页数量 | 10 |
| categoryId | Long | 否 | 分类ID | - |
| brandId | Long | 否 | 品牌ID | - |
| keyword | String | 否 | 搜索关键词 | - |
| minPrice | Decimal | 否 | 最低价格 | - |
| maxPrice | Decimal | 否 | 最高价格 | - |
| sortField | String | 否 | 排序字段: price-价格 sales-销量 | - |
| sortOrder | String | 否 | 排序方向: asc-升序 desc-降序 | desc |

**请求示例**:

```
GET /product/list?pageNum=1&pageSize=10&categoryId=2&sortField=sales&sortOrder=desc
```

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 100,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 10,
    "list": [
      {
        "productId": 1,
        "productName": "iPhone 15 Pro 256GB",
        "price": 7999.00,
        "originalPrice": 8999.00,
        "mainImage": "https://cdn.pindoumall.com/iphone15.jpg",
        "salesCount": 50,
        "isGroupBuy": 1,
        "groupPrice": 7699.00,
        "groupNum": 3
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 2.3 商品详情

**接口地址**: `GET /product/detail/{productId}`

**是否需要认证**: 否

**路径参数**:

| 参数名 | 类型 | 说明 |
|-------|------|------|
| productId | Long | 商品ID |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "productId": 1,
    "productName": "iPhone 15 Pro 256GB",
    "categoryId": 2,
    "categoryName": "手机通讯",
    "brandId": 1,
    "brandName": "Apple",
    "price": 7999.00,
    "originalPrice": 8999.00,
    "stock": 100,
    "salesCount": 50,
    "mainImage": "https://cdn.pindoumall.com/iphone15.jpg",
    "images": [
      "https://cdn.pindoumall.com/iphone15-1.jpg",
      "https://cdn.pindoumall.com/iphone15-2.jpg"
    ],
    "description": "全新iPhone 15 Pro",
    "detail": "<p>商品详情HTML</p>",
    "isGroupBuy": 1,
    "groupPrice": 7699.00,
    "groupNum": 3,
    "skuList": [
      {
        "skuId": 1,
        "skuName": "深空黑 256GB",
        "price": 7999.00,
        "stock": 50,
        "image": "https://cdn.pindoumall.com/sku-1.jpg"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 2.4 商品搜索

**接口地址**: `GET /product/search`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| keyword | String | 是 | 搜索关键词 |
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |

**响应格式**: 同商品列表

---

## 三、购物车模块

### 3.1 添加商品到购物车

**接口地址**: `POST /cart/add`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| productId | Long | 是 | 商品ID |
| skuId | Long | 是 | SKU ID |
| quantity | Integer | 是 | 数量 |

**请求示例**:

```json
{
  "productId": 1,
  "skuId": 1,
  "quantity": 1
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "添加成功",
  "data": null,
  "timestamp": 1701234567890
}
```

---

### 3.2 购物车列表

**接口地址**: `GET /cart/list`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "items": [
      {
        "cartId": 1,
        "productId": 1,
        "productName": "iPhone 15 Pro 256GB",
        "skuId": 1,
        "skuName": "深空黑 256GB",
        "price": 7999.00,
        "quantity": 1,
        "image": "https://cdn.pindoumall.com/iphone15.jpg",
        "selected": true,
        "stock": 50
      }
    ],
    "totalCount": 1,
    "totalAmount": 7999.00,
    "selectedCount": 1,
    "selectedAmount": 7999.00
  },
  "timestamp": 1701234567890
}
```

---

### 3.3 更新购物车商品数量

**接口地址**: `PUT /cart/update`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| cartId | Long | 是 | 购物车ID |
| quantity | Integer | 是 | 数量 |

---

### 3.4 删除购物车商品

**接口地址**: `DELETE /cart/delete/{cartId}`

**是否需要认证**: 是

**路径参数**:

| 参数名 | 类型 | 说明 |
|-------|------|------|
| cartId | Long | 购物车ID |

---

### 3.5 选中/取消选中

**接口地址**: `PUT /cart/select`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| cartId | Long | 是 | 购物车ID,传0表示全选 |
| selected | Boolean | 是 | 是否选中 |

---

## 四、订单模块

### 4.1 创建订单

**接口地址**: `POST /order/create`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| addressId | Long | 是 | 收货地址ID |
| items | Array | 是 | 订单商品列表 |
| couponId | Long | 否 | 优惠券ID |
| pointsAmount | Decimal | 否 | 积分抵扣金额 |
| buyerMessage | String | 否 | 买家留言 |
| isGroupBuy | Boolean | 否 | 是否拼团 |
| groupBuyId | Long | 否 | 拼团ID(参团时必填) |

**items结构**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| productId | Long | 是 | 商品ID |
| skuId | Long | 是 | SKU ID |
| quantity | Integer | 是 | 数量 |

**请求示例**:

```json
{
  "addressId": 1,
  "items": [
    {
      "productId": 1,
      "skuId": 1,
      "quantity": 1
    }
  ],
  "pointsAmount": 10.00,
  "buyerMessage": "请尽快发货"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "订单创建成功",
  "data": {
    "orderId": 1001,
    "orderNo": "202412020001",
    "totalAmount": 7999.00,
    "payAmount": 7989.00
  },
  "timestamp": 1701234567890
}
```

---

### 4.2 订单列表

**接口地址**: `GET /order/list`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| status | Integer | 否 | 订单状态: 10-待支付 20-待发货 30-待收货 40-已完成 50-已取消 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 10,
    "list": [
      {
        "orderId": 1001,
        "orderNo": "202412020001",
        "totalAmount": 7999.00,
        "payAmount": 7989.00,
        "orderStatus": 10,
        "orderStatusText": "待支付",
        "items": [
          {
            "productName": "iPhone 15 Pro 256GB",
            "skuName": "深空黑 256GB",
            "price": 7999.00,
            "quantity": 1,
            "image": "https://cdn.pindoumall.com/iphone15.jpg"
          }
        ],
        "createdAt": "2024-12-02 10:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 4.3 订单详情

**接口地址**: `GET /order/detail/{orderId}`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "orderId": 1001,
    "orderNo": "202412020001",
    "orderStatus": 10,
    "orderStatusText": "待支付",
    "totalAmount": 7999.00,
    "payAmount": 7989.00,
    "discountAmount": 0.00,
    "pointsAmount": 10.00,
    "freightAmount": 0.00,
    "receiverName": "张三",
    "receiverPhone": "138****8000",
    "receiverAddress": "北京市朝阳区XXX小区",
    "items": [
      {
        "productId": 1,
        "productName": "iPhone 15 Pro 256GB",
        "skuId": 1,
        "skuName": "深空黑 256GB",
        "price": 7999.00,
        "quantity": 1,
        "image": "https://cdn.pindoumall.com/iphone15.jpg"
      }
    ],
    "createdAt": "2024-12-02 10:00:00"
  },
  "timestamp": 1701234567890
}
```

---

### 4.4 取消订单

**接口地址**: `PUT /order/cancel/{orderId}`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| cancelReason | String | 是 | 取消原因 |

---

### 4.5 确认收货

**接口地址**: `PUT /order/confirm/{orderId}`

**是否需要认证**: 是

---

## 五、支付模块

### 5.1 创建支付

**接口地址**: `POST /payment/create`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| orderId | Long | 是 | 订单ID |
| paymentMethod | String | 是 | 支付方式: WECHAT-微信 ALIPAY-支付宝 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "paymentId": 1001,
    "qrCode": "https://cdn.pindoumall.com/pay/qrcode.png",
    "expireTime": "2024-12-02 10:30:00"
  },
  "timestamp": 1701234567890
}
```

---

### 5.2 查询支付状态

**接口地址**: `GET /payment/status/{orderId}`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "payStatus": 1,
    "payStatusText": "已支付",
    "paidAt": "2024-12-02 10:05:00"
  },
  "timestamp": 1701234567890
}
```

---

## 六、积分模块

### 6.1 积分余额

**接口地址**: `GET /points/balance`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "points": 1250,
    "canExchangeAmount": 12.50
  },
  "timestamp": 1701234567890
}
```

---

### 6.2 积分流水

**接口地址**: `GET /points/records`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 50,
    "list": [
      {
        "recordId": 1,
        "points": 100,
        "balance": 1250,
        "type": 2,
        "typeText": "购物获得",
        "description": "订单202412020001完成",
        "createdAt": "2024-12-02 10:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 6.3 每日签到

**接口地址**: `POST /points/signin`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "签到成功",
  "data": {
    "points": 10,
    "continueDays": 5
  },
  "timestamp": 1701234567890
}
```

---

## 七、营销模块

### 7.1 拼团列表

**接口地址**: `GET /promotion/groupbuy/list`

**是否需要认证**: 否

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "list": [
      {
        "groupBuyId": 1,
        "productId": 1,
        "productName": "iPhone 15 Pro 256GB",
        "groupPrice": 7699.00,
        "originalPrice": 7999.00,
        "groupNum": 3,
        "currentNum": 1,
        "leaderName": "张三",
        "remainTime": 82800,
        "status": 1
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 7.2 发起拼团

**接口地址**: `POST /promotion/groupbuy/create`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| productId | Long | 是 | 商品ID |
| skuId | Long | 是 | SKU ID |

---

### 7.3 优惠券列表

**接口地址**: `GET /promotion/coupon/list`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "list": [
      {
        "couponId": 1,
        "couponName": "满100减10",
        "couponType": 1,
        "minAmount": 100.00,
        "discountAmount": 10.00,
        "startTime": "2024-12-01 00:00:00",
        "endTime": "2024-12-31 23:59:59",
        "status": 0,
        "statusText": "未使用"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 7.4 领取优惠券

**接口地址**: `POST /promotion/coupon/receive/{couponId}`

**是否需要认证**: 是

---

## 八、地址模块

### 8.1 地址列表

**接口地址**: `GET /user/address/list`

**是否需要认证**: 是

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "addressId": 1,
      "receiverName": "张三",
      "receiverPhone": "13800138000",
      "province": "北京市",
      "city": "北京市",
      "district": "朝阳区",
      "detailAddress": "XXX小区1号楼",
      "isDefault": 1,
      "tag": "家"
    }
  ],
  "timestamp": 1701234567890
}
```

---

### 8.2 添加地址

**接口地址**: `POST /user/address/add`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| receiverName | String | 是 | 收货人姓名 |
| receiverPhone | String | 是 | 收货人手机号 |
| province | String | 是 | 省份 |
| city | String | 是 | 城市 |
| district | String | 是 | 区/县 |
| detailAddress | String | 是 | 详细地址 |
| isDefault | Integer | 否 | 是否默认: 1-是 0-否 |
| tag | String | 否 | 标签: 家/公司/学校 |

---

### 8.3 修改地址

**接口地址**: `PUT /user/address/update/{addressId}`

**是否需要认证**: 是

---

### 8.4 删除地址

**接口地址**: `DELETE /user/address/delete/{addressId}`

**是否需要认证**: 是

---

## 九、评价模块

### 9.1 商品评价列表

**接口地址**: `GET /review/list/{productId}`

**是否需要认证**: 否

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| pageNum | Integer | 否 | 页码 |
| pageSize | Integer | 否 | 每页数量 |
| type | String | 否 | 类型: all-全部 good-好评 medium-中评 bad-差评 |

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "total": 100,
    "goodRate": 95.5,
    "list": [
      {
        "reviewId": 1,
        "username": "张三",
        "avatar": "https://cdn.pindoumall.com/avatar.png",
        "rating": 5,
        "content": "非常好，物超所值！",
        "images": [
          "https://cdn.pindoumall.com/review/1.jpg"
        ],
        "createdAt": "2024-12-01 10:00:00"
      }
    ]
  },
  "timestamp": 1701234567890
}
```

---

### 9.2 提交评价

**接口地址**: `POST /review/submit`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| orderId | Long | 是 | 订单ID |
| productId | Long | 是 | 商品ID |
| rating | Integer | 是 | 评分: 1-5星 |
| content | String | 是 | 评价内容 |
| images | Array | 否 | 晒单图片URL数组 |
| isAnonymous | Boolean | 否 | 是否匿名 |

---

## 十、收藏模块

### 10.1 收藏商品

**接口地址**: `POST /user/favorite/add`

**是否需要认证**: 是

**请求参数**:

| 参数名 | 类型 | 必填 | 说明 |
|-------|------|-----|------|
| productId | Long | 是 | 商品ID |

---

### 10.2 取消收藏

**接口地址**: `DELETE /user/favorite/delete/{productId}`

**是否需要认证**: 是

---

### 10.3 收藏列表

**接口地址**: `GET /user/favorite/list`

**是否需要认证**: 是

**响应格式**: 同商品列表

---

## 附录

### A. 错误码对照表

| 错误码 | 说明 | 处理建议 |
|-------|------|---------|
| 40003 | 商品库存不足 | 提示用户减少购买数量 |
| 40006 | 积分余额不足 | 提示用户减少积分抵扣 |
| 40007 | 订单不存在 | 检查订单ID是否正确 |
| 40101 | 用户未登录 | 跳转到登录页面 |
| 40103 | Token已过期 | 刷新Token或重新登录 |
| 70001 | 访问过于频繁 | 稍后重试 |

### B. 枚举值说明

**订单状态**:
- 10: 待支付
- 20: 待发货
- 30: 待收货
- 40: 已完成
- 50: 已取消
- 60: 售后中

**会员等级**:
- 1: 新手会员
- 2: 银牌会员
- 3: 金牌会员
- 4: 钻石会员
- 5: 至尊会员

**积分类型**:
- 1: 签到
- 2: 购物
- 3: 评价
- 4: 兑换
- 5: 过期
- 6: 退款

---

**文档版本**: v1.0  
**最后更新**: 2024-12-02  
**维护团队**: PinDou Mall 前端团队
