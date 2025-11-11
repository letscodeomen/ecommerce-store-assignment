package com.learn.ecommerce_store.services;

import com.learn.ecommerce_store.dao.ItemDAO;
import com.learn.ecommerce_store.dto.ItemFetchResponseDTO;
import com.learn.ecommerce_store.exception.InvalidUserInputException;
import com.learn.ecommerce_store.models.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    private ItemDAO itemRepositoryDAO;
    private static final Logger LOGGER = LoggerFactory.getLogger(ItemService.class);

    public ItemService(ItemDAO itemRepositoryDAO) {
        this.itemRepositoryDAO = itemRepositoryDAO;
    }

    public ItemFetchResponseDTO fetchItems(Optional<Integer> offset, Optional<Integer> limit) {

        int off = offset.orElse(0);
        int lim = limit.orElse(10);
        LOGGER.debug("Fetching Items from Store:: Offset: {}, Limit: {}", off, lim);

        if(off < 0 || lim <= 0) {
            LOGGER.info("Invalid Offset or Limit Value");
            throw new InvalidUserInputException("Invalid Offset or Limit Value");
        }

        List<Item> itemsFetchResult = this.itemRepositoryDAO.fetchAllItems(off, lim);

        return ItemFetchResponseDTO.builder()
                .items(itemsFetchResult)
                .count(itemsFetchResult.size())
                .limit(lim)
                .offset(off)
                .build();
    }
}
