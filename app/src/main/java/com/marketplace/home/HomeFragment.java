package com.marketplace.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.marketplace.data.Product;
import com.marketplace.databinding.FragmentHomeBinding;
import com.marketplace.R;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private ProductAdapter adapter;
    private List<Product> products = new ArrayList<>();
    private List<Product> productsShown = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater, container, false);

        adapter = new ProductAdapter(
                productsShown,
                product -> {

                    Bundle args = new Bundle();
                    args.putString("product_title", product.title);
                    args.putDouble("product_price", product.price);

                    Navigation.findNavController(binding.getRoot())
                            .navigate(R.id.action_homeFragment_to_productDetailFragment, args);

                },
                false,
                null
        );

        binding.recyclerProducts.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        binding.recyclerProducts.setAdapter(adapter);

        binding.btnCart.setOnClickListener(v ->
                Navigation.findNavController(binding.getRoot())
                        .navigate(R.id.action_homeFragment_to_cartFragment)
        );

        binding.btnProfile.setOnClickListener(v ->
                Navigation.findNavController(binding.getRoot())
                        .navigate(R.id.action_homeFragment_to_profileFragment)
        );


        loadProducts();
        return binding.getRoot();
    }

    private void loadProducts() {

        products.clear();

        products.add(new Product("Portátil Lenovo IdeaPad 15", 549.99, ""));
        products.add(new Product("Ratón inalámbrico Logitech M185", 14.99, ""));
        products.add(new Product("Teclado mecánico RGB Mars Gaming", 39.95, ""));
        products.add(new Product("Monitor Samsung 24'' Full HD", 129.90, ""));
        products.add(new Product("Altavoces Logitech Z200", 29.99, ""));
        products.add(new Product("Auriculares Bluetooth Sony WH-CH510", 39.0, ""));
        products.add(new Product("Smartphone Xiaomi Redmi Note 12", 199.99, ""));
        products.add(new Product("Cargador USB-C 25W Samsung", 19.99, ""));
        products.add(new Product("Funda para móvil iPhone 12", 12.99, ""));
        products.add(new Product("Cámara deportiva GoPro HERO 9", 289.0, ""));
        products.add(new Product("Smartwatch Amazfit Bip U Pro", 49.99, ""));
        products.add(new Product("Memoria USB 64GB Kingston", 8.99, ""));
        products.add(new Product("Disco SSD 500GB Crucial", 39.99, ""));
        products.add(new Product("Tarjeta microSD 128GB SanDisk", 17.90, ""));
        products.add(new Product("Televisor LG 43'' 4K Ultra HD", 349.0, ""));
        products.add(new Product("Tablet Samsung Galaxy Tab A8", 189.0, ""));
        products.add(new Product("Cámara Canon EOS 2000D", 459.0, ""));
        products.add(new Product("Impresora HP DeskJet 2720e", 54.99, ""));
        products.add(new Product("Cascos gaming HyperX Cloud II", 79.99, ""));
        products.add(new Product("Silla gaming Drift DR75", 139.0, ""));
        products.add(new Product("Colchón viscoelástico 135x190", 179.99, ""));
        products.add(new Product("Zapatos deportivos Nike Air Max", 119.99, ""));
        products.add(new Product("Camiseta deportiva Adidas", 24.99, ""));
        products.add(new Product("Pantalón vaquero Levi’s 511", 69.99, ""));
        products.add(new Product("Chaqueta impermeable Columbia", 89.99, ""));
        products.add(new Product("Perfume Invictus Paco Rabanne 100ml", 64.50, ""));
        products.add(new Product("Crema hidratante Nivea Soft 200ml", 4.99, ""));
        products.add(new Product("Gafas de sol Ray-Ban Aviator", 119.0, ""));
        products.add(new Product("Mochila antirrobo para portátil", 29.95, ""));
        products.add(new Product("Freidora de aire Xiaomi 3.5L", 79.99, ""));
        products.add(new Product("Robot aspirador Roomba 692", 179.0, ""));
        products.add(new Product("Cafetera Dolce Gusto Mini Me", 49.99, ""));
        products.add(new Product("Plancha de pelo Remington", 32.99, ""));
        products.add(new Product("Secador profesional Babyliss", 38.0, ""));
        products.add(new Product("Lámpara LED de escritorio", 14.99, ""));
        products.add(new Product("Juego de sábanas 150x200 cm", 22.99, ""));
        products.add(new Product("Colonia para mujer Nina Ricci 80ml", 49.0, ""));
        products.add(new Product("Reloj analógico Casio Classic", 19.99, ""));
        products.add(new Product("Batería portátil 20,000 mAh", 24.99, ""));

        productsShown.clear();
        productsShown.addAll(products);
        adapter.notifyDataSetChanged();
    }
}
