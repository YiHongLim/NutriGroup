package com.example.loginscreen;


import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;

import android.os.Bundle;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


import android.util.Log;
import android.view.View;
import android.widget.Switch;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;



import android.view.Menu;
import android.view.MenuItem;

public class EditUserInfo extends AppCompatActivity {

    ImageView bannerImg, profileImg;

    EditText editUsername, editFull, editDisc, editEmail, editPassword;
    TextView username, fullName, description, email, password;
    Button confirm;

    public static final String URL_GET_REQ ="https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io//info?id=1";

    public static final String URL_PUT_REQ ="https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/info?id=1";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.edit_user_info);
        // initialize helper for better organization due to number of elements
        initialize();



        makeJsonObjReq();






        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // JSON Obj for post


                makeJsonObjPut();

                startActivity(new Intent(EditUserInfo.this, UserInfo.class));
            }
        });









    }

    private void makeJsonObjPut () {

        JSONObject putData = new JSONObject();
        try {
            putData.put("username", editUsername.getText().toString());
            putData.put("email", editEmail.getText().toString());
            putData.put("password", editPassword.getText().toString());
            putData.put("full_name", editFull.getText().toString());
            putData.put("description", editDisc.getText().toString());

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(


                Request.Method.PUT,
                URL_PUT_REQ,
                putData,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle the response
                        Log.d("VolleyResponse", response.toString());
                        Toast.makeText(getApplicationContext(), "Response: " + response.toString(), Toast.LENGTH_LONG).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle the error
                        Log.e("VolleyError", error.toString());
                        Toast.makeText(getApplicationContext(), "Error: " + error.toString(), Toast.LENGTH_LONG).show();
                    }
                }
        ){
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
        Volley.newRequestQueue(this).add(jsonObjectRequest);
    }

    // Get Method
    private void makeJsonObjReq () {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_REQ,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            editUsername.setText(response.getString("username"));
                            editDisc.setText(response.getString("description"));
                            editEmail.setText(response.getString("email"));
                            editFull.setText(response.getString("full_name"));
                            editPassword.setText(response.getString("password"));


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Make Request Failed", Toast.LENGTH_LONG).show();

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

        // Need to remember to add this every time
        Volley.newRequestQueue(this).add(jsonObjReq);


    };



    protected void initialize() {
        bannerImg = findViewById(R.id.banner_image);
        editUsername = findViewById(R.id.username_edit);
        editDisc = findViewById(R.id.description_edit);
        editEmail = findViewById(R.id.email_edit);
        editPassword = findViewById(R.id.password_edit);
        editFull = findViewById(R.id.name_edit);
        confirm = findViewById(R.id.confirm_button);
    }



}
