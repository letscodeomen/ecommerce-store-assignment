package com.learn.ecommerce_store.repository;

import com.learn.ecommerce_store.models.Order;

public interface OrderRepository {
    public void saveOrder(String userId, Order order);
    public Order getOrder(String orderId);
    public int getOrderCounts();
    public double getTotalOrderAmount();
}
