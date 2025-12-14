package com.marketplace.cart;

import java.util.ArrayList;
import java.util.List;

import com.marketplace.data.Product;

public class CartManager {

    public static List<CartItem> cart = new ArrayList<>();

    public static void add(Product p, int quantity) {
        for (CartItem item : cart) {
            if (item.product.title.equals(p.title)) {
                item.quantity += quantity;
                return;
            }
        }
        cart.add(new CartItem(p, quantity));
    }

    public static void removeAt(int index) {
        if (index >= 0 && index < cart.size()) {
            cart.remove(index);
        }
    }

    public static void changeQuantity(int index, int delta) {
        if (index >= 0 && index < cart.size()) {
            CartItem item = cart.get(index);
            item.quantity += delta;
            if (item.quantity <= 0) {
                cart.remove(index);
            }
        }
    }

    public static void clear() {
        cart.clear();
    }

    public static double total() {
        double sum = 0;
        for (CartItem item : cart) {
            sum += item.getTotalPrice();
        }
        return Math.round(sum * 100.0) / 100.0;
    }
}

