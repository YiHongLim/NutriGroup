package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private TextView messageText;   // define message textview variable
    private TextView usernameText;  // define username textview variable
    private Button loginButton;     // define login button variable
    private Button signupButton;    // define signup button variable
    private Button aboutButton; //defines aboutButton Variable
    private ImageView cartiPicture; //defines carti picture used in mainActivity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /* initialize UI elements */
        messageText = findViewById(R.id.main_msg_txt);      // link to message textview in the Main activity XML
        usernameText = findViewById(R.id.main_username_txt);// link to username textview in the Main activity XML
        loginButton = findViewById(R.id.main_login_btn);    // link to login button in the Main activity XML
        signupButton = findViewById(R.id.main_signup_btn);  // link to signup button in the Main activity XML
        aboutButton = findViewById(R.id.main_aboutus_btn); //link to about us button in the Main activity XML
        cartiPicture = findViewById(R.id.cartiimage);

        /* extract data passed into this activity from another activity */
        Bundle extras = getIntent().getExtras();
        if(extras == null) {
            messageText.setText("Hamell Newspaper");
            usernameText.setVisibility(View.INVISIBLE);// set username text invisible initially
            cartiPicture.setVisibility(View.INVISIBLE);//sets the carti image to invisible
        } else {
            messageText.setText("Welcome to Hamell Newspaper");
            usernameText.setText("Playboi Carti drops first single 'All Red' in 4 years"); //places the carti text underneath the image.
            loginButton.setVisibility(View.INVISIBLE);              // set login button invisible
            signupButton.setVisibility(View.INVISIBLE);             // set signup button invisible
            cartiPicture.setVisibility(View.VISIBLE);               //sets the carti picture to visible
        }

        /* click listener on login button pressed */
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when login button is pressed, use intent to switch to Login Activity */
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        /* click listener on signup button pressed */
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* when signup button is pressed, use intent to switch to Signup Activity */
                Intent intent = new Intent(MainActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });

        aboutButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v){
                messageText.setText("We are Hamell Newspaper, the Number One newspaper for all things music, video games, and more, please check back for weekly updates!");
                loginButton.setVisibility(View.VISIBLE); // set login button invisible
                signupButton.setVisibility(View.VISIBLE);// set signup button invisible
                cartiPicture.setVisibility(View.INVISIBLE);
                usernameText.setVisibility(View.INVISIBLE);
            }
        });
    }
}