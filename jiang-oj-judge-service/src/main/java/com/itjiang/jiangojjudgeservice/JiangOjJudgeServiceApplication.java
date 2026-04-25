package com.itjiang.jiangojjudgeservice;

import com.itjiang.jiangojjudgeservice.rabbitmq.MqInitMain;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@ComponentScan("com.itjiang")
@EnableFeignClients(basePackages = "com.itjiang.jiangojserviceclient")
public class JiangOjJudgeServiceApplication {
    public static void main(String[] args) {
        //初始化消息队列
        MqInitMain.doInit();
        SpringApplication.run(JiangOjJudgeServiceApplication.class, args);
    }
}
