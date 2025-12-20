package com.marketplace.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.FirebaseAuth;
import com.marketplace.databinding.FragmentForgotPasswordBinding;

public class ForgotPasswordFragment extends Fragment {

    private FragmentForgotPasswordBinding binding;
    private FirebaseAuth auth;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentForgotPasswordBinding.inflate(inflater, container, false);
        auth = FirebaseAuth.getInstance();

        binding.btnSendEmail.setOnClickListener(v -> sendResetEmail());

        return binding.getRoot();
    }

    private void sendResetEmail() {
        String email = binding.etEmail.getText().toString().trim();

        if (email.isEmpty()) {
            binding.etEmail.setError("Introduce tu correo");
            return;
        }

        ActionCodeSettings actionCodeSettings =
                ActionCodeSettings.newBuilder()
                        .setUrl("https://example.com/reset")
                        .setHandleCodeInApp(false)
                        .build();

        auth.sendPasswordResetEmail(email, actionCodeSettings)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(getContext(),
                            "Si el correo existe, recibirás un email para restablecer la contraseña",
                            Toast.LENGTH_LONG).show();

                    NavHostFragment.findNavController(this).popBackStack();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(),
                            e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }

}
