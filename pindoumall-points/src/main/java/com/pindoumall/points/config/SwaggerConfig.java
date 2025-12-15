package com.pindoumall.points.config;

import com.pindoumall.common.config.BaseSwaggerConfig;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置
 *
 * @author PinDou Mall
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return BaseSwaggerConfig.createOpenAPI(
                "积分服务API",
                "拼豆商城积分服务接口文档",
                "1.0.0"
        );
    }
}
