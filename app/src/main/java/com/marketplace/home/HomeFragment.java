package com.marketplace.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.marketplace.R;
import com.marketplace.data.Product;
import com.marketplace.databinding.FragmentHomeBinding;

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

        // =====================
        // ADAPTER
        // =====================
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

        // =====================
        // BUSCADOR 🔍
        // =====================
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return false;
            }
        });

        // =====================
        // BOTONES
        // =====================
        binding.btnCart.setOnClickListener(v ->
                Navigation.findNavController(binding.getRoot())
                        .navigate(R.id.action_homeFragment_to_cartFragment)
        );

        binding.btnProfile.setOnClickListener(v ->
                Navigation.findNavController(binding.getRoot())
                        .navigate(R.id.action_homeFragment_to_profileFragment)
        );

        // =====================
        // CARGA DE PRODUCTOS
        // =====================
        loadProducts();

        return binding.getRoot();
    }

    // =====================
    // DATOS
    // =====================

    private void loadProducts() {

        products.clear();

        products.add(new Product(
                "Portátil Lenovo IdeaPad 15",
                549.99,
                "https://img.pccomponentes.com/articles/1086/10864240/1519-lenovo-ideapad-slim-3-15irh8-intel-core-i5-13420h-16gb-512gb-ssd-156-comprar.jpg"
        ));

        products.add(new Product(
                "Ratón inalámbrico Logitech M185",
                14.99,
                "https://img.pccomponentes.com/articles/5/52510/1188-logitech-wireless-mouse-m185-gris-comprar.jpg"
        ));

        products.add(new Product(
                "Teclado mecánico RGB Mars Gaming",
                39.95,
                "https://img.pccomponentes.com/articles/1085/10857815/1748-mars-gaming-mkminipro-teclado-mecanico-60-rgb-hot-swap-switch-marron-espanol-negro.jpg"
        ));

        products.add(new Product(
                "Monitor Samsung 24'' Full HD",
                129.90,
                "https://img.pccomponentes.com/articles/1085/10856495/1209-samsung-s24d302gau-24-led-ips-fullhd-100hz-9d4f4460-a40e-4854-ad45-002ec93fc8ca.jpg"
        ));

        products.add(new Product(
                "Altavoces Logitech Z200",
                29.99,
                "https://img.pccomponentes.com/articles/6/60857/logitech-z150-multimedia-speakers.jpg"
        ));

        products.add(new Product(
                "Auriculares Bluetooth Sony WH-CH510",
                39.0,
                "https://img.pccomponentes.com/articles/1066/10668558/1995-sony-wh-ch520-auriculares-bluetooth-negros.jpg"
        ));

        products.add(new Product(
                "Smartphone Xiaomi Redmi Note 12",
                199.99,
                "https://img.pccomponentes.com/articles/1068/10680038/1532-xiaomi-redmi-note-12-4-128gb-azul-libre.jpg"
        ));

        products.add(new Product(
                "Cargador USB-C 25W Samsung",
                19.99,
                "https://img.pccomponentes.com/articles/38/384983/199-samsung-cargador-usb-c-25w-negro.jpg"
        ));

        products.add(new Product(
                "Funda para móvil iPhone 12",
                12.99,
                "https://thumb.pccomponentes.com/w-530-530/articles/32/328681/1823-uag-outback-funda-negra-para-iphone-12-pro-max.jpg"
        ));

        products.add(new Product(
                "Cámara deportiva GoPro HERO 9",
                289.0,
                "https://img.pccomponentes.com/articles/1093/10938632/148-camara-digital-compacta-gopro-chdhf-131-eu-12-mp-2x-zoom-digital-sensor-cmos-4k-ultra-hd-wifi-gps-estabilizador-0ef0baa5-c93a-4ab2-ada2-5dcf561fe3ee.jpg"
        ));

        products.add(new Product(
                "Smartwatch Amazfit Bip U Pro",
                49.99,
                "https://img.pccomponentes.com/articles/1087/10874524/1793-amazfit-bip-6-reloj-smartwatch-197-2000-nits-mapas-offline-140-deportes-negro-85e0e99e-b484-46d7-b017-0a3d649746c4.jpg"
        ));

        products.add(new Product(
                "Memoria USB 64GB Kingston",
                8.99,
                "https://img.pccomponentes.com/articles/32/324399/1766-kingston-data-traveler-exodia-64gb-usb-32.jpg"
        ));

        products.add(new Product(
                "Disco SSD 500GB Crucial",
                39.99,
                "https://img.pccomponentes.com/articles/1096/10965757/1245-disco-duro-crucial-bx500-ct240bx500ssd1t-240-gb-ssd-25-540-mb-s-seguridad-aes.jpg"
        ));

        products.add(new Product(
                "Tarjeta microSD 128GB SanDisk",
                17.90,
                "https://img.pccomponentes.com/articles/1063/10633088/143-sandisk-ultra-microsdxc-128gb-uhs-i-a1-clase-10-con-adaptador.jpg"
        ));

        products.add(new Product(
                "Televisor LG 43'' 4K Ultra HD",
                349.0,
                "https://img.pccomponentes.com/articles/1095/10955998/1398-lg-led-43ua7lbaeu-43-4k-ultra-hd-smart-tv-webos-airplay2-hdr-hdmi-21-sin-marco.jpg"
        ));

        products.add(new Product(
                "Tablet Samsung Galaxy Tab A8",
                189.0,
                "https://img.pccomponentes.com/articles/1063/10638253/184-samsung-galaxy-tab-a8-105-32gb-wifi-gris-version-importada-eu.jpg"
        ));

        products.add(new Product(
                "Cámara Canon EOS 2000D",
                459.0,
                "https://img.pccomponentes.com/articles/17/176512/02.jpg"
        ));

        products.add(new Product(
                "Impresora HP DeskJet 2720e",
                54.99,
                "https://img.pccomponentes.com/articles/1082/10827517/1841-hp-deskjet-2820e-multifuncion-color-wifi-blanca-3-meses-instant-ink-hp-1000-raton-usb-negro.jpg"
        ));

        products.add(new Product(
                "Cascos gaming HyperX Cloud II",
                79.99,
                "https://img.pccomponentes.com/articles/1079/10792575/1200-hyperx-cloud-stinger-2-core-auriculares-gaming-playstation-blancos.jpg"
        ));

        products.add(new Product(
                "Silla gaming Drift DR75",
                139.0,
                "https://img.pccomponentes.com/articles/1077/10773021/1942-drift-dr35-silla-gaming-negro-azul.jpg"
        ));

        products.add(new Product(
                "Colchón viscoelástico 135x190",
                179.99,
                "https://img.pccomponentes.com/articles/1094/10942496/1983-colchon-viscoelastico-multicapa-flow-purevital-1900-firmeza-alta-21-cm-doble-cara-dualsystem-viscomfort-90x190-cm.jpg"
        ));

        products.add(new Product(
                "Zapatos deportivos Nike Air Max",
                119.99,
                "https://img01.ztat.net/article/spp-media-p1/f6e89b89c83a407eab6694614f5abb70/fe7a3c1ac5b044a6adbb10d99e4c0a06.jpg?imwidth=1800"
        ));

        products.add(new Product(
                "Camiseta deportiva Adidas",
                24.99,
                "https://img01.ztat.net/article/spp-media-p1/a8a094a3ef6d43c792c5b83a4626a9f8/7e7248de29004d7a888eedd84a953694.jpg?imwidth=1800&filter=packshot"
        ));

        products.add(new Product(
                "Pantalón vaquero Levi’s 511",
                69.99,
                "https://img01.ztat.net/article/spp-media-p1/51d64dc957e14c73bc6aca67cf9b6e16/d15de008495f4f7887711fd15184150d.jpg?imwidth=1800&filter=packshot"
        ));

        products.add(new Product(
                "Chaqueta impermeable Columbia",
                89.99,
                "https://img01.ztat.net/article/spp-media-p1/b7ff09c449ad46ad970fc4e52bea6346/56b1c2a7a0d54977a1d3fd65887b9137.jpg?imwidth=1800&filter=packshot"
        ));

        products.add(new Product(
                "Perfume Invictus Paco Rabanne 100ml",
                64.50,
                "https://media.douglas.es/medias/zAkLA11153168-0-global.jpg?context=bWFzdGVyfGltYWdlc3wxNTE1MTh8aW1hZ2UvanBlZ3xhRGRqTDJoak1TODJNemN5TkRnMU9ETTNOakl5TWk5NlFXdE1RVEV4TVRVek1UWTRYekJmWjJ4dlltRnNMbXB3Wnd8ZjQ3MTQ5NjkyMWJiNjJjN2RkNjFhNDI2M2Q0M2JjMDBmYzc1YTgwNDU0NDMwNjFkZGE5YTI0YTFjZDJhOTc0Mw&grid=true&imPolicy=grayScaled&imdensity=1&imwidth=775"
        ));

        products.add(new Product(
                "Crema hidratante Nivea Soft 200ml",
                4.99,
                "https://cdn2.primor.eu/media/catalog/product/cache/207e23213cf636ccdef205098cf3c8a3/4/0/4005808515615_9360.jpg"
        ));

        products.add(new Product(
                "Gafas de sol Ray-Ban Aviator",
                119.0,
                "https://optica-optima.com/30552-thickbox_default/ray-ban-aviator-large-metal-rb3025-181.jpg"
        ));

        products.add(new Product(
                "Mochila antirrobo para portátil",
                29.95,
                "https://img.pccomponentes.com/articles/1019/10190823/1149-subblim-secure-v2-ap-antitheft-backpack-mochila-antirrobo-negra-gris-para-portatiles-hasta-156.jpg"
        ));

        products.add(new Product(
                "Freidora de aire Xiaomi 3.5L",
                79.99,
                "https://img.pccomponentes.com/articles/1085/10854531/1364-xiaomi-smart-air-fryer-freidora-de-aire-45l-blanca-review.jpg"
        ));

        products.add(new Product(
                "Robot aspirador Roomba 692",
                179.0,
                "https://img.pccomponentes.com/articles/1087/10873758/1360-irobot-roomba-105-combo-robot-aspirador-y-friegasuelos-7000pa-blanco-1597f0dd-f2a5-4fea-9d0d-110776a0e4a9.jpg"
        ));

        products.add(new Product(
                "Cafetera Dolce Gusto Mini Me",
                49.99,
                "https://img.pccomponentes.com/articles/1082/10828234/1470-krups-mini-me-cafetera-dolce-gusto-gris-foto.jpg"
        ));

        products.add(new Product(
                "Plancha de pelo Remington",
                32.99,
                "https://img.pccomponentes.com/articles/17/174623/61y9edjutpl-sl1500.jpg"
        ));

        products.add(new Product(
                "Secador profesional Babyliss",
                38.0,
                "https://img.pccomponentes.com/articles/32/326716/154-babyliss-shine-pro-2200-secador-de-pelo-2200w.jpg"
        ));

        products.add(new Product(
                "Lámpara LED de escritorio",
                14.99,
                "https://img.pccomponentes.com/articles/1087/10877378/1864-xiaomi-desk-lamp-lite-lampara-de-escritorio-3900k-75w-blanca.jpg"
        ));

        products.add(new Product(
                "Colonia para mujer Nina Ricci 80ml",
                49.0,
                "https://cdn2.primor.eu/media/catalog/product/cache/207e23213cf636ccdef205098cf3c8a3/4/A/4AF01723_1_6439.jpg"
        ));

        products.add(new Product(
                "Reloj analógico Casio Classic",
                19.99,
                "https://img01.ztat.net/article/spp-media-p1/9cee92484827356483e650a966521695/6e3cd9f9cd5b4e2c8534b3668bd1071e.jpg?imwidth=1800&filter=packshot"
        ));

        products.add(new Product(
                "Batería portátil 20,000 mAh",
                24.99,
                "https://img.pccomponentes.com/articles/1085/10859414/161-anker-powerbank-20000-mah-30w-negra.jpg"
        ));


        productsShown.clear();
        productsShown.addAll(products);
        adapter.setStoreItems(products);
    }
}