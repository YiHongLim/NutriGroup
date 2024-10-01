package com.example.loginscreen;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;


import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;



import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    Button login;
    EditText username, password;
    Boolean userClicked = false;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the content view to main
        setContentView(R.layout.activity_main);
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        login = findViewById(R.id.loginButton);


        // When the user first clicks the username EditText field, it clears
        username.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if(!userClicked) {
                    username.setText("");
                }
            }
        });

        // Set on click listener for login button, create GET methods.





    }






}