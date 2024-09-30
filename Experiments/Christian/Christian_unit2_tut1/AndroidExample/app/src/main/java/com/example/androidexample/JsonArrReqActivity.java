package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class JsonArrReqActivity extends AppCompatActivity {

    private Button btnJsonArrReq;
    private TextView msgResponse, resp, num;
    private Button btnBack;

    private static final String URL_JSON_ARRAY = "https://jsonplaceholder.typicode.com/users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_arr_req);

        btnJsonArrReq = findViewById(R.id.btnJsonArr);
        msgResponse = findViewById(R.id.msgResponse);
        resp = findViewById(R.id.stringResponse);
        num = findViewById(R.id.intResponse);
        btnBack = findViewById(R.id.btnGoBack);

        btnJsonArrReq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeJsonArrayReq();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(JsonArrReqActivity.this, MainActivity.class));
            }
        });
    }

    /**
     * Making json array request
     * */
    private void makeJsonArrayReq() {
        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_JSON_ARRAY,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response", response.toString());
                       // msgResponse.setText(response.toString());

                        // How to get spec JSON from list at an index
                        try {
                            resp.setText(response.get(1).toString());
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                        // How to access specific JSON field from the index

                        try {
                            JSONObject json = response.getJSONObject(1);
                            msgResponse.setText(json.getString("username"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                        // How to access integer from the specific JSON from index
                        try {
                            JSONObject json1 = response.getJSONObject(1);
                            int id = json1.getInt("id");
                            num.setText(Integer.toString(id));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
    }
}