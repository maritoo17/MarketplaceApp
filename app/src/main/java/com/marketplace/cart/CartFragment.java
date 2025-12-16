package com.marketplace.cart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.room.Room;

import com.marketplace.data.AppDatabase;
import com.marketplace.data.Order;
import com.marketplace.databinding.FragmentCartBinding;
import com.marketplace.home.ProductAdapter;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.view.CardInputWidget;

import java.util.concurrent.Executors;

public class CartFragment extends Fragment {

    private FragmentCartBinding binding;
    private ProductAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentCartBinding.inflate(inflater, container, false);

        adapter = new ProductAdapter(
                CartManager.cart,
                null,
                true,
                this::updateTotal
        );

        binding.cartList.setAdapter(adapter);
        updateTotal();

        // 🔹 Vaciar carrito
        binding.btnClearCart.setOnClickListener(v -> {
            CartManager.clear();
            adapter.notifyDataSetChanged();
            updateTotal();
        });

        // 🔹 Pagar (Stripe simulado)
        binding.btnPay.setOnClickListener(v -> {

            if (CartManager.cart.isEmpty()) {
                Toast.makeText(getContext(), "El carrito está vacío", Toast.LENGTH_SHORT).show();
                return;
            }

            CardInputWidget cardInputWidget = binding.cardInputWidget;
            PaymentMethodCreateParams params = cardInputWidget.getPaymentMethodCreateParams();

            if (params == null) {
                Toast.makeText(getContext(), "Datos de tarjeta inválidos", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Pago correcto (SIMULADO)
            Toast.makeText(getContext(), "Pago realizado correctamente", Toast.LENGTH_SHORT).show();

            StringBuilder productsBuilder = new StringBuilder();
            for (int i = 0; i < CartManager.cart.size(); i++) {
                CartItem item = CartManager.cart.get(i);

                productsBuilder.append(item.product.title)
                        .append(" x")
                        .append(item.quantity);

                if (i < CartManager.cart.size() - 1) {
                    productsBuilder.append(", ");
                }
            }

            String products = productsBuilder.toString();

            // 🔹 Crear pedido
            Order order = new Order(
                    products,
                    CartManager.total(),
                    System.currentTimeMillis()
            );

            // 🔹 Guardar pedido en Room
            Executors.newSingleThreadExecutor().execute(() -> {

                AppDatabase db = Room.databaseBuilder(
                        requireContext(),
                        AppDatabase.class,
                        "market-db"
                ).fallbackToDestructiveMigration().build();

                db.orderDao().insertOrder(order);

                requireActivity().runOnUiThread(() -> {
                    CartManager.clear();
                    adapter.notifyDataSetChanged();
                    updateTotal();
                });
            });
        });

        return binding.getRoot();
    }

    private void updateTotal() {
        binding.totalText.setText("Total: " + CartManager.total() + " €");
    }
}
