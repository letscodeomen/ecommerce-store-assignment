package com.learn.ecommerce_store.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CouponResponseDTO {
    private String couponCode;
    private String message;
}
