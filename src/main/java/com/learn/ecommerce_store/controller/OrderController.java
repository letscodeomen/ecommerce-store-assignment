package com.learn.ecommerce_store.controller;

import com.learn.ecommerce_store.dto.CheckoutRequestDTO;
import com.learn.ecommerce_store.dto.OrderResponseDTO;
import com.learn.ecommerce_store.models.Order;
import com.learn.ecommerce_store.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/order")
@RequiredArgsConstructor
public class OrderController {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;

    @PostMapping("/checkout/{userId}")
    public ResponseEntity<OrderResponseDTO> checkoutUserCart(@PathVariable("userId") String userId, @RequestBody CheckoutRequestDTO checkoutRequestDTO)  {
        LOGGER.info("Checking out UserId: {} User Cart", userId);
        OrderResponseDTO orderResponseDTO = orderService.checkout(userId, checkoutRequestDTO.getCoupon());
        return ResponseEntity.ok(orderResponseDTO);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderDetails(@PathVariable("orderId") String orderId) {
        LOGGER.info("Fetching Order for orderId: {}", orderId);
        Order orderResponseDTO = orderService.getOrder(orderId);
        return ResponseEntity.ok(orderResponseDTO);
    }

}
