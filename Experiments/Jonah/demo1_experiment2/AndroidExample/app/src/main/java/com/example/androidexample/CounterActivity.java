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
    private Button multiplyButton; //establishes a multiplication button variable
    private Button oneButton; //establishes a button for the number 1
    private Button twoButton; //establishes a button for the number 2
    private Button threeButton; //establishes a button for the number 3
    private Button fourButton; //establishes a button for the number 4
    private Button fiveButton; //establishes a button for the number 5
    private Button sixButton; //establishes a button for the number 6
    private Button sevenButton; //establishes a button for the number 7
    private Button eightButton; //establishes a button for the number 8
    private Button nineButton; //establishes a button for the number 9

    private int sum = 0;    // counter variable to calculate the final result.
    private int currentOperand = 0; // variable to store the current operand
    private String currentOperation = ""; // variable to store the current operation

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counter);

        /* initialize UI elements, in this case, buttons */
        numberTxt = findViewById(R.id.number);
        addButton = findViewById(R.id.counter_increase_btn);
        subtractButton = findViewById(R.id.counter_decrease_btn);
        multiplyButton = findViewById(R.id.multiplyButton);
        divideButton = findViewById(R.id.divideButton);
        enterButton = findViewById(R.id.enterButton);
        backButton = findViewById(R.id.counter_back_btn);
        oneButton = findViewById(R.id.button1);
        twoButton = findViewById(R.id.button2);
        threeButton = findViewById(R.id.button3);
        fourButton  = findViewById(R.id.button4);
        fiveButton = findViewById(R.id.button5);
        sixButton = findViewById(R.id.button6);
        sevenButton = findViewById(R.id.button7);
        eightButton = findViewById(R.id.button8);
        nineButton = findViewById(R.id.button9);

        /* when addition butt0n is pressed, set current operation to addition */
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "+";
                currentOperand = sum;
                numberTxt.setText(String.valueOf(sum));
                sum = 0;

            }
        });

        /* when subtraction button is pressed, set current operation to subtraction */
        subtractButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "-";
                currentOperand = sum;
                numberTxt.setText(String.valueOf(sum));
                sum = 0;

            }
        });

        /* when the multiply button is pressed, set current operation to multiplication */
        multiplyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "*";
                currentOperand = sum;
                numberTxt.setText(String.valueOf(sum));
                sum = 0;

            }
        });

        /* when the divide button is pressed, set current operation to division */
        divideButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "/";
                currentOperand = sum;
                numberTxt.setText(String.valueOf(sum));
                sum = 0;

            }
        });

        /* when a number button is pressed, update the sum and display it */
        oneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 1;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        twoButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 2;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        threeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 3;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        fourButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 4;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        fiveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 5;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        sixButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 6;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        sevenButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 7;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        eightButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 8;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        nineButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sum = sum * 10 + 9;
                numberTxt.setText(String.valueOf(sum));
            }
        });

        /* when the enter button is pressed, perform the current operation */
        enterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switch (currentOperation) {
                    case "+":
                        sum = currentOperand + sum;
                        break;
                    case "-":
                        sum = currentOperand - sum;
                        break;
                    case "*":
                        sum = currentOperand * sum;
                        break;
                    case "/":
                        sum = currentOperand / sum;
                }
                numberTxt.setText(String.valueOf(sum));
                currentOperation = "";
            }
        });

        /* when the back button is pressed, switch back to MainActivity */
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
