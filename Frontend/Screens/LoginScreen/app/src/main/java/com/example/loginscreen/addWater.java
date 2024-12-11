package com.example.loginscreen;

import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class addWater extends AppCompatActivity {

    private Button btnBack, btnConfirmAddWater, btnCancelAddWater;
    private EditText etWaterAmount;
    private TextView tvTitle, tvAddWaterPrompt;

    private int currentProgress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_water);


        btnBack = findViewById(R.id.btnBack);
        btnConfirmAddWater = findViewById(R.id.btnConfirmAddWater);
        btnCancelAddWater = findViewById(R.id.btnCancelAddWater);
        etWaterAmount = findViewById(R.id.etWaterAmount);
        tvTitle = findViewById(R.id.tvTitle);
        tvAddWaterPrompt = findViewById(R.id.tvAddWaterPrompt);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(addWater.this, waterDashboard.class);
                startActivity(intent);
            }
        });

        btnConfirmAddWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addWater();
                Intent intent = new Intent(addWater.this, waterDashboard.class);
                startActivity(intent);
            }
        });

        btnCancelAddWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(addWater.this, waterDashboard.class);
                startActivity(intent);
            }
        });
    }

    private void addWater() {
        String UPDATE_URL = "http://coms-3090-071.class.las.iastate.edu:8080/liquidTracker/add";
        JSONObject object = new JSONObject();
        String input = etWaterAmount.getText().toString().trim();

        try {
            int waterAmount = Integer.parseInt(input);

            // Retrieve the current water progress
            SharedPreferences sharedPreferences = getSharedPreferences("WaterProgressPrefs", MODE_PRIVATE);
            int currentProgress = sharedPreferences.getInt("currentProgress", 0);  // Load current progress
            int newWaterLevel = currentProgress + waterAmount;

            // Put userId and new water level in the request body
            object.put("userId", UserSessionSingleton.getInstance().getUserId());
            object.put("amountInMilliliters", newWaterLevel);

            // Update SharedPreferences with the new water level
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt("currentProgress", newWaterLevel); // Store the new water level
            editor.apply();

            // Send the update to the server
            JsonObjectRequest postRequest = new JsonObjectRequest(
                    Request.Method.POST,
                    UPDATE_URL,
                    object,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Toast.makeText(addWater.this, "Water level updated!", Toast.LENGTH_SHORT).show();
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(addWater.this, "Error updating water level: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            error.printStackTrace();
                        }
                    }
            );

            // Add the request to the queue
            Volley.newRequestQueue(this).add(postRequest);

        } catch (NumberFormatException | JSONException e) {
            Toast.makeText(this, "Invalid input. Please enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }




}
