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

    private String GOAL_POST_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/postgoal";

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
                        Log.e("Volley Response: ", error.toString());
                        Toast.makeText(getApplicationContext(), "Failed to create goal", Toast.LENGTH_LONG).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };

        // Add the request to the queue
        Volley.newRequestQueue(getApplicationContext()).add(request);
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
