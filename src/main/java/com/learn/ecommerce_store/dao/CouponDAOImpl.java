package com.learn.ecommerce_store.dao;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.learn.ecommerce_store.repository.CouponRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CouponDAOImpl implements CouponDAO{
    private static final Logger LOGGER = LoggerFactory.getLogger(CouponDAOImpl.class);

    private final CouponRepository couponRepository;

    public String saveCoupon(String name) {
        couponRepository.saveCoupon(name);
        return name;
    }

    public String getCoupon() {
        return couponRepository.getCoupon();
    }

    public boolean applyCoupon(String name) {
        return couponRepository.applyCoupon(name);
    }

    public List<String> listCoupon() {
        return couponRepository.listCoupon();
    }
}
