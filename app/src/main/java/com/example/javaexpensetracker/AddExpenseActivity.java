package com.example.javaexpensetracker;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddExpenseActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etAmount;
    private TextView btnFood, btnTravel, btnShopping;
    private MaterialButton btnSave;
    private String selectedCategory = "Food";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        etTitle = findViewById(R.id.et_title);
        etAmount = findViewById(R.id.et_amount);
        btnFood = findViewById(R.id.btn_food);
        btnTravel = findViewById(R.id.btn_travel);
        btnShopping = findViewById(R.id.btn_shopping);
        btnSave = findViewById(R.id.btn_save);

        // Category selection logic
        btnFood.setOnClickListener(v -> selectCategory("Food"));
        btnTravel.setOnClickListener(v -> selectCategory("Travel"));
        btnShopping.setOnClickListener(v -> selectCategory("Shopping"));

        btnSave.setOnClickListener(v -> saveExpense());

        setupBottomNav();
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_placeholder);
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
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
                return true;
            }
            return false;
        });

        findViewById(R.id.fab_add).setOnClickListener(v -> {
            // Already on Add screen, maybe reset fields
            etTitle.setText("");
            etAmount.setText("");
            selectCategory("Food");
        });
    }

    private void selectCategory(String category) {
        selectedCategory = category;

        // Reset all
        btnFood.setBackgroundResource(R.drawable.bg_category_unselected);
        btnFood.setTextColor(Color.parseColor("#999999"));
        btnTravel.setBackgroundResource(R.drawable.bg_category_unselected);
        btnTravel.setTextColor(Color.parseColor("#999999"));
        btnShopping.setBackgroundResource(R.drawable.bg_category_unselected);
        btnShopping.setTextColor(Color.parseColor("#999999"));

        // Highlight selected
        switch (category) {
            case "Food":
                btnFood.setBackgroundResource(R.drawable.bg_category_selected);
                btnFood.setTextColor(Color.WHITE);
                break;
            case "Travel":
                btnTravel.setBackgroundResource(R.drawable.bg_category_selected);
                btnTravel.setTextColor(Color.WHITE);
                break;
            case "Shopping":
                btnShopping.setBackgroundResource(R.drawable.bg_category_selected);
                btnShopping.setTextColor(Color.WHITE);
                break;
        }
    }

    private void saveExpense() {
        String title = etTitle.getText().toString().trim();
        String amountStr = etAmount.getText().toString().trim();

        if (title.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String formattedAmount = "-₹" + String.format("%.0f", amount);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("title", title);
        resultIntent.putExtra("amount", formattedAmount);
        resultIntent.putExtra("category", selectedCategory);
        resultIntent.putExtra("isIncome", false);

        setResult(RESULT_OK, resultIntent);
        finish();
    }
}