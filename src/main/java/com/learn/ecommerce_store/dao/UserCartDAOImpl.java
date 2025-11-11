package com.learn.ecommerce_store.dao;

import com.learn.ecommerce_store.models.UserCart;
import com.learn.ecommerce_store.repository.UserCartRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCartDAOImpl implements UserCartDAO {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserCartDAOImpl.class);

    private final UserCartRepository userCartRepository;

    public UserCart fetchUserCart(String userId) {
        LOGGER.debug("Fetching User Cart Details for UserId: {}", userId);
        return userCartRepository.fetchUserCart(userId).orElse(new UserCart(userId));
    }

    public void clearUserCart(String userId) {
        LOGGER.debug("Removing all items from Cart Details for UserId: {}", userId);
        userCartRepository.clearUserCart(userId);
        LOGGER.debug("User Cart Cleared! UserId: {}", userId);
    }

    public void updateUserCart(String userId, UserCart userCart) {
        LOGGER.debug("Updating User Cart Details for UserId: {}", userId);
        userCartRepository.updateUserCart(userId, userCart);
    }
}
