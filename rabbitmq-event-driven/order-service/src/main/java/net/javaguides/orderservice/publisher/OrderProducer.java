package net.javaguides.orderservice.publisher;

import net.javaguides.orderservice.dto.OrderEventDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private static final Logger LOGGER= LoggerFactory.getLogger(OrderProducer.class);

    @Value("${rabbitmq.order.exchange}")
    private String exchange;

    @Value("${rabbitmq.order.routing.key}")
    private String key;

    @Value("${rabbitmq.email.routing.key}")
    private String emailRoutingKey;

    private RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate=rabbitTemplate;
    }

    public void sendMessage(OrderEventDTO orderEventDTO){
        LOGGER.info(String.format("Order Event sent to Order Queue From Producer -> %s",orderEventDTO.toString()));
        //Sending an event to order queue using exchange and key
        rabbitTemplate.convertAndSend(exchange,key,orderEventDTO);
        //Sending an event to email queue using exchange and key
        LOGGER.info(String.format("Order Event sent to Email Queue From Producer -> %s",orderEventDTO.toString()));
        rabbitTemplate.convertAndSend(exchange,emailRoutingKey,orderEventDTO);
    }
}
