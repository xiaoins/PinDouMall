package com.pindoumall.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 用户服务启动类
 * 
 * @author PinDou Mall
 */
@SpringBootApplication(scanBasePackages = {"com.pindoumall.user", "com.pindoumall.common"})
@EnableDiscoveryClient
@MapperScan("com.pindoumall.user.mapper")
public class UserApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("   PinDou Mall User Service 启动成功!");
        System.out.println("   端口: 8081");
        System.out.println("   Knife4j文档: http://localhost:8081/doc.html");
        System.out.println("========================================\n");
    }
}
