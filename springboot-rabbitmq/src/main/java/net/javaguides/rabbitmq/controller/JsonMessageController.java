package net.javaguides.rabbitmq.controller;

import net.javaguides.rabbitmq.dto.UserDTO;
import net.javaguides.rabbitmq.publisher.RabbitMQJsonProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class JsonMessageController {

    private RabbitMQJsonProducer jsonProducer;

    public JsonMessageController(RabbitMQJsonProducer jsonProducer){
        this.jsonProducer=jsonProducer;
    }
    @PostMapping
    public ResponseEntity<String> sendJsonMessage(@RequestBody UserDTO userDTO){
        jsonProducer.sendJsonMessage(userDTO);
        return ResponseEntity.ok("Json Message sent to RabbitMq Json Producer...");
    }

}
