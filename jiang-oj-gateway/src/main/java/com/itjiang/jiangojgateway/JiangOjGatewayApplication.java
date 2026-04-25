package com.itjiang.jiangojgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * package com.itjiang.jiangojgateway
 *
 * @author 江小康
 * date 2026/4/25 13:28
 * description
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableDiscoveryClient
public class JiangOjGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(JiangOjGatewayApplication.class, args);
    }
}
