package com.marketplace.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.firebase.auth.FirebaseAuth;
import com.marketplace.R;
import com.marketplace.databinding.FragmentLoginBinding;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private FirebaseAuth auth;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        auth = FirebaseAuth.getInstance();

        binding.btnLogin.setOnClickListener(v -> loginUser());
        binding.goToRegister.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.action_loginFragment_to_registerFragment)
        );

        return binding.getRoot();
    }

    private void loginUser() {
        String email = binding.email.getText().toString();
        String pass = binding.password.getText().toString();

        auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener(authResult ->
                        Navigation.findNavController(binding.getRoot())
                                .navigate(R.id.action_loginFragment_to_homeFragment))
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Error al iniciar sesión", Toast.LENGTH_SHORT).show());
    }
}
