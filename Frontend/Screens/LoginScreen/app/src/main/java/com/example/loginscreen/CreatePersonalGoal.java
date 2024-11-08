package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.ListView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import androidx.appcompat.app.AppCompatActivity;

public class CreatePersonalGoal extends AppCompatActivity {

    private EditText cals, fat, protein, carbs;
    private Button create, goBack;

    private String GOAL_POST_URL = "";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.create_goal);

        initialize();


        create.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(cals.getText().toString().isEmpty() ||
                fat.getText().toString().isEmpty() ||
                protein.getText().toString().isEmpty() ||
                carbs.getText().toString().isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please make sure every field is not empty", Toast.LENGTH_LONG).show();
                } else {
                    try {
                        postGoal();
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(CreatePersonalGoal.this, Dashboard.class));
            }
        });


    }



    private void postGoal() throws JSONException {
        JSONObject goalObj = new JSONObject();
        goalObj.put("calorieGoal", Integer.parseInt(cals.getText().toString()));
        goalObj.put("proteinGoal", Integer.parseInt(protein.getText().toString()));
        goalObj.put("carbGoal", Integer.parseInt(carbs.getText().toString()));
        goalObj.put("fatGoal", Integer.parseInt(fat.getText().toString()));

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                GOAL_POST_URL,
                goalObj,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(getApplicationContext(), "Goal successfully created", Toast.LENGTH_LONG).show();
                        Log.d("Volley Response: ", response.toString());
                        startActivity(new Intent(CreatePersonalGoal.this, Dashboard.class));
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Voley Response: ", error.toString());
                    }
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("calorieGoal", cals.getText().toString());
                params.put("proteinGoal", protein.getText().toString());
                params.put("carbGoal", carbs.getText().toString());
                params.put("fatGoal", fat.getText().toString());

                return params;
            }

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/x-www-form-urlencoded");

                return headers;
            }


        };
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
    }

    private void initialize() {
        cals = findViewById(R.id.caloriesInput);
        fat = findViewById(R.id.fatInput);
        protein = findViewById(R.id.proteinInput);
        carbs = findViewById(R.id.carbsInput);

        create = findViewById(R.id.createButton);
        goBack = findViewById(R.id.backButton);
    }








}
