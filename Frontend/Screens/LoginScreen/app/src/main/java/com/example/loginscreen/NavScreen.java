package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;

public class NavScreen extends AppCompatActivity implements View.OnClickListener {

    Button dash, login, reg, del, profile;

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
        int id = v.getId();
        if (id == R.id.dashboard) {
            startActivity(new Intent(NavScreen.this, Dashboard.class));
        } else if (id == R.id.login) {
            startActivity(new Intent(NavScreen.this, LoginScreen.class));
        } else if (id == R.id.register) {
            startActivity(new Intent(NavScreen.this, RegisterScreen.class));
        } else if (id == R.id.delete) {
            startActivity(new Intent(NavScreen.this, DeleteUser.class));
        } else if (id == R.id.profile) {
            startActivity(new Intent(NavScreen.this, UserInfo.class));
        }
    }



}
