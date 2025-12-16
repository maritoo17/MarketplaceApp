package com.marketplace.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.firebase.auth.FirebaseAuth;
import com.marketplace.R;
import com.marketplace.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentProfileBinding.inflate(inflater, container, false);

        // Mostrar email del usuario
        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            binding.userEmail.setText(
                    FirebaseAuth.getInstance().getCurrentUser().getEmail()
            );
        }

        // 🔹 Botón "Mis pedidos"
        binding.btnOrders.setOnClickListener(v ->
                Navigation.findNavController(v)
                        .navigate(R.id.action_profileFragment_to_ordersFragment)
        );

        // 🔹 Cerrar sesión
        binding.logout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Navigation.findNavController(v)
                    .navigate(R.id.action_profileFragment_to_loginFragment);
        });

        // 🔹 Resetear contraseña
        binding.resetPassword.setOnClickListener(v -> {

            if (FirebaseAuth.getInstance().getCurrentUser() == null) {
                Toast.makeText(getContext(),
                        "No hay usuario autenticado",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String email = FirebaseAuth.getInstance().getCurrentUser().getEmail();

            FirebaseAuth.getInstance()
                    .sendPasswordResetEmail(email)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(
                                    getContext(),
                                    "Correo de recuperación enviado a " + email,
                                    Toast.LENGTH_LONG
                            ).show()
                    )
                    .addOnFailureListener(e ->
                            Toast.makeText(
                                    getContext(),
                                    "Error: " + e.getMessage(),
                                    Toast.LENGTH_SHORT
                            ).show()
                    );
        });

        return binding.getRoot();
    }
}
