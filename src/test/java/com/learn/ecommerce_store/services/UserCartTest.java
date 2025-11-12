package com.learn.ecommerce_store.services;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.learn.ecommerce_store.dao.ItemDAO;
import com.learn.ecommerce_store.dao.UserCartDAO;
import com.learn.ecommerce_store.dto.FetchUserCartResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Item;
import com.learn.ecommerce_store.models.UserCart;

@ExtendWith(MockitoExtension.class)
public class UserCartTest {

    @Mock
    UserCartDAO userCartDAO;
    
    @Mock
    ItemDAO itemDAO;

    @InjectMocks
    UserCartService userCartService;

    @Test
    public void testFetchUserCart_Success() {
        UserCart userCart = new UserCart("1234");
        Mockito.when(userCartDAO.fetchUserCart(Mockito.anyString())).thenReturn(userCart);

        FetchUserCartResponseDTO response = userCartService.fetchUserCart("1234");

        assertNotNull(response);
        assertEquals(0, response.getItems().size());
    }

    @Test
    public void testFetchUserCart_Fail() {
        assertThrows(InvalidUserInputException.class, () -> {
            userCartService.fetchUserCart("12");
        });
    }

    @Test
    public void testClearUserCart_Success() {
        Mockito.doNothing().when(userCartDAO).clearUserCart(Mockito.anyString());

        userCartService.clearUserCart("1234");

        Mockito.verify(userCartDAO, Mockito.times(1)).clearUserCart("1234");
    }

    @Test
    public void testClearUserCart_Fail() {
        assertThrows(InvalidUserInputException.class, () -> {
            userCartService.clearUserCart("123");
        });
    }

    @Test
    public void testAddItemToCart_Success() {
        Item item = new Item(1, "Test Item", 10.0, "Description");
        UserCart userCart = new UserCart("1234");
        
        Mockito.when(itemDAO.fetchItem(1)).thenReturn(Optional.of(item));
        Mockito.when(userCartDAO.fetchUserCart("1234")).thenReturn(userCart);

        Integer itemId = userCartService.addItemToCart("1234", 1);

        assertNotNull(itemId);
        assertEquals(1, itemId);
    }

    @Test
    public void testAddItemToCart_Fail_InvalidUserId() {
        assertThrows(InvalidUserInputException.class, () -> {
            userCartService.addItemToCart("12", 1);
        });
    }

    @Test
    public void testAddItemToCart_Fail_InvalidItemId() {
        assertThrows(InvalidUserInputException.class, () -> {
            userCartService.addItemToCart("1234", 0);
        });
    }

    @Test
    public void testAddItemToCart_Fail_ItemNotFound() {
        Mockito.when(itemDAO.fetchItem(999)).thenReturn(Optional.empty());

        assertThrows(InvalidUserInputException.class, () -> {
            userCartService.addItemToCart("1234", 999);
        });
    }
}
