package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.ShoppingItem;
import com.example.demo.service.ItemServiceImpl;

@Controller
public class ItemController {

    private final ItemServiceImpl service;

    public ItemController(ItemServiceImpl service) {
        this.service = service;
    }

    // 初期表示 → KHÔNG load data
    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("items", null);

        model.addAttribute("itemForm", new ShoppingItem());

        model.addAttribute("storeList",
                service.getAllStoreNames());

        return "index";
    }

    // 登録
    @PostMapping("/add")
    public String add(@ModelAttribute ShoppingItem item,
                      Model model) {

        // 新規登録時
        // 購入個数 = 0
        item.setPurchasedQuantity(0);

        // 購入済み = false
        item.setPurchased(false);

        service.save(item);

        // list表示
        model.addAttribute("items",
                service.getAll());

        // form reset
        model.addAttribute("itemForm",
                new ShoppingItem());

        // dropdown
        model.addAttribute("storeList",
                service.getAllStoreNames());

        return "index";
    }

    // 検索
    @PostMapping("/search")
    public String search(
            @RequestParam(required = false)
            String storeName,

            @RequestParam(required = false)
            Boolean onlyUnpurchased,

            Model model) {

        boolean onlyNotPurchased =
                Boolean.TRUE.equals(onlyUnpurchased);

        var result =
                service.search(storeName,
                        onlyNotPurchased);

        model.addAttribute("items", result);

        model.addAttribute("itemForm",
                new ShoppingItem());

        model.addAttribute("storeList",
                service.getAllStoreNames());
        
        model.addAttribute("selectedStore",
                storeName);
        
        model.addAttribute("onlyUnpurchased",
                onlyNotPurchased);

        return "index";
    }

	
    // 購入個数更新   
    @PostMapping("/updateQuantity")
    public String updateQuantity(

            @RequestParam Integer id,

            @RequestParam Integer quantity,

            @RequestParam(required = false)
            String storeName,

            Model model) {

        service.updateQuantity(id,
                quantity);

        var result =
                service.search(storeName,
                        false);

        model.addAttribute("items",
                result);

        model.addAttribute("itemForm",
                new ShoppingItem());

        model.addAttribute("storeList",
                service.getAllStoreNames());

        model.addAttribute("selectedStore",
                storeName);

        return "index";
    }
}