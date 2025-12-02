package com.pindoumall.order.config;

import com.pindoumall.common.config.BaseSwaggerConfig;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 访问地址：http://localhost:8083/swagger-ui.html
 * 
 * @author PinDou Mall
 * @date 2025-01-01
 */
@Configuration
public class SwaggerConfig extends BaseSwaggerConfig {

    @Bean
    public OpenAPI orderOpenAPI() {
        return createOpenAPI(
                "拼豆商城 - 订单服务 API",
                "提供订单创建、查询、取消、确认收货、订单详情等功能接口",
                "v1.0.0"
        );
    }
}
