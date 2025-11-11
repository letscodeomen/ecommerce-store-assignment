package com.learn.ecommerce_store.repository;

import java.util.List;

public interface CouponRepository {
    public void saveCoupon(String name);
    public String getCoupon();
    public boolean applyCoupon(String name);
    public List<String> listCoupon();
}
