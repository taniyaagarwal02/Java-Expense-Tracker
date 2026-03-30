package com.example.javaexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OnboardingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        Button getStartedBtn = findViewById(R.id.get_started_button);
        getStartedBtn.setOnClickListener(v -> {
            startActivity(new Intent(OnboardingActivity.this, DashboardActivity.class));
            finish();
        });
    }
}