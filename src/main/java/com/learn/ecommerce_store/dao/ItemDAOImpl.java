package com.learn.ecommerce_store.dao;

import java.util.List;
import java.util.Optional;

import com.learn.ecommerce_store.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.learn.ecommerce_store.models.Item;

@Service
@RequiredArgsConstructor
public class ItemDAOImpl implements ItemDAO {
    private static final Logger LOGGER = LoggerFactory.getLogger(ItemDAOImpl.class);

    private final ItemRepository itemRepository;

    public List<Item> fetchAllItems(int offset, int limit) {
        LOGGER.debug("Fetching All Items in store with offset:{}, limit:{}", offset, limit);
        List<Item> fetchedItems = itemRepository.fetchAllItems(offset, limit);
        if(fetchedItems.isEmpty()) {
            LOGGER.info("No Items Fetched from store");
        }
        return fetchedItems;
    }

    public Optional<Item> fetchItem(int id) {
        LOGGER.debug("Fetch Item :{} from store", id);
        return Optional.ofNullable(itemRepository.fetchItem(id));
    }
}
