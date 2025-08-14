package net.javaguides.stockservice.config;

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
    //we have created a queue,exchange and binding in order service
    //In stock service we don't have to do it again
    //Stock service is going to read OrderEvent in JSON Format so we need Message convertor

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
