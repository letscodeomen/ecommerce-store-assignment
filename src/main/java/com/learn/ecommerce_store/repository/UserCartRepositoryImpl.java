package com.learn.ecommerce_store.repository;

import com.learn.ecommerce_store.models.UserCart;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserCartRepositoryImpl implements UserCartRepository{
    private static final Logger LOGGER = LoggerFactory.getLogger(UserCartRepositoryImpl.class);
    private final Map<String, UserCart> carts;

    public UserCartRepositoryImpl() {
        this.carts = new HashMap<>();
    }

    public Optional<UserCart> fetchUserCart(String userId) {
        LOGGER.debug("Fetching UserCart Details for UserId: {}", userId);
        return Optional.ofNullable(carts.get(userId));
    }

    public boolean updateUserCart(String userId, UserCart cart) {
        LOGGER.debug("Updating user cart details");
        try {
            carts.put(userId, cart);
        } catch (Exception e) {
            LOGGER.error("Error while Updating user cart details");
            return false;
        }
        return true;
    }

    public void clearUserCart(String userId) {
        LOGGER.debug("Clearing UserCart Details for UserId: {}", userId);
        carts.remove(userId);
    }
}
