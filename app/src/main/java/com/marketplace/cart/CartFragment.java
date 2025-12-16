package com.marketplace.cart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.marketplace.databinding.FragmentCartBinding;
import com.marketplace.home.ProductAdapter;
import com.stripe.android.model.PaymentMethodCreateParams;
import com.stripe.android.view.CardInputWidget;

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
                new ProductAdapter.OnCartChangedListener() {
                    @Override
                    public void onCartUpdated() {
                        updateTotal();
                    }
                }
        );

        binding.cartList.setAdapter(adapter);

        updateTotal();

        // 🔹 Vaciar carrito
        binding.btnClearCart.setOnClickListener(v -> {
            CartManager.clear();
            adapter.notifyDataSetChanged();
            updateTotal();
        });

        // 🔹 Pagar con Stripe (SIMULADO)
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

            // ✅ SIMULACIÓN DE PAGO CORRECTO
            Toast.makeText(
                    getContext(),
                    "Pago realizado correctamente (TEST)",
                    Toast.LENGTH_LONG
            ).show();

            // Limpiar carrito tras el pago
            CartManager.clear();
            adapter.notifyDataSetChanged();
            updateTotal();
        });

        return binding.getRoot();
    }

    private void updateTotal() {
        binding.totalText.setText("Total: " + CartManager.total() + " €");
    }
}
