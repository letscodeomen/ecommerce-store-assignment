package com.learn.ecommerce_store.dao;

import com.learn.ecommerce_store.models.Order;

public interface OrderDAO {
    public void saveOrder(String userId, Order order);
    public Order getOrder(String orderId);
    public int getOrderCounts();
    public double getTotalOrderAmount();
}
