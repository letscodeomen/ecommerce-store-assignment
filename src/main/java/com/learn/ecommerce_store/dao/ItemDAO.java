package com.learn.ecommerce_store.dao;

import com.learn.ecommerce_store.models.Item;

import java.util.List;
import java.util.Optional;

public interface ItemDAO {
    public List<Item> fetchAllItems(int offset, int limit);
    public Optional<Item> fetchItem(int id);
}
