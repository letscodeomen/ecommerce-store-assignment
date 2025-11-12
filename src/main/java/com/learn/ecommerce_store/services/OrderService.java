package com.learn.ecommerce_store.services;

import com.learn.ecommerce_store.dao.OrderDAO;
import com.learn.ecommerce_store.dao.UserCartDAO;
import com.learn.ecommerce_store.dto.CartItemDTO;
import com.learn.ecommerce_store.dto.FetchStoreAnalyticsDTO;
import com.learn.ecommerce_store.dto.OrderResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Order;
import com.learn.ecommerce_store.models.UserCart;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrderService.class);

    private final OrderDAO orderDAO;
    private final UserCartDAO userCartDAO;
    private final CouponService couponService;

    private int orderId = 1;

    public OrderResponseDTO checkout(String userId, String coupon) {
        if(userId == null || userId.length() != 4) throw new InvalidUserInputException("Invalid UserId");
        boolean isApplied = couponService.applyCoupon(coupon);

        UserCart userCart = userCartDAO.fetchUserCart(userId);
        if(userCart.getCart().isEmpty()) {
            LOGGER.info("User Cart is empty");
            return OrderResponseDTO.builder()
                    .orderId(null)
                    .message("User Cart is Empty")
                    .build();
        }

        List<CartItemDTO> cartItems = userCart.getCart()
                .entrySet()
                .stream()
                .map(e -> CartItemDTO.builder()
                        .cost(e.getKey().getCost())
                        .name(e.getKey().getName())
                        .itemId(e.getKey().getItemId())
                        .quantity(e.getValue())
                        .build())
                .toList();

        double cartTotal = cartItems.stream()
                .mapToDouble(e -> e.getCost() * e.getQuantity())
                .sum();

        double discountAmount = 0.0;
        if(isApplied) {
            discountAmount = cartTotal * 0.10;
            cartTotal -= discountAmount;
        }

        Order order = Order.builder()
                .total(cartTotal)
                .userId(userId)
                .orderId("order-"+ orderId)
                .cartItems(cartItems)
                .coupon(isApplied ? coupon : null)
                .isCoupon(isApplied)
                .discountAmount(discountAmount)
                .build();
        orderId+=1;
        orderDAO.saveOrder(userId, order);
        couponService.generateCoupon();

        userCartDAO.clearUserCart(userId);
        return OrderResponseDTO.builder()
                .orderId(order.getOrderId())
                .message("Order Placed")
                .isDiscount(isApplied)
                .build();
    }

    public Order getOrder(String orderId) {
        return orderDAO.getOrder(orderId);
    }

    public FetchStoreAnalyticsDTO storeAnalytics() {
        double discountAmount = orderDAO.getTotalOrderDiscountAmount();
        double totalAmount = orderDAO.getTotalOrderAmount();
        int totalQuantity = orderDAO.getTotalQuantity();
        List<String> coupons = couponService.getAllCoupon().getCoupons();

        return FetchStoreAnalyticsDTO.builder()
                .itemsQuantity(totalQuantity)
                .totalAmount(totalAmount)
                .discountAmount(discountAmount)
                .coupons(coupons)
                .build();
    }
}
