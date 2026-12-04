package com.sunilvshetty.qrcodeapp.presentation.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.sunilvshetty.qrcodeapp.R;
import com.sunilvshetty.qrcodeapp.databinding.ActivityMainBinding;
import com.sunilvshetty.qrcodeapp.data.preferences.Settings;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_INTRO = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.sunilvshetty.qrcodeapp.databinding.ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host);
        if (navHostFragment == null) {
            throw new RuntimeException("No NavHost found");
        }
        NavController navController = navHostFragment.getNavController();

        NavigationUI.setupWithNavController(binding.bottomNav, navController);

        binding.bottomNav.setOnNavigationItemReselectedListener(item -> {
        });

        Settings s = Settings.getInstance(this);
        if (s.getShouldShowOnboarding()) {
            Intent i = new Intent(this, OnboardingActivity.class);
            startActivityForResult(i, REQUEST_CODE_INTRO
            );
        }

        if (savedInstanceState == null) {
            handleIntent(getIntent(), navController);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable @org.jetbrains.annotations.Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_INTRO) {
            if (resultCode == Activity.RESULT_OK) {
                recreate();
            } else {
                finish();
            }
        }
    }

    private void handleIntent(Intent intent, NavController navController)  {
        if (intent == null || intent.getType() == null) return;
        if (intent.getType().startsWith("image")) {
            navigate(navController, R.id.scannerFragment);
        } else {
            navigate(navController, R.id.createFragment);
        }
    }

    private void navigate(NavController navController, int id) {

        navController.navigate(id);
    }

}
