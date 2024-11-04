package com.example.loginscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class UserInfo extends AppCompatActivity {

    ImageView bannerImg, profileImg;

    TextView username, fullName, description, email, password;
    Button edit, goBack, post;
    private String id = "";

    //public static final String URL_GET_REQ ="https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io//user?id=1";
    public String URL_GET_REQ = "";
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.user_info);
        // initialize helper for better organization due to number of elements

        initialize();

        makeJsonObjReq();



        edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(UserInfo.this, EditUserInfo.class);
                intent.putExtra("USERID", id);
                startActivity(intent);
            }
        });

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UserInfo.this, NavScreen.class));
            }
        });

        post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UserInfo.this, AddPost.class));
            }
        });

    }

    private void makeJsonObjReq () {
        URL_GET_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/users/1";
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_REQ,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            username.setText(response.getString("username"));
                            password.setText(response.getString("password"));
                            description.setText(response.getString("description"));
                            fullName.setText(response.getString("firstName") + " " + response.getString("lastName") );
                            email.setText(response.getString("email"));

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
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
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

    private void initialize() {
        bannerImg = findViewById(R.id.banner_image);
        profileImg = findViewById(R.id.profile_picture);
        edit = findViewById(R.id.edit_button);
        username = findViewById(R.id.username_text);
        password = findViewById(R.id.password_text);
        description = findViewById(R.id.description_text);
        fullName = findViewById(R.id.name_text);
        email = findViewById(R.id.email_text);
        goBack = findViewById(R.id.goBack);
        post = findViewById(R.id.add_post);

    }





}