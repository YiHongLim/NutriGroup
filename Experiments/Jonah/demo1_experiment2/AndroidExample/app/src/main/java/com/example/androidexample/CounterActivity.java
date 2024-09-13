package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class CounterActivity extends AppCompatActivity {

    private TextView numberTxt; // define number textview variable
    private Button addButton; // define increase button variable
    private Button subtractButton; // define decrease button variable
    private Button backButton;// define back button variable
    private Button divideButton; //defines a divide button variable
    private Button enterButton; //establishes an enter button variable.
    private Button multiplyButton;
    private Button oneButton;
    private Button twoButton;
    private Button threeButton;
    private Button fourButton;
    private Button fiveButton;
    private Button sixButton;
    private Button sevenButton;
    private Button eightButton;
    private Button nineButton;

    private int sum = 0;    // counter variable to calculate the final result.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counter);

        /* initialize UI elements */
        numberTxt = findViewById(R.id.number);
        addButton = findViewById(R.id.counter_increase_btn);
        subtractButton = findViewById(R.id.counter_decrease_btn);
        backButton = findViewById(R.id.counter_back_btn);

        /* when increase btn is pressed, counter++, reset number textview */
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numberTxt.setText(String.valueOf(++sum));
            }
        });

        /* when decrease btn is pressed, counter--, reset number textview */
        subtractButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                numberTxt.setText(String.valueOf(--sum));
            }
        });


        /* when back btn is pressed, switch back to MainActivity */
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CounterActivity.this, MainActivity.class);
                intent.putExtra("NUM", String.valueOf(sum));  // key-value to pass to the MainActivity
                startActivity(intent);
            }
        });

    }
}