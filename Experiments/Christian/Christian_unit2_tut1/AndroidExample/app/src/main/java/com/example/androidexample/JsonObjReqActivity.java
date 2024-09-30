package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;


import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JsonObjReqActivity extends AppCompatActivity {

    private Button btnJsonObjReq;
    private TextView msgResponse, intResponse, stringResponse, jsonResponse;
    private Button btnBack;

    private static final String URL_JSON_OBJECT = "https://jsonplaceholder.typicode.com/users/1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_obj_req);

        btnJsonObjReq = findViewById(R.id.btnJsonObj);
        msgResponse = findViewById(R.id.msgResponse);
        intResponse = findViewById(R.id.intResponse);
        stringResponse = findViewById(R.id.stringResponse);
        jsonResponse = findViewById(R.id.jsonResponse);
        btnBack = findViewById(R.id.btnGoBack);



        btnJsonObjReq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeJsonObjReq();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(JsonObjReqActivity.this, MainActivity.class));
            }
        });
    }

    /**
     * Making json object request
     */
    private void makeJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_JSON_OBJECT,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onResponse(JSONObject response) {
                        // How to get from a nested JSON
                        Log.d("Volley Response", response.toString());
                        try {
                            JSONObject address = response.getJSONObject("address");
                            String street = address.getString("street");
                            String suite = address.getString("suite");

                            msgResponse.setText("Street: " + street + "\nSuite: " + suite);
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                        // How to get an int from JSON

                        try {
                            int id = response.getInt("id");

                            intResponse.setText(Integer.toString(id));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                        // How to get a string from JSON
                        try {
                            stringResponse.setText(response.getString("username"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                        // How to get whole JSON object
                        jsonResponse.setText(response.toString());


                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}