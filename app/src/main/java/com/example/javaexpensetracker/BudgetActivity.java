package com.example.javaexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class BudgetActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        setupBottomNav();
        setupClickListeners();
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_wallet);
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
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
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
        findViewById(R.id.btn_edit_budget).setOnClickListener(v -> 
            Toast.makeText(this, "Edit Budget Clicked", Toast.LENGTH_SHORT).show());
    }
}