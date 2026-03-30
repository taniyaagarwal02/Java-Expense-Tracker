package com.example.javaexpensetracker;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AddIncomeActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etAmount;
    private LinearLayout btnSalary, btnFreelance, btnGift;
    private ImageView ivSalary, ivFreelance, ivGift;
    private TextView tvSalary, tvFreelance, tvGift;
    private MaterialButton btnSave;
    private String selectedSource = "Salary";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_income);

        etTitle = findViewById(R.id.et_income_title);
        etAmount = findViewById(R.id.et_income_amount);
        
        btnSalary = findViewById(R.id.btn_salary);
        btnFreelance = findViewById(R.id.btn_freelance);
        btnGift = findViewById(R.id.btn_gift);
        
        ivSalary = findViewById(R.id.iv_salary);
        ivFreelance = findViewById(R.id.iv_freelance);
        ivGift = findViewById(R.id.iv_gift);
        
        tvSalary = findViewById(R.id.tv_salary);
        tvFreelance = findViewById(R.id.tv_freelance);
        tvGift = findViewById(R.id.tv_gift);
        
        btnSave = findViewById(R.id.btn_save_income);

        // Pre-fill Title with default
        etTitle.setText("Salary");

        // Source selection logic
        btnSalary.setOnClickListener(v -> selectSource("Salary"));
        btnFreelance.setOnClickListener(v -> selectSource("Freelance"));
        btnGift.setOnClickListener(v -> selectSource("Gift"));

        btnSave.setOnClickListener(v -> saveIncome());

        setupBottomNav();
    }

    private void selectSource(String source) {
        selectedSource = source;
        etTitle.setText(source);

        // Reset all
        resetButtonStyle(btnSalary, ivSalary, tvSalary);
        resetButtonStyle(btnFreelance, ivFreelance, tvFreelance);
        resetButtonStyle(btnGift, ivGift, tvGift);

        // Highlight selected
        switch (source) {
            case "Salary":
                setSelectedStyle(btnSalary, ivSalary, tvSalary);
                break;
            case "Freelance":
                setSelectedStyle(btnFreelance, ivFreelance, tvFreelance);
                break;
            case "Gift":
                setSelectedStyle(btnGift, ivGift, tvGift);
                break;
        }
    }

    private void setSelectedStyle(LinearLayout layout, ImageView icon, TextView text) {
        layout.setBackgroundResource(R.drawable.bg_income_source_selected);
        icon.setColorFilter(Color.WHITE);
        text.setTextColor(Color.WHITE);
    }

    private void resetButtonStyle(LinearLayout layout, ImageView icon, TextView text) {
        layout.setBackgroundResource(R.drawable.bg_income_source_unselected);
        icon.setColorFilter(Color.parseColor("#999999"));
        text.setTextColor(Color.parseColor("#999999"));
    }

    private void saveIncome() {
        String title = etTitle.getText().toString().trim();
        String amountStr = etAmount.getText().toString().trim();

        if (title.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String formattedAmount = "+₹" + String.format("%.0f", amount);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("title", title);
        resultIntent.putExtra("amount", formattedAmount);
        resultIntent.putExtra("category", selectedSource);
        resultIntent.putExtra("isIncome", true);

        setResult(RESULT_OK, resultIntent);
        finish();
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
            // Already on Add screen, reset fields
            etTitle.setText("Salary");
            etAmount.setText("");
            selectSource("Salary");
        });
    }
}