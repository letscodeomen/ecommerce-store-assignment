package com.learn.ecommerce_store.models;

import com.learn.ecommerce_store.dto.CartItemDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class Order {
    private String orderId;
    private String userId;
    private List<CartItemDTO> cartItems;
    private double total;

    private double discountAmount = 0.0;
    private boolean isCoupon = false;
    private String coupon = null;
}
