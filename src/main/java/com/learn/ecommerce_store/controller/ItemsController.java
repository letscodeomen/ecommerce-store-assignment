package com.learn.ecommerce_store.controller;


import com.learn.ecommerce_store.dto.ItemFetchResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Item;
import com.learn.ecommerce_store.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
@Validated
public class ItemsController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ItemsController.class);

    private final ItemService itemService;

    @GetMapping("/fetch")
    public ResponseEntity<ItemFetchResponseDTO> fetchItems(@RequestParam Optional<Integer> offset, @RequestParam Optional<Integer> limit) {
        LOGGER.info("Fetching Store Items");
        ItemFetchResponseDTO itemFetchResponseDTO = this.itemService.fetchItems(offset, limit);
        return ResponseEntity.ok(itemFetchResponseDTO);
    }
}
