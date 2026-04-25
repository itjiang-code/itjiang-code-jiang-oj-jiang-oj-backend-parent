package com.itjiang.jiangojuserservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.itjiang.jiangojuserservice.mapper")
@EnableScheduling
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@ComponentScan("com.itjiang")
@ComponentScan(basePackages = {"com.itjiang"})
@EnableDiscoveryClient
public class JiangOjUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(JiangOjUserServiceApplication.class, args);
    }

}
