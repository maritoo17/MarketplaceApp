package com.marketplace.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

import com.marketplace.cart.CartManager;
import com.marketplace.data.Product;
import com.marketplace.databinding.ItemProductBinding;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> items;
    private final OnProductClickListener listener;
    private final boolean isCart;
    private final OnCartChangedListener cartListener;

    public interface OnProductClickListener {
        void onClick(Product product);
    }

    public interface OnCartChangedListener {
        void onCartUpdated();
    }

    public ProductAdapter(List<Product> items,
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

        public void bind(Product p) {
            binding.title.setText(p.title);
            binding.price.setText(p.price + " €");

            if (!isCart) {
                binding.btnRemove.setVisibility(View.GONE);
                if (listener != null) {
                    itemView.setOnClickListener(v -> listener.onClick(p));
                }
            } else {
                binding.btnRemove.setVisibility(View.VISIBLE);

                binding.btnRemove.setOnClickListener(v -> {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        CartManager.removeAt(position);
                        notifyItemRemoved(position);

                        // 🔥 NOTIFICAR AL CARRITO PARA QUE ACTUALICE EL TOTAL
                        if (cartListener != null) cartListener.onCartUpdated();
                    }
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
        holder.bind(items.get(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
