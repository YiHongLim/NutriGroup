package com.example.loginscreen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class waterDashboard extends AppCompatActivity {

    private ProgressBar waterProgress;
    private TextView tvPercentageValue, tvGoalValue, tvGoalLabel, tvPercentageLabel;
    private Button btnAddWater, btnDeleteWater, btnModifyGoal, btnBack;

    private static final String PREFS_NAME = "WaterProgressPrefs";
    private static final String KEY_PROGRESS = "currentProgress";
    private static final String KEY_GOAL = "goal";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.water_logging_dashboard);

        // Initialize UI components
        waterProgress = findViewById(R.id.waterProgress);
        tvPercentageValue = findViewById(R.id.tvPercentageValue);
        tvGoalValue = findViewById(R.id.tvGoalValue);
        tvGoalLabel = findViewById(R.id.tvGoalLabel);
        tvPercentageLabel = findViewById(R.id.tvPercentageLabel);
        btnAddWater = findViewById(R.id.btnAddWater);
        btnDeleteWater = findViewById(R.id.btnDeleteWater);
        btnModifyGoal = findViewById(R.id.btnModifyGoal);
        btnBack = findViewById(R.id.btnBack);

        // Load progress and goal
        loadProgressAndGoal();

        // Button listeners
        btnAddWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(waterDashboard.this, addWater.class);
                startActivity(intent);
            }
        });

        btnDeleteWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(waterDashboard.this, deleteWater.class);
                startActivity(intent);
            }
        });

        btnModifyGoal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(waterDashboard.this, ModifyWaterGoal.class);
                startActivity(intent);
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(waterDashboard.this, Dashboard.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProgressAndGoal();  // Reload progress and goal whenever the activity is resumed
    }

    private void loadProgressAndGoal() {
        // Retrieve the current progress and goal from SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        int currentProgress = sharedPreferences.getInt(KEY_PROGRESS, 0);  // Default to 0 if not found
        int goal = sharedPreferences.getInt(KEY_GOAL, 2000);  // Default goal to 2000 if not found

        // Calculate the progress percentage
        int progressPercentage = (int) (((double) currentProgress / (double) goal) * 100);
        waterProgress.setProgress(progressPercentage);
        tvPercentageValue.setText(currentProgress + "ml / " + goal + "ml");
        tvGoalValue.setText(goal + " ml");
        tvPercentageLabel.setText("Percentage to goal");
        tvGoalLabel.setText("Current Goal");
    }
}
