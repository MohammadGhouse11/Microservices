package net.javaguides.orderservice.controller;

import net.javaguides.orderservice.dto.OrderDTO;
import net.javaguides.orderservice.dto.OrderEventDTO;
import net.javaguides.orderservice.publisher.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v1")
public class OrderController {

    private OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer){
        this.orderProducer=orderProducer;
    }
    @PostMapping(value = "/orders")
    public String placeOrder(@RequestBody OrderDTO orderDTO){
      orderDTO.setOrderId(UUID.randomUUID().toString());
        OrderEventDTO orderEventDTO = new OrderEventDTO();
        orderEventDTO.setStatus("Pending");
        orderEventDTO.setMessage("Order is in Pending State");
        orderEventDTO.setOrderDTO(orderDTO);
        orderProducer.sendMessage(orderEventDTO);
        return "Order Request sent to RabbitMQ...Order Producer";
    }
}
