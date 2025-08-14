package net.javaguides.orderservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.order.queue}")
    private String orderQueue;

    @Value("${rabbitmq.order.exchange}")
    private String orderExchange;

    @Value("${rabbitmq.order.routing.key}")
    private String key;

    @Value("${rabbitmq.email.queue}")
    private String emailQueue;

    @Value("${rabbitmq.email.routing.key}")
    private String emailRoutingKey;

    //Spring Bean for Queue -order queue
    @Bean
    public Queue orderQueue(){
        return new Queue(orderQueue);
    }

    //Spring Bean for Exchange
    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(orderExchange);
    }

    //Spring for Binding b/w exchange and queue using routing key
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(orderQueue())
                .to(exchange())
                .with(key);
    }

    //Spring Bean for Email Queue
    @Bean
    public Queue emailQueue(){
        return new Queue(emailQueue);
    }

    //Spring Bean for Email Routing Key
    @Bean
    public Binding emailBinding(){
        return BindingBuilder
                .bind(emailQueue())
                .to(exchange())
                .with(emailRoutingKey);
    }


    //Spring Bean for Message Convertor
    @Bean
    public MessageConverter converter(){
        return new Jackson2JsonMessageConverter();
    }

    //Spring Bean for Rabbit Template
    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter());
        return  rabbitTemplate;
    }
}
