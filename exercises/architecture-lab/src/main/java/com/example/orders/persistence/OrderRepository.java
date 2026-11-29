package com.example.orders.persistence;

import com.example.orders.domain.Order;

public interface OrderRepository {
    Order findById(String id);
}
