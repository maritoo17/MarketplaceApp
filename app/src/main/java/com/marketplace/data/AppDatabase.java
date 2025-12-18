package com.marketplace.data;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Product.class, Order.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract ProductDao productDao();
    public abstract OrderDao orderDao();
}
