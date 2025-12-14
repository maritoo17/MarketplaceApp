package com.marketplace.cart;

import com.marketplace.data.Product;

public class CartItem {
    public Product product;
    public int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        double total = product.price * quantity;
        return Math.round(total * 100.0) / 100.0;
    }
}
