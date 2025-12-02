package com.pindoumall.cart.config;

import com.pindoumall.common.config.BaseSwaggerConfig;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 访问地址：http://localhost:8088/swagger-ui.html
 * 
 * @author PinDou Mall
 * @date 2025-01-01
 */
@Configuration
public class SwaggerConfig extends BaseSwaggerConfig {

    @Bean
    public OpenAPI cartOpenAPI() {
        return createOpenAPI(
                "拼豆商城 - 购物车服务 API",
                "提供购物车添加、删除、修改、查询、清空等功能接口",
                "v1.0.0"
        );
    }
}
