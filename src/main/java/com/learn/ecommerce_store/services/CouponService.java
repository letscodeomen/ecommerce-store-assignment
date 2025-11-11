package com.learn.ecommerce_store.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.learn.ecommerce_store.dao.CouponDAO;
import com.learn.ecommerce_store.dao.OrderDAO;
import com.learn.ecommerce_store.dto.CouponResponseDTO;
import com.learn.ecommerce_store.dto.FetchAllCouponResponseDTO;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class CouponService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CouponService.class);

    private final OrderDAO orderDAO;
    private final CouponDAO couponDAO;

    private final int nthOrderCount = 2;
    private int coupounCount = 1;

    public String generateCoupon() {
        LOGGER.debug("Generating Coupon for Order Count: {}", orderDAO.getOrderCounts());
        if(orderDAO.getOrderCounts() % nthOrderCount == 0) {
            LOGGER.debug("Generating Coupon: {}", coupounCount);
            String coupon = "Coupon-"+ coupounCount;
            couponDAO.saveCoupon(coupon);
            coupounCount += 1;
            LOGGER.debug("Coupon Generated: {}", coupon);
            return coupon;
        }
        return null;
    }

    public boolean applyCoupon(String name) {
        LOGGER.debug("Applying Coupon: {}", name);
        return couponDAO.applyCoupon(name);
    }

    public FetchAllCouponResponseDTO getAllCoupon() {
        LOGGER.debug("Fetching All Coupons");
        return new FetchAllCouponResponseDTO(couponDAO.listCoupon());
    }

    public CouponResponseDTO getCouponCode() {
        LOGGER.debug("Fetching Coupon Code");
        String coupon = couponDAO.getCoupon();
        LOGGER.debug("Coupon Code: {}", coupon);
        return CouponResponseDTO.builder()
                .couponCode(couponDAO.getCoupon())
                .message(coupon == null ? "No Coupon Found" : "Coupon Found")
                .build();
    }

}
