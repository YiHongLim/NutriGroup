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
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;


public class RegisterScreen extends AppCompatActivity {

    Button register, btlogin; //Initializes the buttons for the register page
    TextView regtitle, fnametext, lnametext, usertext, passtext, emailtext; //Initializes the textviews for the page.
    EditText fnameEdit, lnameedit, useredit, passedit, emailedit; //Initializes the edittext for the page.
    String fname, lname, user, pass, email; //Initializes the string variables through the editText.

    //Initializes the postman server, doing this for now until the first table is complete
    //GIT WORKS, Just Need to work with Backend to Setup.
    public static final String URL_POST_REQ = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/user";
    //public static final String URL_POST_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/register";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_screen); //Sets the screen to register screen

        //Initializes the Buttons for the screen
        btlogin = findViewById(R.id.backToLoginButton);
        register = findViewById(R.id.signupButton);

        //Initializes the Text for the textview
        regtitle = findViewById(R.id.registrationTitle);
        fnametext = findViewById(R.id.firstNameLabel);
        lnametext = findViewById(R.id.lastNameLabel);
        usertext = findViewById(R.id.usernameLabel);
        passtext = findViewById(R.id.passwordLabel);
        emailtext = findViewById(R.id.emailLabel);

        //Initializes the Text for editText
        fnameEdit = findViewById(R.id.firstNameInput);
        lnameedit = findViewById(R.id.lastNameInput);
        useredit = findViewById(R.id.usernameInput);
        passedit = findViewById(R.id.passwordInput);
        emailedit = findViewById(R.id.emailInput);

        //When the user clicks the back to login menu, it brings them back to the login
        btlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterScreen.this, LoginScreen.class);
                startActivity(intent);
            }
        });

        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View V) {
                //Converts all values to a string.

                fname = fnameEdit.getText().toString();
                lname = lnameedit.getText().toString();
                user = useredit.getText().toString();
                pass = passedit.getText().toString();
                email = emailedit.getText().toString();

                //checks to make sure all values are in place, and that they are abiding to the rules.
                if (fname.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter a First Name", Toast.LENGTH_LONG).show();
                } else if (lname.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter a Last Name", Toast.LENGTH_LONG).show();
                } else if (user.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter a Username", Toast.LENGTH_LONG).show();
                } else if (pass.isEmpty() || pass.length() < 8) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid Password", Toast.LENGTH_LONG).show();
                } else if (email.isEmpty() || !email.contains("@")) {
                    Toast.makeText(getApplicationContext(), "Please enter a valid email", Toast.LENGTH_LONG).show();
                } else {
                    postRequest();
                }

            }
        });
    }

    private void postRequest() {
        // Converts the input into a JSONObject.
        JSONObject postBody = new JSONObject();
        try {
            postBody.put("firstName",fname);
            postBody.put("lastName", lname);
            postBody.put("username", user);
            postBody.put("password", pass);
            postBody.put("emailaddress", email);
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Error creating JSON request", Toast.LENGTH_SHORT).show();
            return;  // Exit method if an exception occurs
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                URL_POST_REQ,
                postBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(getApplicationContext(), "Account Successfully Created", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(RegisterScreen.this, NavScreen.class);
                        startActivity(intent);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Error Making your Account: " + error.getMessage(), Toast.LENGTH_LONG).show();
                        error.printStackTrace();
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

        // Adding request to the request queue (Always do this)
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
    }
}