package net.javaguides.rabbitmq.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routingkey.name}")
    private String key;

    private RabbitTemplate rabbitTemplate;

    private static final Logger LOGGER= LoggerFactory.getLogger(RabbitMQProducer.class);

    public RabbitMQProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate=rabbitTemplate;
    }

    public void sendMessage(String message){
        LOGGER.info(String.format("Message Sent -> %s",message));

        //rabbit template method to send message to particular queue
        //we are using convert and send method to send message to exchange and
        //exchange will route the message to particular queue by using routing key
        rabbitTemplate.convertAndSend(exchange,key,message);
    }





}
