package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;

public class NavScreen extends AppCompatActivity implements View.OnClickListener {

    Button dash, login, reg, del, profile;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.nav_screen);

        dash = findViewById(R.id.dashboard);
        login = findViewById(R.id.login);
        reg = findViewById(R.id.register);
        del = findViewById(R.id.delete);
        profile = findViewById(R.id.profile);

        dash.setOnClickListener(this);
        login.setOnClickListener(this);
        reg.setOnClickListener(this);
        profile.setOnClickListener(this);
        del.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        // Retrieve the USERID passed from the previous screen
        Bundle extras = getIntent().getExtras();
        assert extras != null;
        userId = extras.getString("USERID");

        int id = v.getId();
        Intent intent = null;

        if (id == R.id.dashboard) {
            intent = new Intent(NavScreen.this, Dashboard.class);
        } else if (id == R.id.login) {
            intent = new Intent(NavScreen.this, LoginScreen.class);
        } else if (id == R.id.register) {
            intent = new Intent(NavScreen.this, RegisterScreen.class);
        } else if (id == R.id.delete) {
            intent = new Intent(NavScreen.this, DeleteUser.class);
        } else if (id == R.id.profile) {
            intent = new Intent(NavScreen.this, UserInfo.class);
        }

        // Check if an intent was created and put the USERID as an extra before starting the activity
        if (intent != null) {
            intent.putExtra("USERID", userId); // Pass the USERID to the next activity
            startActivity(intent);
        }
    }




}
