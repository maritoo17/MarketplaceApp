package com.marketplace.cart;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.marketplace.databinding.FragmentCartBinding;
import com.marketplace.home.ProductAdapter;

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

        binding.btnClearCart.setOnClickListener(v -> {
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
