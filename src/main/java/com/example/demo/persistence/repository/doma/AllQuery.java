package com.example.demo.persistence.repository.doma;

import java.util.List;

import org.seasar.doma.Dao;
import org.seasar.doma.Insert;
import org.seasar.doma.Select;
import org.seasar.doma.Update;
import org.seasar.doma.boot.ConfigAutowireable;

import com.example.demo.entity.ShoppingItem;

@Dao
@ConfigAutowireable
public interface AllQuery {

    // =============================
    // 🔹 GET ALL
    // =============================
    @Select
    List<ShoppingItem> selectAll();

    // =============================
    // 🔹 FIND BY ID
    // =============================
    @Select
    ShoppingItem selectById(Integer id);

    // =============================
    // 🔹 INSERT
    // =============================
    @Insert(sqlFile = true)
    int insert(ShoppingItem item);

    // =============================
    // 🔹 UPDATE CHECKBOX
    // =============================
	
	  @Update(sqlFile = true) int updatePurchased(Integer id, Boolean purchased);
	 

    // =============================
    // 🔹 SEARCH STORE
    // =============================
    @Select
    List<ShoppingItem> selectByStoreName(
            String storeName);

    // =============================
    // 🔹 UPDATE 購入個数
    // =============================
    @Update(sqlFile = true)
    int updateQuantity(Integer id,
                       Integer quantity);

}