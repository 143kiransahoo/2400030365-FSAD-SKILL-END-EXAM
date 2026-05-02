package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository repo;

    public Order addOrder(Order o) {
        return repo.save(o);
    }

    public List<Order> getOrders() {
        return repo.findAll();
    }
}
