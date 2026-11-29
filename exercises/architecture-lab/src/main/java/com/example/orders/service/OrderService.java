package com.example.orders.service;

import com.example.orders.domain.Order;
import com.example.orders.persistence.OrderRepository;

public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order findById(String id) {
        return orderRepository.findById(id);
    }
}
