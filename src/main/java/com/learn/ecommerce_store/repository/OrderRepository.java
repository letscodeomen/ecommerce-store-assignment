package com.learn.ecommerce_store.repository;

import com.learn.ecommerce_store.models.Order;

import java.util.List;

public interface OrderRepository {
    public void saveOrder(String userId, Order order);
    public Order getOrder(String orderId);
    public int getOrderCounts();
    public double getTotalOrderAmount();
    public double getTotalOrderDiscountAmount();
    public int getTotalQuantity();
    public List<Order> getAllOrder();
}
