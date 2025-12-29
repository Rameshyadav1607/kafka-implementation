package com.sriram.orderservice.controller;

import com.sriram.domainservice.domain.Order;
import com.sriram.domainservice.domain.OrderEvent;
import com.sriram.orderservice.kafka.OrderProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    @Autowired
    private OrderProducer orderProducer;
    @PostMapping
    public String placeOrder(@RequestBody  Order order){
        order.setOrderId(UUID.randomUUID().toString());

        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setStatus("Pending");
        orderEvent.setMessage("order status is pending state");
        orderEvent.setOrder(order);
        orderProducer.sendMessage(orderEvent);
        return  "order placed successfully";
    }
}
