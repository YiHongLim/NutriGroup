package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SignupActivity extends AppCompatActivity {

    private EditText usernameEditText;  // define username edittext variable
    private EditText passwordEditText;  // define password edittext variable
    private EditText confirmEditText;   // define confirm edittext variable
    private EditText emailEditText;     //defines email edit variable
    private EditText phoneEditTest;     //defines phone edit variable
    private EditText confirmPhoneText;  // defines phone number confirmation variable
    private EditText confirmEmailText;
    private Button loginButton;         // define login button variable
    private Button signupButton;        // define signup button variable


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        /* initialize UI elements */
        usernameEditText = findViewById(R.id.signup_username_edt);  // link to username edtext in the Signup activity XML
        passwordEditText = findViewById(R.id.signup_password_edt);  // link to password edtext in the Signup activity XML
        confirmEditText = findViewById(R.id.signup_confirm_edt);    // link to confirm edtext in the Signup activity XML
        loginButton = findViewById(R.id.signup_login_btn);    // link to login button in the Signup activity XML
        signupButton = findViewById(R.id.signup_signup_btn);  // link to signup button in the Signup activity XML
        emailEditText = findViewById(R.id.signup_email_edt); //link to email edit text.
        confirmEmailText = findViewById(R.id.signup_confirm_email_edt); //link to email confirm edit text.
        phoneEditTest = findViewById(R.id.signup_phone_edt); //link to phone edit text.
        confirmPhoneText = findViewById(R.id.signup_confirm_phone_edt); //link to confirm phone edit text.

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when login button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);  // go to LoginActivity
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* grab strings from user inputs */
                String username = usernameEditText.getText().toString();
                String password = passwordEditText.getText().toString();
                String phoneNumber = phoneEditTest.getText().toString();
                String email = emailEditText.getText().toString();
                String confirm = confirmEditText.getText().toString();
                String confirmEmail = confirmEmailText.getText().toString();
                String confirmPhone = confirmPhoneText.getText().toString();

                if (password.equals(confirm)){
                    Toast.makeText(getApplicationContext(), "Successfully Signed up for Hamell Newspaper", Toast.LENGTH_LONG).show();
                }
                else {
                    Toast.makeText(getApplicationContext(), "Password don't match", Toast.LENGTH_LONG).show();
                }

                if (phoneNumber.equals(confirmPhone)){
                    Toast.makeText(getApplicationContext(), "Successfully Signed up for Hamell Newspaper", Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(getApplicationContext(), "Phone numbers don't match", Toast.LENGTH_LONG).show();
                }

                if(email.equals(confirmEmail)){
                    Toast.makeText(getApplicationContext(), "Successfully Signed up for Hamell Newspaper", Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(getApplicationContext(), "Email address does not match", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}