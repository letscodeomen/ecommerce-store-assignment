package com.learn.ecommerce_store.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Item {
    private int itemId;
    private String name;
    private double cost;
    private String description;
}
