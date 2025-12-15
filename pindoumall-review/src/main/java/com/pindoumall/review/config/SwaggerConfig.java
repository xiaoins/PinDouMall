package com.pindoumall.review.config;

import com.pindoumall.common.config.BaseSwaggerConfig;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return BaseSwaggerConfig.createOpenAPI("评价服务API", "拼豆商城评价服务接口文档", "1.0.0");
    }
}
