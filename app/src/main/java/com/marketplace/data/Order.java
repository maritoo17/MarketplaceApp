package com.marketplace.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Order {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String products;
    public double total;
    public long date;

    public Order(String products, double total, long date) {
        this.products = products;
        this.total = total;
        this.date = date;
    }
}
