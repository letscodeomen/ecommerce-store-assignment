package com.learn.ecommerce_store.repository;

import com.learn.ecommerce_store.models.Order;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderRepositoryImpl implements OrderRepository{
    private final Map<String, Order> orderMapping;
    private final Map<String, List<String>> userToOrderMapping;


    private static final Logger LOGGER = LoggerFactory.getLogger(OrderRepositoryImpl.class);

    public OrderRepositoryImpl() {
        this.orderMapping = new HashMap<>();
        this.userToOrderMapping = new HashMap<>();
    }

    public void saveOrder(String userId, Order order) {
        LOGGER.debug("Saving user Order Details: userId: {}", userId);
        orderMapping.put(order.getOrderId(), order);
        userToOrderMapping.getOrDefault(userId, new ArrayList<>()).add(order.getOrderId());
        LOGGER.debug("Added Order Details to order and userMapping");
    }

    public Order getOrder(String orderId) {
        LOGGER.debug("Get Order from OrderID");
        return orderMapping.get(orderId);
    }

    public int getOrderCounts() {
        return orderMapping.size();
    }

    public List<Order> getAllOrder() {
        return new ArrayList<>(orderMapping.values());
    }

    public double getTotalOrderAmount() {
        return orderMapping.values()
                .stream()
                .mapToDouble(Order::getTotal)
                .sum();
    }

    public int getTotalQuantity() {
        return orderMapping.values().stream()
                .flatMap(order -> order.getCartItems().stream())
                .mapToInt(item -> item.getQuantity())
                .sum();
    }


    public double getTotalOrderDiscountAmount() {
        return orderMapping.values()
                .stream()
                .mapToDouble(Order::getDiscountAmount)
                .sum();
    }
}
