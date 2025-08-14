package net.javaguides.rabbitmq.config;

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
    @Value("${rabbitmq.queue.name}")
    private String queue;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routingkey.name}")
    private String key;

    @Value("${rabbitmq.json_queue.name}")
    private String jsonQueue;

    @Value("${rabbitmq.json_exchange.name}")
    private String jsonExchange;

    @Value("${rabbitmq.json_routing_key.name}")
    private String jsonRoutingKey;

    //Spring bean for RabbitMQ Queue to store Messages
    @Bean
    public Queue queue(){
        return new Queue(queue);
    }

    //Spring bean for RabbitMQ Exchange
    @Bean
    public TopicExchange exchange(){
        return new TopicExchange(exchange);
    }

    //Spring bean for RabbitMQ Binding to bind Exchange and Queue with Routing Key
    @Bean
    public Binding binding(){
        return BindingBuilder
                .bind(queue())
                .to(exchange())
                .with(key);
    }

    //Spring Bean for RabbitMq Queue to store Json Messages
    @Bean
    public Queue jsonQueue(){
        return new Queue(jsonQueue);
    }

    //Spring Bean for RabbitMq Json Exchange
    @Bean
    public TopicExchange jsonExchange(){
        return new TopicExchange(jsonExchange);
    }

    //Spring Bean for RabbitMq to Bind Json Queue and Json Exchange
    @Bean
    public Binding jsonBinding(){
        return BindingBuilder
                .bind(jsonQueue())
                .to(jsonExchange())
                .with(jsonRoutingKey);
    }

    //Rabbit Template Creation To Support Sending Json Messages
    //MessageConvertor to serialise and deserialise
    @Bean
    public MessageConverter messageConverter(){
        return  new Jackson2JsonMessageConverter();
    }

    //Amqp is a template and Rabbit Template is a class
    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
