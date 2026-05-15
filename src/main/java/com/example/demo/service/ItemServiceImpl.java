package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.ShoppingItem;
import com.example.demo.persistence.repository.doma.AllQuery;

@Service
public class ItemServiceImpl {

    private final AllQuery repository;

    public ItemServiceImpl(AllQuery repository) {
        this.repository = repository;
    }

    // =============================
    // 🔹 GET ALL
    // =============================
    public List<ShoppingItem> getAll() {
        return repository.selectAll();
    }

    // =============================
    // 🔹 SEARCH
    // =============================
    public List<ShoppingItem> search(String storeName,
                                     boolean onlyUnpurchased) {

        List<ShoppingItem> list;

        // store検索
        if (storeName != null
                && !storeName.isEmpty()) {

            list = repository.selectByStoreName(storeName);

        } else {

            list = repository.selectAll();
        }

        // 未購入のみ
        if (onlyUnpurchased) {

            list = list.stream()
                    .filter(item ->
                            !Boolean.TRUE.equals(
                                    item.getPurchased()))
                    .toList();
        }

        return list;
    }

    // =============================
    // 🔹 STORE LIST
    // =============================
    public List<String> getAllStoreNames() {

        return repository.selectAll()
                .stream()
                .map(ShoppingItem::getStoreName)
                .distinct()
                .toList();
    }

    // =============================
    // 🔹 SAVE
    // =============================
    public void save(ShoppingItem item) {

        // 新規登録時
        item.setPurchasedQuantity(0);

        item.setPurchased(false);

        repository.insert(item);
    }
    
    // =============================
    // 🔹 UPDATE 購入個数
    // =============================
    public void updateQuantity(Integer id,
                               Integer quantity) {

        // 購入個数 更新
        repository.updateQuantity(id,
                quantity);

        // 最新データ取得
        ShoppingItem item =
                repository.selectById(id);

        // 必要個数 <= 購入個数
        boolean purchased =
                item.getTitle()
                <= item.getPurchasedQuantity();

        // 購入済み 自動更新
        repository.updatePurchased(id,
                purchased);
    }
}