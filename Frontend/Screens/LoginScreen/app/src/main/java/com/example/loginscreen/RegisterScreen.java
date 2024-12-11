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

/**
 * Implements a register screen that allows the user to create an account, the account will be stored in
 * a database, as long as all information is accurate and not already present in the database.
 */
public class RegisterScreen extends AppCompatActivity {

    Button register, btlogin; //Initializes the buttons for the register page
    TextView regtitle, fnametext, lnametext, usertext, passtext, emailtext; //Initializes the textviews for the page.
    EditText fnameEdit, lnameedit, useredit, passedit, emailedit; //Initializes the edittext for the page.
    String fname, lname, user, pass, email; //Initializes the string variables through the editText.

    //Initializes the postman server, doing this for now until the first table is complete
    //GIT WORKS, Just Need to work with Backend to Setup.
    //public static final String URL_POST_REQ = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/user";
    public static final String URL_POST_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/users/register";

    /**
     * Creates the page that we see on screen by using the savedInstanceState to reload UI if needed, aswell as
     * initializing views with the layout to ensure that everything looks correct on screen.
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_screen);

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


        btlogin.setOnClickListener(new View.OnClickListener() {

            /**
             * When the user clicks the login button, it returns the user to the login screen.
             * @param v the current view.
             */
            @Override
             public void onClick(View v) {
                Intent intent = new Intent(RegisterScreen.this, LoginScreen.class);
                startActivity(intent);
            }
        });


        register.setOnClickListener(new View.OnClickListener() {

            /**
             * When the user clicks register, the file will ensure that everything has a value and that
             * the value is not repeated.
             * @param V
             */
            @Override
            public void onClick(View V) {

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
                    UserSessionSingleton.getInstance().setUsername(user);
                    postRequest();
                }

            }
        });
    }

    /**
     * Creates a post request that posts your account to the server database when the account is
     * successfully created, and brings you to the dashboard upon registration
     */
    private void postRequest() {
        StringRequest request = new StringRequest(
                Request.Method.POST,
                URL_POST_REQ,
                new Response.Listener<String>() {

                    /**
                     * Prints out the response if the Account is successfully created.
                     * @param response
                     */
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(getApplicationContext(), "Account Successfully Created", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(RegisterScreen.this, Dashboard.class);
                        startActivity(intent);
                    }
                },
                new Response.ErrorListener() {
                    /**
                     * prints out the error if there is an error creating the account
                     * @param error
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Error Making your Account: " + error.getMessage(), Toast.LENGTH_LONG).show();
                        error.printStackTrace();
                    }
                }
        ) {
            /**
             * gets the parameters of the values in the String Request.
             * @return
             */
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("firstName", fname);
                params.put("lastName", lname);
                params.put("username", user);
                params.put("password", pass);
                params.put("email", email);
                return params;
            }

            /**
             * gets the headers of the string request.
             * @return headers.
             * @throws AuthFailureError error if header is not authenticated.
             */
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/x-www-form-urlencoded");

                return headers;
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
    }
}




