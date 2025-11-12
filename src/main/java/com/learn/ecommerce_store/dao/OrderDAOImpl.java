package com.learn.ecommerce_store.dao;

import com.learn.ecommerce_store.models.Order;
import com.learn.ecommerce_store.repository.OrderRepository;
import com.learn.ecommerce_store.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDAOImpl implements OrderDAO {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderDAOImpl.class);

    private final OrderRepository orderRepository;

    public void saveOrder(String userId, Order order) {
        LOGGER.debug("Saving Order Details for userId: {}", userId);
        orderRepository.saveOrder(userId, order);
    }

    public Order getOrder(String orderId) {
        LOGGER.debug("Get Order from OrderID");
        return orderRepository.getOrder(orderId);
    }

    public int getOrderCounts() {
        LOGGER.debug("Get Total OrderCounts");
        return orderRepository.getOrderCounts();
    }

    public double getTotalOrderAmount() {
        LOGGER.debug("Get Total Order Amount");
        return orderRepository.getTotalOrderAmount();
    }

    public double getTotalOrderDiscountAmount() {
        LOGGER.debug("Get Total Order Discount Amount");
        return orderRepository.getTotalOrderDiscountAmount();
    }

    public int getTotalQuantity() {
        LOGGER.debug("Get Total Order Item Quantity");
        return orderRepository.getTotalQuantity();
    }

    public List<Order> getAllOrder() {
        return orderRepository.getAllOrder();
    }
}
