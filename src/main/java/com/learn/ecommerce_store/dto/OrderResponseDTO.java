package com.learn.ecommerce_store.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderResponseDTO {
    private String orderId;
    private String message;
    private boolean isDiscount = false;
}
