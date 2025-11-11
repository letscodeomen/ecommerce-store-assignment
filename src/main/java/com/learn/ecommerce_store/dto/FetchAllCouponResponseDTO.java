package com.learn.ecommerce_store.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class FetchAllCouponResponseDTO {
    private List<String> coupons;
}
