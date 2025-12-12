package com.marketplace.cart;

import com.marketplace.data.Product;
import java.util.ArrayList;
import java.util.List;

public class CartManager {

    public static List<Product> cart = new ArrayList<>();

    // Añadir producto
    public static void add(Product p) {
        cart.add(p);
    }

    // Eliminar por objeto (opcional)
    public static void remove(Product p) {
        cart.remove(p);
    }

    // Eliminar por posición (USADO POR EL CARRITO)
    public static void removeAt(int index) {
        if (index >= 0 && index < cart.size()) {
            cart.remove(index);
        }
    }

    // Vaciar todo el carrito
    public static void clear() {
        cart.clear();
    }

    // Calcular el total del carrito
    public static double total() {
        double sum = 0;
        for (Product p : cart) {
            sum += p.price;
        }
        return sum;
    }
}
