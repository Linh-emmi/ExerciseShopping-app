package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.ShoppingItem;

public interface ItemService {
    List<ShoppingItem> getAll();
    void save(ShoppingItem item);
    List<ShoppingItem> search(String storeName, boolean onlyUnpurchased);   
}


