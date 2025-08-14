package net.javaguides.emailservice.consumer;

import net.javaguides.emailservice.dto.OrderEventDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private static final Logger LOGGER= LoggerFactory.getLogger(OrderConsumer.class);

    @RabbitListener(queues = {"${rabbitmq.email.queue}"})
    public  void consumeOrder(OrderEventDTO orderEventDTO){
        LOGGER.info(String.format("Order Event Recieved in Email Service from Email Queue -> %s",orderEventDTO.toString()));
        //send email related to respective orders
    }

}
