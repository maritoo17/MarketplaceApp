package com.marketplace.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.marketplace.cart.CartItem;
import com.marketplace.cart.CartManager;
import com.marketplace.data.Product;
import com.marketplace.databinding.ItemProductBinding;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final List<?> items; // <-- CORREGIDO
    private final OnProductClickListener listener;
    private final boolean isCart;
    private final OnCartChangedListener cartListener;

    public interface OnProductClickListener {
        void onClick(Product product);
    }

    public interface OnCartChangedListener {
        void onCartUpdated();
    }

    public ProductAdapter(List<?> items,
                          OnProductClickListener listener,
                          boolean isCart,
                          OnCartChangedListener cartListener) {
        this.items = items;
        this.listener = listener;
        this.isCart = isCart;
        this.cartListener = cartListener;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ItemProductBinding binding;

        public ViewHolder(ItemProductBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Object obj) {
            if (!isCart) {
                // -------------------
                // MODO PRODUCTO (TIENDA)
                // -------------------
                Product p = (Product) obj;
                binding.title.setText(p.title);
                binding.price.setText(p.price + " €");

                binding.btnRemove.setVisibility(View.GONE);
                binding.quantityControl.setVisibility(View.GONE);

                if (listener != null) {
                    itemView.setOnClickListener(v -> listener.onClick(p));
                }

            } else {
                // -------------------
                // MODO CARRITO
                // -------------------
                CartItem item = (CartItem) obj;
                binding.title.setText(item.product.title);
                String priceFormatted = String.format("%.2f", item.getTotalPrice());
                binding.price.setText(priceFormatted + " € (" + item.quantity + "x)");

                binding.btnRemove.setVisibility(View.GONE);
                binding.quantityControl.setVisibility(View.VISIBLE);
                binding.textQuantity.setText(String.valueOf(item.quantity));

                binding.btnIncrease.setOnClickListener(v -> {
                    CartManager.changeQuantity(getAdapterPosition(), 1);
                    notifyItemChanged(getAdapterPosition());
                    if (cartListener != null) cartListener.onCartUpdated();
                });

                binding.btnDecrease.setOnClickListener(v -> {
                    CartManager.changeQuantity(getAdapterPosition(), -1);
                    notifyDataSetChanged();
                    if (cartListener != null) cartListener.onCartUpdated();
                });

                itemView.setOnClickListener(null);
            }
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemProductBinding binding =
                ItemProductBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.bind(items.get(position)); // 👈 ahora bind hace todo
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}

