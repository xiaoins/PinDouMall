# Swagger API文档使用指南

本文档说明如何使用Swagger查看和测试拼豆商城的API接口。

## 一、Swagger简介

本项目采用 **Springdoc OpenAPI 3.0**（标准Swagger实现），提供了：

- ✅ 符合OpenAPI 3.0规范的标准接口文档
- ✅ 交互式API测试界面
- ✅ 自动生成的接口文档，无需手动维护
- ✅ 支持多种导出格式（JSON、YAML）
- ✅ 轻量级，性能优于Knife4j

## 二、访问地址

### 各微服务Swagger地址

| 服务名称 | 端口 | Swagger UI | API文档(JSON) |
|---------|------|-----------|--------------|
| 用户服务 | 8081 | http://localhost:8081/swagger-ui.html | http://localhost:8081/v3/api-docs |
| 商品服务 | 8082 | http://localhost:8082/swagger-ui.html | http://localhost:8082/v3/api-docs |
| 订单服务 | 8083 | http://localhost:8083/swagger-ui.html | http://localhost:8083/v3/api-docs |
| 购物车服务 | 8088 | http://localhost:8088/swagger-ui.html | http://localhost:8088/v3/api-docs |
| 支付服务 | 8084 | http://localhost:8084/swagger-ui.html | http://localhost:8084/v3/api-docs |
| 营销服务 | 8085 | http://localhost:8085/swagger-ui.html | http://localhost:8085/v3/api-docs |
| 积分服务 | 8086 | http://localhost:8086/swagger-ui.html | http://localhost:8086/v3/api-docs |

### 通过网关访问（统一入口）

通过API网关可以访问所有服务的接口文档（需要配置网关聚合）：

- **网关地址**: http://localhost:8080/doc.html

## 三、快速开始

### 1. 启动微服务

```bash
# 启动基础设施（MySQL、Redis、Nacos等）
cd scripts/docker
docker-compose up -d

# 等待Nacos启动完成（约30秒）
docker logs -f pindoumall-nacos

# 启动用户服务
cd ../../pindoumall-user
mvn spring-boot:run

# 启动其他服务...
```

### 2. 访问Swagger UI

打开浏览器访问：http://localhost:8081/swagger-ui.html

