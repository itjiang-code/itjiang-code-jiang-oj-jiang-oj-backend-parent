package com.itjiang.jiangojquestionservice.rabbit;

import jakarta.annotation.Resource;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Configuration;

/**
 * package com.itjiang.jiangojquestionservice.rabbit
 *
 * @author 江小康
 * date 2026/4/25 9:57
 * description
 */
@Configuration
public class MyMessageProduct {

    @Resource
    private RabbitTemplate rabbitTemplate;

    public void sendMessage(String exchange, String routingKey, Object message) {
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }
}
