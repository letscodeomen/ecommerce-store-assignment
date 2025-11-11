package com.learn.ecommerce_store.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CouponRepositoryImpl implements CouponRepository{
    private static final Logger LOGGER = LoggerFactory.getLogger(CouponRepositoryImpl.class);

    Map<String, Boolean> map = new LinkedHashMap<>();
    String coupon = null;

    public void saveCoupon(String name) {
        LOGGER.debug("Coupon saved successfully: {}", name);
        map.put(name, false);
        coupon = name;
    }

    public String getCoupon() {
        LOGGER.debug("Coupon Fetch");
        if(coupon == null || !map.containsKey(coupon) || map.get(coupon)) return null;
        else return coupon;
    }

    public boolean applyCoupon(String name) {
        if(coupon == null || map.get(coupon)) return false;
        else {
            coupon = null;
            map.put(name, true);
            return true;
        }
    }

    public List<String> listCoupon() {
        return new ArrayList<>(map.keySet());
    }
}
