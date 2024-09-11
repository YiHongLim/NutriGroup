package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class CounterActivity extends AppCompatActivity {

    private TextView numberTxt; // define number textview variable
    private Button zeroBtn, oneBtn, twoBtn, threeBtn, fourBtn, fiveBtn, sixBtn, sevenBtn, eightBtn, nineBtn; // define increase button variable
    private Button backBtn, addBtn, subBtn, multBtn, divBtn, clearBtn;
    private int counter = 0;    // counter variable
    private boolean opp = false;
    private int first = -1;
    private String operator = " ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counter);

        /* initialize UI elements */
        numberTxt = findViewById(R.id.number);
        zeroBtn = findViewById(R.id.zero_button);
        oneBtn = findViewById(R.id.one_button);
        twoBtn = findViewById(R.id.two_button);
        threeBtn = findViewById(R.id.three_button);
        fourBtn = findViewById(R.id.four_button);
        fiveBtn = findViewById(R.id.five_button);
        sixBtn = findViewById(R.id.six_button);
        sevenBtn = findViewById(R.id.seven_button);
        eightBtn = findViewById(R.id.eight_button);
        nineBtn = findViewById(R.id.nine_button);
        addBtn = findViewById(R.id.add_button);
        subBtn = findViewById(R.id.sub_button);
        divBtn = findViewById(R.id.div_button);
        multBtn = findViewById(R.id.mult_button);
        backBtn = findViewById(R.id.counter_back_btn);
        clearBtn = findViewById(R.id.clear_button);





        /* when increase btn is pressed, counter++, reset number textview */
        zeroBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 0;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 0);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        oneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 1;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 1);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        twoBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 2;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 2);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        threeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 3;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 3);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        fourBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 4;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 4);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        fiveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 5;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 5);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        sixBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 6;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 6);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        sevenBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 7;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 7);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        eightBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 8;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 8);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });

        nineBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!opp) {
                    first = 9;
                    numberTxt.setText(String.valueOf(first));
                } else {
                    counter = solve(first, 9);
                    numberTxt.setText(String.valueOf(counter));
                }

            }
        });




        // operator buttons
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(first != -1) {
                    opp = true;
                    operator = "+";
                    clearColor();
                    addBtn.setBackgroundColor(Color.rgb(255, 165, 0));
                }}
        });

        subBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(first != -1) {
                    opp = true;
                    operator = "-";
                    clearColor();
                    subBtn.setBackgroundColor(Color.rgb(255, 165, 0));
                }}
        });

        multBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(first != -1) {
                    opp = true;
                    operator = "*";
                    clearColor();
                    multBtn.setBackgroundColor(Color.rgb(255, 165, 0));
                }}
        });

        divBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(first != -1) {
                    opp = true;
                    operator = "/";
                    clearColor();
                    divBtn.setBackgroundColor(Color.rgb(255, 165, 0));
                }}
        });






        clearBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                first = -1;
                counter = 0;
                numberTxt.setText(String.valueOf(counter));
                clearColor();
                opp = false;
            }
        });


        /* when back btn is pressed, switch back to MainActivity */
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CounterActivity.this, MainActivity.class);
                if(counter == 0 && first != -1) {
                    intent.putExtra("NUM", String.valueOf(first));
                } else {
                    intent.putExtra("NUM", String.valueOf(counter));  // key-value to pass to the MainActivity
                }
                startActivity(intent);
            }
        });





    }

    // operator helper method
    private int solve(int x, int y) {
        clearColor();
        first = -1;
        opp = false;
        switch (operator) {
            case "+":
                operator = " ";
                return x + y;
            case "-":
                operator = " ";
                return x - y;
            case "*":
                operator = " ";
                return x * y;
            default:
                if (y == 0) {
                    operator = " ";
                    return 0;
                } else {
                    operator = " ";
                    return x / y;
                }
        }
    }

    private void clearColor() {
        addBtn.setBackgroundColor(Color.rgb(103, 80, 164));
        subBtn.setBackgroundColor(Color.rgb(103, 80, 164));
        multBtn.setBackgroundColor(Color.rgb(103, 80, 164));
        divBtn.setBackgroundColor(Color.rgb(103, 80, 164));

    }
}