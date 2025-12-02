package com.pindoumall.product.config;

import com.pindoumall.common.config.BaseSwaggerConfig;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 访问地址：http://localhost:8082/swagger-ui.html
 * 
 * @author PinDou Mall
 * @date 2025-01-01
 */
@Configuration
public class SwaggerConfig extends BaseSwaggerConfig {

    @Bean
    public OpenAPI productOpenAPI() {
        return createOpenAPI(
                "拼豆商城 - 商品服务 API",
                "提供商品分类、品牌管理、商品SPU/SKU管理、商品搜索等功能接口",
                "v1.0.0"
        );
    }
}
