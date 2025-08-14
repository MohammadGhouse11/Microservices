package net.javaguides.stockservice.consumer;

import net.javaguides.stockservice.dto.OrderEventDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    private static final Logger LOGGER= LoggerFactory.getLogger(OrderConsumer.class);

    @RabbitListener(queues = {"${rabbitmq.order.queue}"})
    public void consumeOrder(OrderEventDTO orderEventDTO){
        LOGGER.info(String.format("Order Event Recieved From Order Queue in Stock Consumer -> %s",orderEventDTO.toString()));
        //save Order event data in database
    }

}
