package com.learn.ecommerce_store.controller;

import com.learn.ecommerce_store.dto.AddItemRequestDTO;
import com.learn.ecommerce_store.dto.FetchUserCartResponseDTO;
import com.learn.ecommerce_store.services.UserCartService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user/cart")
@RequiredArgsConstructor
public class UserCartController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserCartController.class);
    private final UserCartService userCartService;

    @GetMapping("/{userId}")
    public ResponseEntity<FetchUserCartResponseDTO> fetchUserCartDetails(@PathVariable("userId") String userId) {
        LOGGER.info("Fetch User Cart Details UserId: {}", userId);
        FetchUserCartResponseDTO fetchUserCartResponseDTO = userCartService.fetchUserCart(userId);
        return ResponseEntity.ok().body(fetchUserCartResponseDTO);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> clearUserCartDetails(@PathVariable("userId") String userId) {
        LOGGER.info("Clear User Cart Details UserId: {}", userId);
        userCartService.clearUserCart(userId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addItemToUserCart(@RequestBody AddItemRequestDTO addItemRequestDTO) {
        LOGGER.info("Adding item to userId: {}", addItemRequestDTO.getUserId());
        Integer itemId = userCartService.addItemToCart(addItemRequestDTO.getUserId(), addItemRequestDTO.getItemId());
        return ResponseEntity.ok(Map.of("message", "Item Added Successfully", "id", itemId));
    }
}
