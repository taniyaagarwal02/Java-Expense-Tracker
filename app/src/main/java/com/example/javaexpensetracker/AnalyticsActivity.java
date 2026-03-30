package com.example.javaexpensetracker;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class AnalyticsActivity extends AppCompatActivity {

    private PieChart pieChart;
    private RecyclerView rvBreakdown;
    private CategoryAdapter adapter;
    private List<CategoryBreakdown> categoryList;
    private TextView tabWeekly, tabMonthly, tabYearly;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analytics);

        pieChart = findViewById(R.id.pie_chart);
        rvBreakdown = findViewById(R.id.rv_category_breakdown);
        tabWeekly = findViewById(R.id.tab_weekly);
        tabMonthly = findViewById(R.id.tab_monthly);
        tabYearly = findViewById(R.id.tab_yearly);

        setupTabs();
        setupPieChart();
        setupBreakdownList();
        setupBottomNav();
    }

    private void setupTabs() {
        tabWeekly.setOnClickListener(v -> selectTab(tabWeekly));
        tabMonthly.setOnClickListener(v -> selectTab(tabMonthly));
        tabYearly.setOnClickListener(v -> selectTab(tabYearly));
    }

    private void selectTab(TextView selectedTab) {
        // Reset all
        tabWeekly.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabWeekly.setTextColor(Color.parseColor("#999999"));
        tabMonthly.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabMonthly.setTextColor(Color.parseColor("#999999"));
        tabYearly.setBackgroundResource(R.drawable.bg_tab_unselected);
        tabYearly.setTextColor(Color.parseColor("#999999"));

        // Highlight selected
        selectedTab.setBackgroundResource(R.drawable.bg_category_selected);
        selectedTab.setTextColor(Color.WHITE);
    }

    private void setupPieChart() {
        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(33f, "Sports"));
        entries.add(new PieEntry(25f, "Shopping"));
        entries.add(new PieEntry(20f, "Home"));
        entries.add(new PieEntry(15f, "Travel"));
        entries.add(new PieEntry(7f, "Food"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        int[] colors = {
                Color.parseColor("#7E57C2"),
                Color.parseColor("#5C6BC0"),
                Color.parseColor("#9575CD"),
                Color.parseColor("#4DB6AC"),
                Color.parseColor("#FF8A65")
        };
        dataSet.setColors(colors);
        dataSet.setDrawValues(false);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);
        pieChart.getLegend().setEnabled(true);
        pieChart.setHoleRadius(60f);
        pieChart.setTransparentCircleRadius(65f);
        pieChart.animateY(1000);
        pieChart.invalidate();
    }

    private void setupBreakdownList() {
        categoryList = new ArrayList<>();
        categoryList.add(new CategoryBreakdown("Sports", "₹500", 33, R.drawable.ic_stats, Color.parseColor("#7E57C2")));
        categoryList.add(new CategoryBreakdown("Shopping", "₹380", 25, R.drawable.ic_monetization, Color.parseColor("#5C6BC0")));
        categoryList.add(new CategoryBreakdown("Home", "₹300", 20, R.drawable.ic_home, Color.parseColor("#9575CD")));
        categoryList.add(new CategoryBreakdown("Travel", "₹220", 15, R.drawable.ic_stats, Color.parseColor("#4DB6AC")));
        categoryList.add(new CategoryBreakdown("Food", "₹100", 7, R.drawable.ic_monetization, Color.parseColor("#FF8A65")));

        adapter = new CategoryAdapter(categoryList);
        rvBreakdown.setLayoutManager(new LinearLayoutManager(this));
        rvBreakdown.setAdapter(adapter);
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_stats);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
                return true;
            } else if (id == R.id.nav_stats) {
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
            startActivity(new Intent(this, AddExpenseActivity.class));
            finish();
        });
    }
}