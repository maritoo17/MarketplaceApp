package com.marketplace.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface OrderDao {

    @Query("SELECT * FROM `Order` ORDER BY date DESC")
    List<Order> getOrders();

    @Insert
    void insertOrder(Order order);
}
