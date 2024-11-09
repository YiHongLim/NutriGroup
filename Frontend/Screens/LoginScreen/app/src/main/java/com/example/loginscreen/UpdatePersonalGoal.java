package com.example.loginscreen;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.content.Intent;
import android.os.Bundle;
import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
public class UpdatePersonalGoal extends AppCompatActivity {

    private EditText cals, fat, protein, carbs;
    private Button goBack, update;

    //private String PUT_GOAL_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/updateGoal";
    private String PUT_GOAL_URL = "http://coms-3090-071.class.las.iastate.edu:8080/users/" + UserSessionSingleton.getInstance().getUserId() + "/personalGoals";
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.update_personal_goal);

        initialize();

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UpdatePersonalGoal.this, Dashboard.class));
            }
        });


        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(cals.getText().toString().isEmpty() ||
                        fat.getText().toString().isEmpty() ||
                        protein.getText().toString().isEmpty() ||
                        carbs.getText().toString().isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please make sure every field is not empty", Toast.LENGTH_LONG).show();
                } else {
                    try {
                        updateGoal();
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        });

    }


    private void updateGoal() throws JSONException {
        JSONObject putData = new JSONObject();

        putData.put("calorieGoal", Integer.parseInt(cals.getText().toString()));
        putData.put("proteinGoal", Integer.parseInt(protein.getText().toString()));
        putData.put("carbGoal", Integer.parseInt(carbs.getText().toString()));
        putData.put("fatGoal", Integer.parseInt(fat.getText().toString()));

        StringRequest stringRequest = new StringRequest(
                Request.Method.PUT,
                PUT_GOAL_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("Volley Response", response);
                        Toast.makeText(getApplicationContext(), "Updated Goals", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(UpdatePersonalGoal.this, Dashboard.class));
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Update Failed", Toast.LENGTH_LONG).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                return putData.toString().getBytes();
            }
        };

        Volley.newRequestQueue(getApplicationContext()).add(stringRequest);
    }


    private void initialize() {
        cals = findViewById(R.id.caloriesInput);
        fat = findViewById(R.id.fatInput);
        protein = findViewById(R.id.proteinInput);
        carbs = findViewById(R.id.carbsInput);

        goBack = findViewById(R.id.backButton);
        update = findViewById(R.id.updateButton);

    }

}
