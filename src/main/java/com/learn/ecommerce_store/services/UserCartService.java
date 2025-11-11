package com.learn.ecommerce_store.services;

import com.learn.ecommerce_store.dao.ItemDAO;
import com.learn.ecommerce_store.dao.UserCartDAO;
import com.learn.ecommerce_store.dto.CartItemDTO;
import com.learn.ecommerce_store.dto.FetchUserCartResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Item;
import com.learn.ecommerce_store.models.UserCart;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class UserCartService {
    private final UserCartDAO userCartDAO;
    private final ItemDAO itemDAO;

    private static final Logger LOGGER = LoggerFactory.getLogger(UserCartService.class);

    public FetchUserCartResponseDTO fetchUserCart (String userId) {
        LOGGER.info("Fetching UserCart from UserId: {}", userId);

        if(!(userId.length() == 4)) {
            throw new InvalidUserInputException("Invalid UserId");
        }

        UserCart userCart = this.userCartDAO.fetchUserCart(userId);

        List<CartItemDTO> cartItems = userCart.getCart().entrySet().stream()
                .map(entry -> CartItemDTO.builder()
                        .cost(entry.getKey().getCost())
                        .name(entry.getKey().getName())
                        .itemId(entry.getKey().getItemId())
                        .quantity(entry.getValue())
                        .build())
                .toList();

        LOGGER.info("Fetched Items from Cart for UserID: {}", userId);
        return FetchUserCartResponseDTO.builder()
                .items(cartItems)
                .userId(userId)
                .itemsCount(cartItems.size())
                .build();
    }

    public void clearUserCart(String userId) {
        if(userId.length() != 4) {
            throw new InvalidUserInputException("Invalid UserId");
        }
        LOGGER.info("Clearing User Cart for UserId: {}", userId);
        userCartDAO.clearUserCart(userId);
    }

    public Integer addItemToCart(String userId, Integer itemId) {
        LOGGER.debug("Adding Item {} to UserId Cart: {}", itemId, userId);
        if(userId.length() != 4) {
            throw new InvalidUserInputException("Invalid UserId");
        }
        if(itemId < 1) {
            throw new InvalidUserInputException("Invalid Item Id");
        }

        Optional<Item> item =  itemDAO.fetchItem(itemId);
        if(item.isEmpty()) throw new InvalidUserInputException("Invalid Item Id");
        Item addItem = item.get();

        UserCart userCart = userCartDAO.fetchUserCart(userId);
        userCart.getCart().put(addItem, userCart.getCart().getOrDefault(addItem, 0) + 1);

        userCartDAO.updateUserCart(userId, userCart);

        return addItem.getItemId();
    }
}
