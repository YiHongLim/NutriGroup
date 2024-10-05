package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class JsonObjReqActivity extends AppCompatActivity {

    private Button btnJsonObjReq, goBack;
    private TextView tvName, tvEmail, tvPhone, name1, email1, phone1;

    private static final String URL_JSON_OBJECT = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/info?id=1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json_obj_req);

        btnJsonObjReq = findViewById(R.id.btnJsonObj);
        tvName = findViewById(R.id.nameTv);
        tvEmail = findViewById(R.id.emailTv);
        tvPhone = findViewById(R.id.phoneTv);
        goBack = findViewById(R.id.goBack);
        name1 = findViewById(R.id.nameTv1);
        email1 = findViewById(R.id.emailTv1);
        phone1 = findViewById(R.id.phoneTv1);

        btnJsonObjReq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeJsonPutReq();
            }
        });

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(JsonObjReqActivity.this, MainActivity.class));
            }
        });

    }

    /**
     * Making json object request
     */
    private void makeJsonPutReq() {
        // Create JSON object for the request body
        JSONObject putData = new JSONObject();
        try {
            putData.put("name", "New Name");
            putData.put("email", "newemail@example.com");
            putData.put("phone", "123456789");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Create the PUT request
        JsonObjectRequest jsonPutReq = new JsonObjectRequest(
                Request.Method.PUT,
                URL_JSON_OBJECT,  // Use the same URL or a PUT-specific one if required
                putData,  // Pass the JSON object as the body
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse the response
                            String updatedName = response.getString("name");
                            String updatedEmail = response.getString("email");
                            String updatedPhone = response.getString("phone");

                            // Populate the text views with the updated data
                            tvName.setText(updatedName);
                            tvEmail.setText(updatedEmail);
                            tvPhone.setText(updatedPhone);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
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
                HashMap<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };

        // Add the request to the Volley request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonPutReq);
    }



}