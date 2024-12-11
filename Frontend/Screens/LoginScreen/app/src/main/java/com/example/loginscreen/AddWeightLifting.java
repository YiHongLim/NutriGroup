package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class AddWeightLifting extends AppCompatActivity {

    private EditText name, sets, reps, weight;
    private Button goBack, addWeight;
    private String POST_URL = "http://coms-3090-071.class.las.iastate.edu:8080/weightlifting/user/" + UserSessionSingleton.getInstance().getUserId();

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_weight);
        intiialize();

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AddWeightLifting.this, WorkoutTracker.class));
            }
        });


        addWeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(name.getText().toString().isEmpty() ||
                sets.getText().toString().isEmpty() ||
                reps.getText().toString().isEmpty() ||
                weight.getText().toString().isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please fill in all prompts.", Toast.LENGTH_LONG).show();

                } else {
                    JSONObject jsonObject = new JSONObject();
                    try {
                        jsonObject.put("name", name.getText().toString());
                        jsonObject.put("sets", Integer.parseInt(sets.getText().toString()));
                        jsonObject.put("reps", Integer.parseInt(reps.getText().toString()));
                        jsonObject.put("weight", Integer.parseInt(weight.getText().toString()));
                        jsonObject.put("workout", JSONObject.NULL);
                        postWeight(jsonObject);

                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });




    }


    private void postWeight(JSONObject jsonObject) {
        StringRequest request = new StringRequest(
                Request.Method.POST,
                POST_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("Volley Response: ", response);
                        Toast.makeText(getApplicationContext(), "Weightlift Added to Tracker", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(AddWeightLifting.this, WorkoutTracker.class));
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error: ", error.toString());
                        Log.d("JSON Request", jsonObject.toString());
                        Toast.makeText(getApplicationContext(), "Error has occured", Toast.LENGTH_LONG).show();
                    }
                }
        ){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<>();
                // Set Content-Type header to indicate you're sending JSON
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                return jsonObject.toString().getBytes(StandardCharsets.UTF_8); // Convert the JSON body to byte array
            }
        };

        // Add the request to the Volley request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);

    }


    private void intiialize() {
        name = findViewById(R.id.name_input);
        sets = findViewById(R.id.sets_input);
        reps = findViewById(R.id.reps_input);
        weight = findViewById(R.id.weight_input);

        goBack = findViewById(R.id.go_back_button);
        addWeight = findViewById(R.id.add_set_button);
    }


}
