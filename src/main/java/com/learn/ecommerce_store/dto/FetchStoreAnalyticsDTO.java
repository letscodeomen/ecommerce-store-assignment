package com.learn.ecommerce_store.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class FetchStoreAnalyticsDTO {
    private double discountAmount;
    private double totalAmount;
    private int itemsQuantity;
    private List<String> coupons;
}
