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

        products.add(new Product(
                "Portátil Lenovo IdeaPad 15",
                549.99,
                "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Ratón inalámbrico Logitech M185",
                14.99,
                "https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Teclado mecánico RGB Mars Gaming",
                39.95,
                "https://images.unsplash.com/photo-1618384887929-16ec33fab9ef?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Monitor Samsung 24'' Full HD",
                129.90,
                "https://images.unsplash.com/photo-1587825140708-dfaf72ae4b04"
        ));

        products.add(new Product(
                "Altavoces Logitech Z200",
                29.99,
                "https://images.unsplash.com/photo-1585386959984-a4155224a1ad?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Auriculares Bluetooth Sony WH-CH510",
                39.0,
                "https://images.unsplash.com/photo-1519677100203-a0e668c92439?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Smartphone Xiaomi Redmi Note 12",
                199.99,
                "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Cargador USB-C 25W Samsung",
                19.99,
                "https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Funda para móvil iPhone 12",
                12.99,
                "https://images.unsplash.com/photo-1603899122634-f086ca5f5d8e?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Cámara deportiva GoPro HERO 9",
                289.0,
                "https://images.unsplash.com/photo-1508898578281-774ac4893c0c?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Smartwatch Amazfit Bip U Pro",
                49.99,
                "https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Memoria USB 64GB Kingston",
                8.99,
                "https://images.unsplash.com/photo-1618331835717-801e976710b2?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Disco SSD 500GB Crucial",
                39.99,
                "https://images.unsplash.com/photo-1587202372775-e229f172b9d3?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Tarjeta microSD 128GB SanDisk",
                17.90,
                "https://images.unsplash.com/photo-1603791440384-56cd371ee9a7?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Televisor LG 43'' 4K Ultra HD",
                349.0,
                "https://images.unsplash.com/photo-1593359677879-a4bb92f829d1?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Tablet Samsung Galaxy Tab A8",
                189.0,
                "https://images.unsplash.com/photo-1542751110-97427bbecf20?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Cámara Canon EOS 2000D",
                459.0,
                "https://images.unsplash.com/photo-1519183071298-a2962eadcdb2?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Impresora HP DeskJet 2720e",
                54.99,
                "https://images.unsplash.com/photo-1587825140708-dfaf72ae4b04?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Cascos gaming HyperX Cloud II",
                79.99,
                "https://images.unsplash.com/photo-1599669454699-248893623440?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Silla gaming Drift DR75",
                139.0,
                "https://images.unsplash.com/photo-1598300056393-4aac492f4344?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Colchón viscoelástico 135x190",
                179.99,
                "https://images.unsplash.com/photo-1582582621959-48d27397dc69?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Zapatos deportivos Nike Air Max",
                119.99,
                "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Camiseta deportiva Adidas",
                24.99,
                "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Pantalón vaquero Levi’s 511",
                69.99,
                "https://images.unsplash.com/photo-1514996937319-344454492b37?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Chaqueta impermeable Columbia",
                89.99,
                "https://images.unsplash.com/photo-1520975916090-3105956dac38?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Perfume Invictus Paco Rabanne 100ml",
                64.50,
                "https://images.unsplash.com/photo-1594035910387-fea47794261f?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Crema hidratante Nivea Soft 200ml",
                4.99,
                "https://images.unsplash.com/photo-1585232351009-aa87416fca90?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Gafas de sol Ray-Ban Aviator",
                119.0,
                "https://images.unsplash.com/photo-1511499767150-a48a237f0083?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Mochila antirrobo para portátil",
                29.95,
                "https://images.unsplash.com/photo-1514474959185-1472d4f3f58d?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Freidora de aire Xiaomi 3.5L",
                79.99,
                "https://images.unsplash.com/photo-1622483852841-3a3c9b7b3d8e?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Robot aspirador Roomba 692",
                179.0,
                "https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Cafetera Dolce Gusto Mini Me",
                49.99,
                "https://images.unsplash.com/photo-1509042239860-f550ce710b93?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Plancha de pelo Remington",
                32.99,
                "https://images.unsplash.com/photo-1599940824399-b87987ceb72a?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Secador profesional Babyliss",
                38.0,
                "https://images.unsplash.com/photo-1617897903246-719242758050?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Lámpara LED de escritorio",
                14.99,
                "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Juego de sábanas 150x200 cm",
                22.99,
                "https://images.unsplash.com/photo-1582582621959-48d27397dc69?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Colonia para mujer Nina Ricci 80ml",
                49.0,
                "https://images.unsplash.com/photo-1615634260167-c8cdede054de?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Reloj analógico Casio Classic",
                19.99,
                "https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=800&q=80"
        ));

        products.add(new Product(
                "Batería portátil 20,000 mAh",
                24.99,
                "https://images.unsplash.com/photo-1583863788434-e58a36330cf0?auto=format&fit=crop&w=800&q=80"
        ));


        productsShown.clear();
        productsShown.addAll(products);
        adapter.notifyDataSetChanged();
    }
}
