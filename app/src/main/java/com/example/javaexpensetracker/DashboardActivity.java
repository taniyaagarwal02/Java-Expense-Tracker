package com.example.javaexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TransactionAdapter adapter;
    private List<Transaction> transactionList;
    private TextView totalBalanceTv, incomeTv, expensesTv;
    private double currentBalance = 28543;
    private double currentIncome = 30100;
    private double currentExpenses = 1557;

    private final ActivityResultLauncher<Intent> transactionLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();
                    String title = data.getStringExtra("title");
                    String amountStr = data.getStringExtra("amount");
                    String category = data.getStringExtra("category");
                    boolean isIncome = data.getBooleanExtra("isIncome", false);

                    // Update UI data
                    int iconRes = R.drawable.ic_home; // default
                    if ("Travel".equals(category)) iconRes = R.drawable.ic_stats;
                    if ("Shopping".equals(category)) iconRes = R.drawable.ic_monetization;
                    if ("Salary".equals(category)) iconRes = R.drawable.ic_work;
                    if ("Freelance".equals(category)) iconRes = R.drawable.ic_laptop;
                    if ("Gift".equals(category)) iconRes = R.drawable.ic_gift;

                    transactionList.add(0, new Transaction(title, "Today", amountStr, isIncome, iconRes));
                    adapter.notifyItemInserted(0);
                    recyclerView.scrollToPosition(0);

                    // Update Balance
                    updateBalance(amountStr, isIncome);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        recyclerView = findViewById(R.id.transactions_recycler);
        totalBalanceTv = findViewById(R.id.total_balance);
        incomeTv = findViewById(R.id.income_amount);
        expensesTv = findViewById(R.id.expenses_amount);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        initData();

        adapter = new TransactionAdapter(transactionList);
        recyclerView.setAdapter(adapter);

        // Set up click listeners
        findViewById(R.id.btn_add_expense_dash).setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AddExpenseActivity.class);
            transactionLauncher.launch(intent);
        });

        findViewById(R.id.btn_view_stats_dash).setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AnalyticsActivity.class));
        });

        findViewById(R.id.btn_add_income_dash).setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AddIncomeActivity.class);
            transactionLauncher.launch(intent);
        });

        findViewById(R.id.fab_add).setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AddExpenseActivity.class);
            transactionLauncher.launch(intent);
        });

        setupBottomNav();
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_stats) {
                startActivity(new Intent(this, AnalyticsActivity.class));
                return true;
            } else if (id == R.id.nav_wallet) {
                startActivity(new Intent(this, BudgetActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void updateBalance(String amountStr, boolean isIncome) {
        // Parse amount (remove -₹ or +₹)
        double amount = Double.parseDouble(amountStr.replace("-₹", "").replace("+₹", ""));

        if (isIncome) {
            currentBalance += amount;
            currentIncome += amount;
        } else {
            currentBalance -= amount;
            currentExpenses += amount;
        }

        totalBalanceTv.setText("₹" + String.format("%.0f", currentBalance));
        incomeTv.setText("₹" + String.format("%.0f", currentIncome));
        expensesTv.setText("₹" + String.format("%.0f", currentExpenses));
    }

    private void initData() {
        transactionList = new ArrayList<>();
        transactionList.add(new Transaction("Salary", "Today", "+₹30,000", true, R.drawable.ic_monetization));
        transactionList.add(new Transaction("Gift", "Today", "+₹100", true, R.drawable.ic_monetization));
        transactionList.add(new Transaction("lunch", "2 days ago", "-₹80", false, R.drawable.ic_home));
        transactionList.add(new Transaction("Swimming", "2 days ago", "-₹500", false, R.drawable.ic_stats));
    }
}