package com.learn.ecommerce_store.dao;

import java.util.List;

public interface CouponDAO {
    public String saveCoupon(String name);
    public String getCoupon();
    public boolean applyCoupon(String name);
    public List<String> listCoupon();
}
