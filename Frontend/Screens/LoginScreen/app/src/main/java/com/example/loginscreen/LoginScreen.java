package com.example.loginscreen;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;

import android.os.Bundle;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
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


import android.util.Log;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;



import android.view.Menu;
import android.view.MenuItem;

public class LoginScreen extends AppCompatActivity {

    Button login;
    Button signUp;
    Button delete;
    Button testing;
    EditText username, password;
    Boolean userClicked = false;
    String reqUsername, reqPassword, enteredUser, enteredPass;
    TextView user, pass, user1, pass1;

    private String URL_GET_REQ = "ws://coms-3090-071.class.las.iastate.edu:8080/chat/username";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the content view to main
        setContentView(R.layout.activity_main);
        username = (EditText) findViewById(R.id.username);
        password = (EditText) findViewById(R.id.password);
        login = (Button) findViewById(R.id.loginButton);
        signUp = (Button) findViewById(R.id.registerButton);
        delete = (Button) findViewById(R.id.deleteButton);
        testing = (Button) findViewById(R.id.testing);

        // uncomment to test tracking user and pass
        user = (TextView) findViewById(R.id.user);
        pass = (TextView) findViewById(R.id.pass);
        user1 = (TextView) findViewById(R.id.user1);
        pass1 = (TextView) findViewById(R.id.pass1);


        // When the user first clicks the username EditText field, it clears
        username.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (!userClicked) {
                    username.setText("");
                    userClicked = true;
                }
            }
        });

        //When the user clicks on the register button, it will send them to the register page
        signUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View V) {
                Intent intent = new Intent(LoginScreen.this, RegisterScreen.class);
                startActivity(intent);
            }

        });

        testing.setOnClickListener(new View.OnClickListener() {
                                       @Override
                                       public void onClick(View V) {
                                           Intent intent = new Intent(LoginScreen.this, Dashboard.class);
                                           startActivity(intent);
                                       }
                                   });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View V) {
                Intent intent = new Intent(LoginScreen.this, DeleteUser.class);
                startActivity(intent);
            }
        });



        // Make json obj req when clicked
        login.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                enteredUser = username.getText().toString();
                enteredPass = password.getText().toString();

                if(enteredUser.isEmpty() || !userClicked) {
                    Toast.makeText(getApplicationContext(), "Please enter a Username", Toast.LENGTH_LONG).show();
                } else if(enteredPass.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter a password", Toast.LENGTH_LONG).show();
                }
                // uncomment to test
                /*
                else {
                    user.setText(enteredUser);
                    pass.setText(enteredPass);
                }
                */
                //uncomment to function
                else {

                    makeJsonObjReq();

                }
            }
        });
    }

    // Set on click listener for login button, create GET methods.
    private void makeJsonObjReq () {
        String usernameParam = enteredUser;
        String passwordParam = enteredPass;
        URL_GET_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/users/login?username=" + usernameParam + "&password=" + passwordParam;

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_REQ,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {

                              reqUsername = response.getString("username");
                              reqPassword = response.getString("password");
                              String id = response.getString("id");


                            /**
                             * uncomment to test response text
                             user1.setText(reqUsername);
                             pass1.setText(reqPassword);
                             */
                            if (enteredPass.equals(reqPassword) && enteredUser.equals(reqUsername)) {
                                Toast.makeText(getApplicationContext(), "Login Successful", Toast.LENGTH_LONG).show();
                                //startActivity(new Intent(LoginScreen.this, UserInfo.class));

                                // Set singleton variables to given username and id
                                UserSessionSingleton.getInstance().setUserId(id);
                                UserSessionSingleton.getInstance().setUsername(reqUsername);

                                // pass username/id into dashboard
                                Intent intent = new Intent(LoginScreen.this, NavScreen.class);
                                intent.putExtra("USERID", id);
                                startActivity(intent);
                            } else {
                                Toast.makeText(getApplicationContext(), "Either username or password is incorrect", Toast.LENGTH_LONG).show();
                            }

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

}