package com.learn.ecommerce_store.repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.learn.ecommerce_store.models.Item;

@Service
public class ItemRepositoryImpl implements ItemRepository {
    private static final Logger LOGGER = LoggerFactory.getLogger(ItemRepositoryImpl.class);

    private final Map<Integer,Item> items;

    public ItemRepositoryImpl() {
        this.items = new LinkedHashMap<Integer, Item>() {{
            put(1, new Item(1, "Item 1", 10.00, "This is first Item1"));
            put(2, new Item(2, "Item 2", 12.50, "This is Item2"));
            put(3, new Item(3, "Item 3", 8.99, "This is Item3"));
            put(4, new Item(4, "Item 4", 15.75, "This is Item4"));
            put(5, new Item(5, "Item 5", 9.40, "This is Item5"));
            put(6, new Item(6, "Item 6", 11.20, "This is Item6"));
            put(7, new Item(7, "Item 7", 14.30, "This is Item7"));
            put(8, new Item(8, "Item 8", 19.99, "This is Item8"));
            put(9, new Item(9, "Item 9", 7.80, "This is Item9"));
            put(10, new Item(10, "Item 10", 13.45, "This is Item10"));
            put(11, new Item(11, "Item 11", 10.99, "This is Item11"));
            put(12, new Item(12, "Item 12", 16.50, "This is Item12"));
            put(13, new Item(13, "Item 13", 9.75, "This is Item13"));
            put(14, new Item(14, "Item 14", 18.25, "This is Item14"));
            put(15, new Item(15, "Item 15", 20.00, "This is Item15"));
            put(16, new Item(16, "Item 16", 22.30, "This is Item16"));
            put(17, new Item(17, "Item 17", 5.60, "This is Item17"));
            put(18, new Item(18, "Item 18", 6.99, "This is Item18"));
            put(19, new Item(19, "Item 19", 8.25, "This is Item19"));
            put(20, new Item(20, "Item 20", 12.00, "This is Item20"));
        }};

    }

    public Item fetchItem(int id) {
        LOGGER.debug("Fetching Item: {} from store", id);
        return items.get(id);
    }

    public List<Item> fetchAllItems(int offset, int limit) {
        LOGGER.debug("Fetching All Items in store with offset:{}, limit:{}", offset, limit);
        return items.values().stream()
                .skip(offset)
                .limit(limit)
                .collect(Collectors.toList());
    }
}
