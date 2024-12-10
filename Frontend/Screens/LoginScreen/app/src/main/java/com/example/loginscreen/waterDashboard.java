package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class waterDashboard extends AppCompatActivity {

    private ProgressBar waterProgress;
    private TextView tvPercentageValue;
    private Button btnAddWater, btnDeleteWater, btnModifyGoal, back;
    private int currentProgress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.water_logging_dashboard);
        getWaterProgress();

        waterProgress = findViewById(R.id.waterProgress);
        tvPercentageValue = findViewById(R.id.tvPercentageValue);
        btnAddWater = findViewById(R.id.btnAddWater);
        btnDeleteWater = findViewById(R.id.btnDeleteWater);
        btnModifyGoal = findViewById(R.id.btnModifyGoal);
        back = findViewById(R.id.btnBack);

        waterProgress.setProgress(currentProgress);
        tvPercentageValue.setText(currentProgress + "%");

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

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(waterDashboard.this, ModifyWaterGoal.class);
                startActivity(intent);
            }
        });
    }

    private void getWaterProgress() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                "https://example.com/getWaterLevel?userId=123",
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            JSONObject userProgress = response.getJSONObject(0);
                            int waterLevel = userProgress.getInt("water_level");

                            waterProgress.setProgress(waterLevel);
                            tvPercentageValue.setText(waterLevel + "%");
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(waterDashboard.this, "Error fetching data", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }
}
