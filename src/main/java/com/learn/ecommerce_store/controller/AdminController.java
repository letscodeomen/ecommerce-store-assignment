package com.learn.ecommerce_store.controller;

import com.learn.ecommerce_store.dto.FetchStoreAnalyticsDTO;
import com.learn.ecommerce_store.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/analytics")
@RequiredArgsConstructor
public class AdminController {
    private final OrderService orderService;

    @GetMapping("")
    public ResponseEntity<FetchStoreAnalyticsDTO> getStoreAnalytics() {
        FetchStoreAnalyticsDTO fetchStoreAnalyticsDTO = orderService.storeAnalytics();

        return ResponseEntity.ok(fetchStoreAnalyticsDTO);
    }

}
