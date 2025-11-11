package com.learn.ecommerce_store.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FetchUserCartResponseDTO {
    private String userId;
    private List<CartItemDTO> items;
    private int itemsCount;
}