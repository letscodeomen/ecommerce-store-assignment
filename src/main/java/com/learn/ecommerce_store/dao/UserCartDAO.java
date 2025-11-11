package com.learn.ecommerce_store.dao;

import com.learn.ecommerce_store.models.UserCart;

public interface UserCartDAO {
    public UserCart fetchUserCart(String userId);
    public void clearUserCart(String userId);
    public void updateUserCart(String userId, UserCart userCart);
}
