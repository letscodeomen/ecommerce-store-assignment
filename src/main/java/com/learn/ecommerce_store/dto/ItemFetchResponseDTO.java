package com.learn.ecommerce_store.dto;

import com.learn.ecommerce_store.models.Item;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ItemFetchResponseDTO {
    private List<Item> items;
    private int count;
    private int offset;
    private int limit;
}
