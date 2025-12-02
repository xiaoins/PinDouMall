package com.pindoumall.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 网关服务启动类
 * 
 * @author PinDou Mall
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("   PinDou Mall Gateway 启动成功!");
        System.out.println("   端口: 8080");
        System.out.println("========================================\n");
    }
}
