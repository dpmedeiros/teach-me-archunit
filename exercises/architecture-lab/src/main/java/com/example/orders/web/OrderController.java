package com.example.orders.web;

import com.example.orders.domain.Order;
import com.example.orders.service.OrderService;

public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    public Order findById(String id) {
        return orderService.findById(id);
    }
}
