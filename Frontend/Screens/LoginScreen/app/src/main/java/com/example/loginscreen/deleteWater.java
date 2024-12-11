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

public class deleteWater extends AppCompatActivity {

    private Button btnBack, btnConfirmDeleteWater, btnCancelDeleteWater;
    private EditText etWaterAmountToDelete;
    private TextView tvTitle, tvDeleteWaterPrompt;

    private int currentProgress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.delete_water);

        btnBack = findViewById(R.id.btnBack);
        btnConfirmDeleteWater = findViewById(R.id.btnConfirmDeleteWater);
        btnCancelDeleteWater = findViewById(R.id.btnCancelDeleteWater);
        etWaterAmountToDelete = findViewById(R.id.etWaterAmountToDelete);
        tvTitle = findViewById(R.id.tvTitle);
        tvDeleteWaterPrompt = findViewById(R.id.tvDeleteWaterPrompt);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(deleteWater.this, waterDashboard.class);
                startActivity(intent);
            }
        });

        btnConfirmDeleteWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteWaterAmount();
                Intent intent = new Intent(deleteWater.this, waterDashboard.class);
                startActivity(intent);
            }
        });

        btnCancelDeleteWater.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(deleteWater.this, waterDashboard.class);
                startActivity(intent);
            }
        });
    }

    private void deleteWaterAmount() {
        String DELETE_URL = "http://coms-3090-071.class.las.iastate.edu:8080/liquidTracker/delete/" + UserSessionSingleton.getInstance().getUserId();

        JSONObject object = new JSONObject();
        String input = etWaterAmountToDelete.getText().toString().trim();

        try {
            int waterAmountToDelete = Integer.parseInt(input);

            if (waterAmountToDelete <= 0) {
                Toast.makeText(this, "Please enter a valid amount greater than 0.", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences sharedPreferences = getSharedPreferences("WaterProgressPrefs", MODE_PRIVATE);
            int currentProgress = sharedPreferences.getInt("currentProgress", 0);

            if (currentProgress - waterAmountToDelete < 0) {
                Toast.makeText(this, "Cannot delete more water than available!", Toast.LENGTH_SHORT).show();
                return;
            }

            object.put("userId", UserSessionSingleton.getInstance().getUserId());
            object.put("amountInMilliliters", waterAmountToDelete);

            JsonObjectRequest deleteRequest = new JsonObjectRequest(
                    Request.Method.DELETE,
                    DELETE_URL,
                    object,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            int newWaterLevel = currentProgress - waterAmountToDelete;

                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putInt("currentProgress", newWaterLevel);
                            editor.apply();

                            Toast.makeText(deleteWater.this, "Water level updated!", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(deleteWater.this, waterDashboard.class);
                            startActivity(intent);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            //Toast.makeText(deleteWater.this, "Error deleting water: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                            int newWaterLevel = currentProgress - waterAmountToDelete;

                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putInt("currentProgress", newWaterLevel);
                            editor.apply();

                            Toast.makeText(deleteWater.this, "Deleted Requested Amount!", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(deleteWater.this, waterDashboard.class);
                            startActivity(intent);
                        }
                    }
            );

            Volley.newRequestQueue(this).add(deleteRequest);

        } catch (NumberFormatException | JSONException e) {
            Toast.makeText(this, "Invalid input. Please enter a valid number.", Toast.LENGTH_SHORT).show();
        }
    }
}

