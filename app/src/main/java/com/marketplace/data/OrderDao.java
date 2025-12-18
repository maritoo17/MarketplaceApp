package com.marketplace.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface OrderDao {

    @Query("SELECT * FROM `Order` WHERE userId = :userId ORDER BY date DESC")
    List<Order> getOrdersByUser(String userId);

    @Insert
    void insertOrder(Order order);
}

