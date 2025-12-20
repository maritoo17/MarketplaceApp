package com.marketplace.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;

import com.google.firebase.auth.FirebaseAuth;
import com.marketplace.R;
import com.marketplace.databinding.FragmentLoginBinding;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private FirebaseAuth auth;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentLoginBinding.inflate(inflater, container, false);
        auth = FirebaseAuth.getInstance();

        // 🔹 Login
        binding.btnLogin.setOnClickListener(v -> loginUser());

        // 🔹 Ir a registro
        binding.goToRegister.setOnClickListener(v ->
                Navigation.findNavController(v)
                        .navigate(R.id.action_loginFragment_to_registerFragment)
        );

        // 🔹 Olvidó contraseña
        binding.tvForgotPassword.setOnClickListener(v ->
                NavHostFragment.findNavController(this)
                        .navigate(R.id.action_loginFragment_to_forgotPasswordFragment)
        );

        return binding.getRoot();
    }

    private void loginUser() {
        String email = binding.email.getText().toString().trim();
        String pass = binding.password.getText().toString().trim();

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(getContext(),
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener(authResult ->
                        NavHostFragment.findNavController(this)
                                .navigate(R.id.action_loginFragment_to_homeFragment)
                )
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(),
                                "Error al iniciar sesión",
                                Toast.LENGTH_SHORT).show()
                );
    }
}
