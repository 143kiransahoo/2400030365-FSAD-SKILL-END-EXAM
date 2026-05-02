package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class OrderController {
    @Autowired
    private OrderService service;

    @PostMapping("/addorder")
    public Order addOrder(@RequestBody Order o) {
        return service.addOrder(o);
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return service.getOrders();
    }
}
