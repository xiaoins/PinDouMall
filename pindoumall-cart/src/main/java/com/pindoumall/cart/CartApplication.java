package com.pindoumall.cart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {"com.pindoumall.cart", "com.pindoumall.common"})
@EnableDiscoveryClient
public class CartApplication {
    public static void main(String[] args) {
        SpringApplication.run(CartApplication.class, args);
        System.out.println("\n=== PinDou Mall Cart Service 启动成功! 端口:8088 ===\n");
    }
}
