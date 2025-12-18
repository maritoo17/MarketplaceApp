package com.marketplace.auth;

import android.os.Bundle;
import android.view.*;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.firebase.auth.FirebaseAuth;
import com.marketplace.R;
import com.marketplace.databinding.FragmentRegisterBinding;

public class RegisterFragment extends Fragment {

    private FragmentRegisterBinding binding;
    private FirebaseAuth auth;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentRegisterBinding.inflate(inflater, container, false);
        auth = FirebaseAuth.getInstance();

        binding.btnRegister.setOnClickListener(v -> registerUser());

        return binding.getRoot();
    }

    private void registerUser() {
        String email = binding.email.getText().toString().trim();
        String pass = binding.password.getText().toString().trim();

        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(getContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.email.setError("Email inválido");
            return;
        }

        if (pass.length() < 6) {
            binding.password.setError("La contraseña debe tener al menos 6 caracteres");
            return;
        }

        auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener(result ->
                        Navigation.findNavController(binding.getRoot())
                                .navigate(R.id.action_registerFragment_to_homeFragment))
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_LONG).show());
    }
}
