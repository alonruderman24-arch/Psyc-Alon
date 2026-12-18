package com.example.psycalon.screens.landing;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.psycalon.R;
import com.example.psycalon.core.BaseFragment;
import com.example.psycalon.screens.login.LoginFragment;
import com.example.psycalon.screens.login.LoginViewModel;
import com.example.psycalon.screens.register.RegisterFragment;

public class LandingFragment extends BaseFragment<LandingViewModel> {

    Button btnToLogin, btnToRegister;

    public static LandingFragment newInstance() {
        return new LandingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = getViewModel(LandingViewModel.class);

        btnToLogin = view.findViewById(R.id.landing_btn_tologin);
        btnToRegister = view.findViewById(R.id.landing_btn_toregister);

        btnToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                navigationHost.navigateTo(LoginFragment.newInstance(), true);
                btnToRegister.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        navigationHost.navigateTo(RegisterFragment.newInstance(), true);
                    }
                });
            }
        });
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "";
    }

}