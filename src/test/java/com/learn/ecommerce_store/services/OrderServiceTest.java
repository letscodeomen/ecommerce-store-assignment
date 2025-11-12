package com.learn.ecommerce_store.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.learn.ecommerce_store.dao.OrderDAO;
import com.learn.ecommerce_store.dao.UserCartDAO;
import com.learn.ecommerce_store.dto.FetchAllCouponResponseDTO;
import com.learn.ecommerce_store.dto.FetchStoreAnalyticsDTO;
import com.learn.ecommerce_store.dto.OrderResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Item;
import com.learn.ecommerce_store.models.Order;
import com.learn.ecommerce_store.models.UserCart;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    OrderDAO orderDAO;

    @Mock
    UserCartDAO userCartDAO;

    @Mock
    CouponService couponService;

    @InjectMocks
    OrderService orderService;

    @Test
    public void testCheckout_EmptyCart() {
        UserCart userCart = new UserCart("1234");
        Mockito.when(couponService.applyCoupon(null)).thenReturn(false);
        Mockito.when(userCartDAO.fetchUserCart("1234")).thenReturn(userCart);

        OrderResponseDTO response = orderService.checkout("1234", null);

        assertNotNull(response);
        assertNull(response.getOrderId());
        assertEquals("User Cart is Empty", response.getMessage());
    }

    @Test
    public void testCheckout_Success() {
        UserCart userCart = new UserCart("1234");
        Item item = new Item(1, "Test Item", 10.0, "Description");
        Map<Item, Integer> cart = new HashMap<>();
        cart.put(item, 2);
        userCart.setCart(cart);

        Mockito.when(couponService.applyCoupon(null)).thenReturn(false);
        Mockito.when(userCartDAO.fetchUserCart("1234")).thenReturn(userCart);

        OrderResponseDTO response = orderService.checkout("1234", null);

        assertNotNull(response);
        assertEquals("order-1", response.getOrderId());
        assertEquals("Order Placed", response.getMessage());
    }

    @Test
    public void testCheckout_WithCoupon_Success() {
        UserCart userCart = new UserCart("1234");
        Item item = new Item(1, "Test Item", 100.0, "Description");
        Map<Item, Integer> cart = new HashMap<>();
        cart.put(item, 1);
        userCart.setCart(cart);

        Mockito.when(couponService.applyCoupon("COUPON10")).thenReturn(true);
        Mockito.when(userCartDAO.fetchUserCart("1234")).thenReturn(userCart);

        OrderResponseDTO response = orderService.checkout("1234", "COUPON10");

        assertNotNull(response);
        assertEquals("order-1", response.getOrderId());
        assertTrue(response.isDiscount());
    }

    @Test
    public void testCheckout_Fail_InvalidUserId() {
        assertThrows(InvalidUserInputException.class, () -> {
            orderService.checkout("12", null);
        });
    }

    @Test
    public void testGetOrder_Success() {
        Order order = Order.builder()
                .orderId("order-1")
                .userId("1234")
                .total(100.0)
                .build();

        Mockito.when(orderDAO.getOrder("order-1")).thenReturn(order);

        Order result = orderService.getOrder("order-1");

        assertNotNull(result);
        assertEquals("order-1", result.getOrderId());
    }

    @Test
    public void testStoreAnalytics_Success() {
        Mockito.when(orderDAO.getTotalOrderDiscountAmount()).thenReturn(50.0);
        Mockito.when(orderDAO.getTotalOrderAmount()).thenReturn(500.0);
        Mockito.when(orderDAO.getTotalQuantity()).thenReturn(25);
        Mockito.when(couponService.getAllCoupon()).thenReturn(
            new FetchAllCouponResponseDTO(List.of("Coupon-1", "Coupon-2"))
        );

        FetchStoreAnalyticsDTO analytics = orderService.storeAnalytics();

        assertNotNull(analytics);
        assertEquals(50.0, analytics.getDiscountAmount());
        assertEquals(500.0, analytics.getTotalAmount());
        assertEquals(25, analytics.getItemsQuantity());
        assertEquals(2, analytics.getCoupons().size());
    }
}
