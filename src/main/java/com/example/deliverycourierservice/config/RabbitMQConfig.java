package com.example.deliverycourierservice.config;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String ORDER_ASSIGNED_COURIER_QUEUE  = "order.assigned.courier.queue";
    public static final String ORDER_DELIVERED_COURIER_QUEUE = "order.delivered.courier.queue";

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(RabbitTemplate rabbitTemplate) {
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
