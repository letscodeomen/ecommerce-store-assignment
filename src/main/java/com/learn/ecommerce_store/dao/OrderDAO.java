package com.learn.ecommerce_store.dao;

import com.learn.ecommerce_store.models.Order;

import java.util.List;

public interface OrderDAO {
    public void saveOrder(String userId, Order order);
    public Order getOrder(String orderId);
    public int getOrderCounts();
    public double getTotalOrderAmount();
    public double getTotalOrderDiscountAmount();
    public int getTotalQuantity();
    public List<Order> getAllOrder();
}
