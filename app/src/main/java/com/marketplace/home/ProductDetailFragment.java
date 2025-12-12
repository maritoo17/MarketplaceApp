package com.marketplace.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.marketplace.cart.CartManager;
import com.marketplace.data.Product;
import com.marketplace.databinding.FragmentProductDetailBinding;

public class ProductDetailFragment extends Fragment {

    private FragmentProductDetailBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentProductDetailBinding.inflate(inflater, container, false);

        // Recoger argumentos
        Bundle args = getArguments();
        String title = "";
        double price = 0.0;

        if (args != null) {
            title = args.getString("product_title", "");
            price = args.getDouble("product_price", 0.0);
        }

        // Mostrar datos
        binding.productTitle.setText(title);
        binding.productPrice.setText(price + " €");

        // Guardar valores finales
        String finalTitle = title;
        double finalPrice = price;

        // 👉 CORRECTO: este es el botón REAL de tu XML
        binding.btnAddToCart.setOnClickListener(v -> {

            Product p = new Product(finalTitle, finalPrice, "");
            CartManager.add(p);

            Toast.makeText(getContext(), "Producto añadido al carrito", Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }
}
