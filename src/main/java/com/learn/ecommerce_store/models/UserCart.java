package com.learn.ecommerce_store.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserCart {
    private String userId;
    private Map<Item, Integer> cart;

    public UserCart(String userId){
        this.userId = userId;
        this.cart = new HashMap<>();
    }
}
