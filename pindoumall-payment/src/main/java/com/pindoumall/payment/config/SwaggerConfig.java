package com.pindoumall.payment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 
 * 访问地址:
 * - Swagger UI: http://localhost:8084/swagger-ui.html
 * - API文档: http://localhost:8084/v3/api-docs
 * 
 * @author PinDouMall
 * @since 2025-12-03
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI paymentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("拼豆商城 - 支付服务API文档")
                        .description("提供支付宝支付、微信支付等第三方支付接口")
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
