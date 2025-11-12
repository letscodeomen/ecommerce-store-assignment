package com.learn.ecommerce_store.services;

import com.learn.ecommerce_store.dao.CouponDAO;
import com.learn.ecommerce_store.dao.OrderDAO;
import com.learn.ecommerce_store.dto.CouponResponseDTO;
import com.learn.ecommerce_store.dto.FetchAllCouponResponseDTO;
import com.learn.ecommerce_store.repository.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CouponServiceTest {

    @Mock
    OrderDAO orderDAO;

    @Mock
    CouponDAO couponDAO;

    @InjectMocks
    CouponService couponService;

    @Test
    void testGenerateCoupon_Success() {
        Mockito.when(orderDAO.getOrderCounts()).thenReturn(2);

        String coupon = couponService.generateCoupon();

        assertNotNull(coupon);
        assertEquals("Coupon-1", coupon);
    }

    @Test
    void testGenerateCoupon_Fail() {
        Mockito.when(orderDAO.getOrderCounts()).thenReturn(1);

        String coupon = couponService.generateCoupon();

        assertNull(coupon);
    }


    @Test
    void testGetAllCoupon_Success() {
        Mockito.when(couponDAO.listCoupon()).thenReturn(List.of("Coupon-1", "Coupon-2"));

        FetchAllCouponResponseDTO fetchAllCouponResponseDTO = couponService.getAllCoupon();

        assertNotNull(fetchAllCouponResponseDTO);
        assertNotNull(fetchAllCouponResponseDTO.getCoupons());
        assertEquals(2, fetchAllCouponResponseDTO.getCoupons().size());
    }

    @Test
    void testGetAllCoupon_Fail() {
        Mockito.when(couponDAO.listCoupon()).thenReturn(List.of());

        FetchAllCouponResponseDTO fetchAllCouponResponseDTO = couponService.getAllCoupon();

        assertNotNull(fetchAllCouponResponseDTO);
        assertNotNull(fetchAllCouponResponseDTO.getCoupons());
        assertEquals(0, fetchAllCouponResponseDTO.getCoupons().size());
    }


    @Test
    void testGetCouponCode_Success() {
        Mockito.when(couponDAO.getCoupon()).thenReturn("Coupon-2");

        CouponResponseDTO couponResponseDTO = couponService.getCouponCode();

        assertNotNull(couponResponseDTO);
        assertNotNull(couponResponseDTO.getCouponCode());
        assertEquals("Coupon-2", couponResponseDTO.getCouponCode());
    }

    @Test
    void testGetCouponCode_Fail() {
        Mockito.when(couponDAO.getCoupon()).thenReturn(null);

        CouponResponseDTO couponResponseDTO = couponService.getCouponCode();

        assertNotNull(couponResponseDTO);
        assertNull(couponResponseDTO.getCouponCode());
    }


}
