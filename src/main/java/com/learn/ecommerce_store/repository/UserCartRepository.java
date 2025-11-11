package com.learn.ecommerce_store.repository;

import com.learn.ecommerce_store.models.UserCart;

import java.util.Optional;

public interface UserCartRepository {
    public Optional<UserCart> fetchUserCart(String userId);
    public boolean updateUserCart(String userId, UserCart cart);
    public void clearUserCart(String userId);
}
