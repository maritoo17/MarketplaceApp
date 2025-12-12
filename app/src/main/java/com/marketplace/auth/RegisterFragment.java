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
        String email = binding.email.getText().toString();
        String pass = binding.password.getText().toString();

        auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener(result ->
                        Navigation.findNavController(binding.getRoot())
                                .navigate(R.id.action_registerFragment_to_homeFragment))
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Error al registrar", Toast.LENGTH_SHORT).show());
    }
}
