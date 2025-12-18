package com.marketplace.orders;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.Room;

import com.marketplace.data.AppDatabase;
import com.marketplace.data.Order;
import com.marketplace.databinding.FragmentOrdersBinding;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.google.firebase.auth.FirebaseAuth;

public class OrdersFragment extends Fragment {

    private FragmentOrdersBinding binding;

    private ExecutorService executor = Executors.newSingleThreadExecutor();
    private Handler ui = new Handler(Looper.getMainLooper());

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentOrdersBinding.inflate(inflater, container, false);

        binding.recyclerOrders.setLayoutManager(new LinearLayoutManager(getContext()));

        loadOrders();

        return binding.getRoot();
    }

    private void loadOrders() {

        executor.execute(() -> {

            String userId = FirebaseAuth.getInstance()
                    .getCurrentUser()
                    .getUid();

            AppDatabase db = Room.databaseBuilder(requireContext(),
                            AppDatabase.class, "market-db")
                    .fallbackToDestructiveMigration()
                    .build();

            List<Order> orders = db.orderDao().getOrdersByUser(userId);

            ui.post(() ->
                    binding.recyclerOrders.setAdapter(new OrdersAdapter(orders))
            );
        });
    }
}
