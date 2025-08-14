package net.javaguides.rabbitmq.publisher;

import net.javaguides.rabbitmq.dto.UserDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQJsonProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQJsonProducer.class);
    //In order to pass Json Message to Queue we need Exchange and Routing Key

    @Value("${rabbitmq.json_exchange.name}")
    private String exchange;

    @Value("${rabbitmq.json_routing_key.name}")
    private String key;

    //In order to pass the Json message from Exchange using Routing key to queue we need Rabbit Template
    //So Inject Rabbit Template

    private RabbitTemplate rabbitTemplate;

    public RabbitMQJsonProducer(RabbitTemplate rabbitTemplate){
        this.rabbitTemplate=rabbitTemplate;
    }

    //Sends a message (user in JSON format) to a RabbitMQ exchange using the RabbitTemplate
    //The message(user) will be routed to the appropriate queue based on the exchange and routing key.
    public void sendJsonMessage(UserDTO user){
      LOGGER.info(String.format("Json Message Sent to queue using exchange and routing key -> %s",user.toString()));
      rabbitTemplate.convertAndSend(exchange,key,user);
    }



}

