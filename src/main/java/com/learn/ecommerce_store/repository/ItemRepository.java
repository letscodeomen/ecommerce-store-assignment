package com.learn.ecommerce_store.repository;

import java.util.List;
import java.util.Optional;

import com.learn.ecommerce_store.models.Item;

public interface ItemRepository {
    public List<Item> fetchAllItems(int limit, int offset);
    public Item fetchItem(int id);
}
