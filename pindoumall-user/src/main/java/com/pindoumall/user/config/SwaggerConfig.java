package com.pindoumall.user.config;

import com.pindoumall.common.config.BaseSwaggerConfig;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 访问地址：http://localhost:8081/swagger-ui.html
 * API文档地址：http://localhost:8081/v3/api-docs
 * 
 * @author PinDou Mall
 * @date 2025-01-01
 */
@Configuration
public class SwaggerConfig extends BaseSwaggerConfig {

    @Bean
    public OpenAPI userOpenAPI() {
        return createOpenAPI(
                "拼豆商城 - 用户服务 API",
                "提供用户注册、登录、认证、用户信息管理、地址管理等功能接口",
                "v1.0.0"
        );
    }
}
