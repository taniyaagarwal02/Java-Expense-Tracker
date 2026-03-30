package com.example.javaexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.materialswitch.MaterialSwitch;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        setupBottomNav();
        setupClickListeners();
        setupDarkModeSwitch();
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_profile);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_stats) {
                startActivity(new Intent(this, AnalyticsActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_wallet) {
                startActivity(new Intent(this, BudgetActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                return true;
            }
            return false;
        });

        findViewById(R.id.fab_add).setOnClickListener(v -> {
            startActivity(new Intent(this, AddExpenseActivity.class));
            finish();
        });
    }

    private void setupClickListeners() {
        findViewById(R.id.card_account).setOnClickListener(v -> 
            Toast.makeText(this, "Account Settings Clicked", Toast.LENGTH_SHORT).show());
        
        findViewById(R.id.card_notifications).setOnClickListener(v -> 
            Toast.makeText(this, "Notifications Clicked", Toast.LENGTH_SHORT).show());
        
        findViewById(R.id.card_payments).setOnClickListener(v -> 
            Toast.makeText(this, "Payment Methods Clicked", Toast.LENGTH_SHORT).show());
        
        findViewById(R.id.card_analytics).setOnClickListener(v -> {
            startActivity(new Intent(this, AnalyticsActivity.class));
            finish();
        });
        
        findViewById(R.id.card_help).setOnClickListener(v -> 
            Toast.makeText(this, "Help & Support Clicked", Toast.LENGTH_SHORT).show());
    }

    private void setupDarkModeSwitch() {
        MaterialSwitch darkModeSwitch = findViewById(R.id.switch_dark_mode);
        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Dark Mode Enabled", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Dark Mode Disabled", Toast.LENGTH_SHORT).show();
            }
        });
    }
}