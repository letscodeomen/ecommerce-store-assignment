package com.learn.ecommerce_store.dto;

import lombok.Data;

import java.util.List;

@Data
public class AddItemRequestDTO {
    private String userId;
    private Integer itemId;
}
