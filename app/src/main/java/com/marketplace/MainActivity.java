package com.marketplace;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.marketplace.databinding.ActivityMainBinding;
import com.stripe.android.PaymentConfiguration;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 🔹 INICIALIZAR STRIPE (OBLIGATORIO)
        PaymentConfiguration.init(
                getApplicationContext(),
                "pk_test_TU_CLAVE_PUBLICA_AQUI"
        );

        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.nav_host_fragment);

        NavController navController = navHostFragment.getNavController();
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.nav_host_fragment);
        return navHostFragment.getNavController().navigateUp()
                || super.onSupportNavigateUp();
    }
}
