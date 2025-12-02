package com.pindoumall.promotion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI promotionOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("拼豆商城 - 营销服务API文档")
                        .description("提供拼团、优惠券、秒杀等营销活动接口")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("PinDouMall Team")
                                .email("support@pindoumall.com")
                                .url("https://www.pindoumall.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
