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

public class AddCardio extends AppCompatActivity {

    private EditText duration, intensity, name;
    private Button addCardio, goBack;
    private String POST_URL = "";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_cardio);
        initialize();

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // go back to dashboard
                startActivity(new Intent(AddCardio.this, WorkoutTracker.class));
            }
        });

        addCardio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // if any edit text is empty, make a toast
                if(duration.getText().toString().isEmpty() ||
                name.getText().toString().isEmpty() ||
                intensity.getText().toString().isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please make sure you fill in every prompt.", Toast.LENGTH_LONG).show();
                } else {
                    // else means that the fields are entered, call post method.
                    JSONObject jsonObject = new JSONObject();
                    try {
                        jsonObject.put("name", name.getText().toString());
                        jsonObject.put("duration", duration.getText().toString());
                        jsonObject.put("intensity", intensity.getText().toString());
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                    postCardio(jsonObject);
                }
            }
        });

    }


    private void postCardio(JSONObject jsonObject) {
        //POST_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/addcardio";
        POST_URL = "http://coms-3090-071.class.las.iastate.edu:8080/cardio/user/" + UserSessionSingleton.getInstance().getUserId();
        StringRequest request = new StringRequest(
                Request.Method.POST,
                POST_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("Volley Response: ", response);
                        Toast.makeText(getApplicationContext(), "Cardio Added to Tracker", Toast.LENGTH_LONG).show();
                        startActivity(new Intent(AddCardio.this, WorkoutTracker.class));
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error: ", error.toString());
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


    private void initialize() {
        duration = findViewById(R.id.duration_input);
        intensity = findViewById(R.id.intensity_input);
        name = findViewById(R.id.name_input);

        addCardio = findViewById(R.id.add_cardio_button);
        goBack = findViewById(R.id.go_back_button);
    }
}
