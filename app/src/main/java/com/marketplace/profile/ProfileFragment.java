package com.marketplace.profile;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.google.firebase.auth.FirebaseAuth;
import com.marketplace.databinding.FragmentProfileBinding;
import com.marketplace.R;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);

        binding.userEmail.setText(
                FirebaseAuth.getInstance().getCurrentUser().getEmail()
        );

        binding.logout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Navigation.findNavController(v).navigate(R.id.action_profileFragment_to_loginFragment);
        });

        return binding.getRoot();
    }
}
