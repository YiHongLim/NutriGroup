package com.example.loginscreen;

import static java.lang.Integer.parseInt;

import android.content.Intent;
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
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class addWater extends AppCompatActivity {

    private Button btnBack, btnConfirmAddWater, btnCancelAddWater;
    private EditText etWaterAmount;
    private TextView tvTitle, tvAddWaterPrompt;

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
                updateWater();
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

    private void updateWater() {
        String UPDATE_URL = "http://example.com/updateWaterLevel"; //change this to actual endpoint.

        JSONObject object = new JSONObject();
        String input = etWaterAmount.getText().toString().trim();

        try {
            int waterAmount = parseInt(input);
            object.put("water_level", waterAmount);
        } catch (NumberFormatException | JSONException e) {
            Toast.makeText(this, "Invalid input. Please enter a number.", Toast.LENGTH_SHORT).show();
            return;
        }

        JsonObjectRequest put = new JsonObjectRequest(
                Request.Method.PUT,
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
                    }
                }
        );

        Volley.newRequestQueue(this).add(put);
    }
}

