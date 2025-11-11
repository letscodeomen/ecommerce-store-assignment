package com.learn.ecommerce_store.controller;


import com.learn.ecommerce_store.dto.CouponResponseDTO;
import com.learn.ecommerce_store.dto.FetchAllCouponResponseDTO;
import com.learn.ecommerce_store.services.CouponService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user/coupon")
@RequiredArgsConstructor
public class CouponController {
    private static final Logger LOGGER = LoggerFactory.getLogger(CouponController.class);

    private final CouponService couponService;

    @GetMapping("")
    public ResponseEntity<CouponResponseDTO> fetchActiveCoupon() {
        CouponResponseDTO couponResponseDTO = couponService.getCouponCode();
        return ResponseEntity.ok().body(couponResponseDTO);
    }

    @GetMapping("/all")
    public ResponseEntity<FetchAllCouponResponseDTO> fetchAllCoupon() {
        FetchAllCouponResponseDTO fetchAllCouponResponseDTO = couponService.getAllCoupon();
        return ResponseEntity.ok().body(fetchAllCouponResponseDTO);
    }
}
