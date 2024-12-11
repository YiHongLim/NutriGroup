package com.example.loginscreen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ModifyWaterGoal extends AppCompatActivity {

    private EditText etNewWaterGoal;
    private Button btnBack, btnConfirmModifyGoal, btnCancelModifyGoal;

    private static final String PREFS_NAME = "WaterProgressPrefs";
    private static final String KEY_GOAL = "goal";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.modify_water_goal);

        etNewWaterGoal = findViewById(R.id.etNewWaterGoal);
        btnBack = findViewById(R.id.btnBack);
        btnConfirmModifyGoal = findViewById(R.id.btnConfirmModifyGoal);
        btnCancelModifyGoal = findViewById(R.id.btnCancelModifyGoal);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ModifyWaterGoal.this, waterDashboard.class);
                startActivity(intent);
            }
        });

        btnConfirmModifyGoal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newGoalInput = etNewWaterGoal.getText().toString().trim();

                if (!newGoalInput.isEmpty()) {
                    try {
                        int newGoal = Integer.parseInt(newGoalInput);


                        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putInt(KEY_GOAL, newGoal);
                        editor.apply();

                        Toast.makeText(ModifyWaterGoal.this, "Water goal updated!", Toast.LENGTH_SHORT).show();


                        Intent intent = new Intent(ModifyWaterGoal.this, waterDashboard.class);
                        startActivity(intent);

                    } catch (NumberFormatException e) {
                        Toast.makeText(ModifyWaterGoal.this, "Invalid goal value. Please enter a number.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(ModifyWaterGoal.this, "Please enter a goal value.", Toast.LENGTH_SHORT).show();
                }
            }
        });


        btnCancelModifyGoal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ModifyWaterGoal.this, waterDashboard.class);
                startActivity(intent);
            }
        });
    }
}
