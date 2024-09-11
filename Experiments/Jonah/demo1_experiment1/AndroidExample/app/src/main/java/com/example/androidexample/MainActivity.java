package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private TextView messageText, usernameText, passwordText;   // define message textview variable
    private EditText editUsername, editPassword; //creates the variables for EditText class.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /*
        Creates the text elements of the homescreen.
         */
        messageText = findViewById(R.id.main_msg_txt);      // link to message textview in the Main activity XML
        messageText.setText("Create an Account to join waitlist");
        usernameText = findViewById(R.id.main_username_txt);
        usernameText.setText("Username:");
        editUsername = findViewById(R.id.usr);
        editUsername.setText("Enter Username Here");
        passwordText = findViewById(R.id.main_password_txt);
        passwordText.setText("Password:");
        editPassword = findViewById(R.id.passwordEdit);
        editPassword.setText("Enter Password Here");







    }
}