![Swagger UI界面](https://via.placeholder.com/800x400?text=Swagger+UI)

### 3. 查看接口列表

Swagger UI会自动展示所有接口，按Controller分组：

- **用户服务**: 注册、登录、用户信息、地址管理
- **商品服务**: 商品列表、商品详情、分类、品牌
- **订单服务**: 创建订单、订单列表、订单详情

### 4. 测试接口

#### 示例：测试用户登录接口

1. **找到登录接口**：`POST /api/user/login`
2. **点击"Try it out"按钮**
3. **填写请求参数**：
   ```json
   {
     "username": "testuser",
     "password": "123456"
   }
   ```
4. **点击"Execute"执行请求**
5. **查看响应结果**：
   ```json
   {
     "code": 200,
     "message": "登录成功",
     "data": {
       "token": "eyJhbGciOiJIUzI1NiJ9...",
       "userId": 1,
       "username": "testuser"
     },
     "timestamp": 1701234567890
   }
   ```

#### 示例：测试需要认证的接口

1. **先登录获取Token**（参考上一步）
2. **复制Token值**
3. **点击页面右上角"Authorize"按钮**
4. **在弹窗中输入Token**：`Bearer <your-token>`
5. **点击"Authorize"确认**
6. **现在可以测试需要认证的接口了**

## 四、Swagger注解使用

### Controller层注解

```java
@RestController
@RequestMapping("/api/user")
@Tag(name = "用户管理", description = "用户注册、登录、信息管理")
public class UserController {

    @Operation(summary = "用户登录", description = "通过用户名/手机号+密码登录")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "登录成功"),
        @ApiResponse(responseCode = "401", description = "用户名或密码错误")
    })
    @PostMapping("/login")
    public Result<UserLoginVO> login(@Valid @RequestBody UserLoginDTO loginDTO) {
        // ...
    }

    @Operation(summary = "获取用户信息", description = "根据Token获取当前登录用户信息")
    @GetMapping("/info")
    public Result<UserInfoVO> getUserInfo(@RequestHeader("X-User-Id") Long userId) {
        // ...
    }
}
```

### DTO层注解

```java
@Data
@Schema(description = "用户登录请求")
public class UserLoginDTO {

    @Schema(description = "用户名或手机号", example = "testuser", required = true)
    @NotBlank(message = "用户名不能为空")
    private String username;

    @Schema(description = "密码", example = "123456", required = true)
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度6-20位")
    private String password;
}
```

### VO层注解

```java
@Data
@Schema(description = "用户登录响应")
public class UserLoginVO {

    @Schema(description = "JWT Token", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    @Schema(description = "用户ID", example = "1")
    private Long userId;

    @Schema(description = "用户名", example = "testuser")
    private String username;

    @Schema(description = "Token过期时间", example = "2025-01-08 12:00:00")
    private String expireTime;
}
```

## 五、常用注解说明

### API注解

| 注解 | 说明 | 使用位置 |
|-----|------|---------|
| `@Tag` | 标记Controller，对接口进行分组 | Controller类 |
| `@Operation` | 描述单个接口的功能 | Controller方法 |
| `@Parameter` | 描述单个参数 | 方法参数 |
| `@Schema` | 描述实体类字段 | DTO/VO字段 |
| `@ApiResponse` | 描述接口响应状态码 | Controller方法 |
| `@Hidden` | 隐藏接口，不在文档中显示 | Controller方法/类 |

### 常见示例

#### 1. 查询参数

```java
@Operation(summary = "商品列表")
@GetMapping("/list")
public Result<PageResult<ProductVO>> list(
    @Parameter(description = "分类ID", example = "1") @RequestParam(required = false) Long categoryId,
    @Parameter(description = "关键词", example = "手机") @RequestParam(required = false) String keyword,
    @Parameter(description = "页码", example = "1") @RequestParam(defaultValue = "1") Integer pageNum,
    @Parameter(description = "每页数量", example = "10") @RequestParam(defaultValue = "10") Integer pageSize
) {
    // ...
}
```

#### 2. 路径参数

```java
@Operation(summary = "获取商品详情")
@GetMapping("/{id}")
public Result<ProductDetailVO> getDetail(
    @Parameter(description = "商品ID", example = "1001", required = true) @PathVariable Long id
) {
    // ...
}
```

#### 3. 请求头

```java
@Operation(summary = "添加购物车")
@PostMapping("/add")
public Result<Void> addCart(
    @Parameter(description = "用户ID", hidden = true) @RequestHeader("X-User-Id") Long userId,
    @RequestBody @Valid CartAddDTO cartAddDTO
) {
    // ...
}
```

#### 4. 文件上传

```java
@Operation(summary = "上传商品图片")
@PostMapping("/upload")
public Result<String> uploadImage(
    @Parameter(description = "图片文件", required = true)
    @RequestParam("file") MultipartFile file
) {
    // ...
}
```

## 六、导出API文档

### 导出为JSON格式

访问：http://localhost:8081/v3/api-docs

复制内容保存为 `api-docs.json`

### 导出为YAML格式

访问：http://localhost:8081/v3/api-docs.yaml

复制内容保存为 `api-docs.yaml`

### 使用Swagger Editor

1. 访问：https://editor.swagger.io/
2. 将导出的JSON/YAML内容粘贴进去
3. 可以在线编辑、预览、导出为其他格式

### 使用Postman导入

1. 打开Postman
2. 点击"Import"
3. 选择"Link"
4. 输入：http://localhost:8081/v3/api-docs
5. 点击"Import"，所有接口自动导入Postman

## 七、高级配置

### 自定义分组

```java
@Bean
public GroupedOpenApi userApi() {
    return GroupedOpenApi.builder()
            .group("用户模块")
            .pathsToMatch("/api/user/**")
            .build();
}

@Bean
public GroupedOpenApi productApi() {
    return GroupedOpenApi.builder()
            .group("商品模块")
            .pathsToMatch("/api/product/**")
            .build();
}
```

### 配置全局请求头

```java
@Bean
public OpenAPI customOpenAPI() {
    return new OpenAPI()
            .components(new Components()
                    .addSecuritySchemes("bearer-jwt", new SecurityScheme()
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                            .in(SecurityScheme.In.HEADER)
                            .name("Authorization")))
            .addSecurityItem(new SecurityRequirement().addList("bearer-jwt"));
}
```

### 配置文件

在 `application.yml` 中配置：

```yaml
springdoc:
  api-docs:
    enabled: true
    path: /v3/api-docs
  swagger-ui:
    enabled: true
    path: /swagger-ui.html
    tags-sorter: alpha
    operations-sorter: alpha
  show-actuator: false
  default-produces-media-type: application/json
  default-consumes-media-type: application/json
```

## 八、注意事项

### 1. 生产环境安全

**⚠️ 生产环境建议关闭Swagger**

```yaml
# application-prod.yml
springdoc:
  api-docs:
    enabled: false
  swagger-ui:
    enabled: false
```

或通过环境变量控制：

```java
@Configuration
@Profile("!prod")  // 仅在非生产环境启用
public class SwaggerConfig {
    // ...
}
```

### 2. 性能优化

- Swagger只在开发和测试环境启用
- 生产环境使用Markdown或PDF格式的静态文档
- 大型项目建议按模块拆分文档

### 3. 安全配置

如果项目有安全框架（如Spring Security），需要放行Swagger路径：

```java
@Override
public void configure(WebSecurity web) throws Exception {
    web.ignoring().antMatchers(
        "/swagger-ui.html",
        "/swagger-ui/**",
        "/v3/api-docs/**"
    );
}
```

## 九、常见问题

### 1. Swagger页面打不开？

**检查清单**：
- ✅ 服务是否正常启动
- ✅ 端口是否正确
- ✅ 依赖是否正确引入
- ✅ 是否被安全框架拦截

### 2. 接口不显示？

**可能原因**：
- Controller没有加 `@RestController` 或 `@Controller`
- 方法没有加请求映射注解（`@GetMapping`等）
- 使用了 `@Hidden` 注解
- 包扫描路径不正确

### 3. 参数显示不完整？

**解决方案**：
- 在DTO类和字段上添加 `@Schema` 注解
- 使用 `example` 属性提供示例值
- 使用 `required` 属性标记必填项

### 4. 无法测试需要认证的接口？

**解决方案**：
1. 先调用登录接口获取Token
2. 点击页面右上角"Authorize"按钮
3. 输入：`Bearer <your-token>`
4. 点击"Authorize"确认

### 5. 中文乱码？

**解决方案**：

```yaml
spring:
  http:
    encoding:
      charset: UTF-8
      enabled: true
      force: true
```

## 十、对比Knife4j

| 特性 | Springdoc OpenAPI | Knife4j |
|-----|------------------|---------|
| 标准兼容性 | ✅ 完全符合OpenAPI 3.0规范 | ⚠️ 部分自定义扩展 |
| 性能 | ✅ 轻量级，启动快 | ⚠️ 功能多，稍重 |
| 维护活跃度 | ✅ Spring官方推荐，活跃维护 | ⚠️ 社区维护 |
| 学习成本 | ✅ 标准注解，易学习 | ⚠️ 需要学习额外注解 |
| UI美观度 | ⚠️ 朴素简洁 | ✅ 更美观，中文友好 |
| 功能丰富度 | ⚠️ 基础功能 | ✅ 离线文档、鉴权等 |

**建议**：
- 新项目推荐使用 **Springdoc OpenAPI**（本项目采用）
- 需要更丰富UI和功能的可以使用 Knife4j
- 追求标准化和长期维护选择 Springdoc

## 十一、参考资源

- **官方文档**: https://springdoc.org/
- **GitHub**: https://github.com/springdoc/springdoc-openapi
- **OpenAPI规范**: https://swagger.io/specification/
- **Swagger Editor**: https://editor.swagger.io/

---

**最后更新**: 2025-01-01
