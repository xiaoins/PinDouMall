package com.pindoumall.common.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

/**
 * Swagger配置基类
 * 各微服务继承此类并配置具体信息
 * 
 * @author PinDou Mall
 * @date 2025-01-01
 */
public abstract class BaseSwaggerConfig {

    /**
     * 创建OpenAPI对象
     * 
     * @param title 服务标题
     * @param description 服务描述
     * @param version 版本号
     * @return OpenAPI对象
     */
    protected OpenAPI createOpenAPI(String title, String description, String version) {
        return new OpenAPI()
                .info(new Info()
                        .title(title)
                        .description(description)
                        .version(version)
                        .contact(new Contact()
                                .name("PinDou Mall Team")
                                .email("support@pindoumall.com")
                                .url("https://github.com/pindoumall"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .externalDocs(new ExternalDocumentation()
                        .description("拼豆商城完整API文档")
                        .url("https://github.com/pindoumall/docs"));
    }
}
