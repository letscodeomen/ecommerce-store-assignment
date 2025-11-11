package com.learn.ecommerce_store.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CartItemDTO {
    private int itemId;
    private String name;
    private double cost;
    private int quantity;
}
