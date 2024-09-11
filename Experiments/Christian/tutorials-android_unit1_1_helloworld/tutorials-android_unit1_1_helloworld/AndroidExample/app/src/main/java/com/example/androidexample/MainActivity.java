package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private TextView messageText, email_txt, password_txt;   // define message textview variable
    private EditText emailAddress, password;
    private Button button;
    private boolean psClicked, emClicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /* initialize UI elements */
        messageText = findViewById(R.id.main_msg_txt);      // link to message textview in the Main activity XML
        messageText.setText("Hello World... Now enter your info");

        email_txt = findViewById(R.id.enter_email_txt);
        email_txt.setText("Enter Email Here:");

        emailAddress = findViewById(R.id.emailAddress);     // Edit text allows for the user to input, this is specifically for emails
        emailAddress.setText("Ex: cordaz@iastate.edu");


        password_txt = findViewById(R.id.enter_password_txt);
        password_txt.setText("Enter Password Here:");

        password = findViewById(R.id.password);
        password.setText("12345");


        /*
        // When you first double click on editable text examples will disappear
        emailAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(!emClicked) {
                    emailAddress.setText(" ");
                    emClicked = true;
                }
            }
        });
        */

        // This is more efficient, makes the change when the user first clicks instead of requiring double click
        emailAddress.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if(b && !emClicked) {
                    emailAddress.setText(" ");
                    emClicked = true;
                }
            }
        });


        password.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if(b && !psClicked) {
                    password.setText("");
                    psClicked = true;
                }
            }
        });



    }
}