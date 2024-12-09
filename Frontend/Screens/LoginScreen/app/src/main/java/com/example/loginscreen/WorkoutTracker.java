package com.example.loginscreen;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WorkoutTracker extends AppCompatActivity {

    private TextView totalCals, cardioCals, weightCals, date;
    private Button addCardio, addWeight, goBack;
    private ListView cardio, weightLift;



    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_tracker);

        initialize();




    }


    private void initialize() {
        totalCals = findViewById(R.id.total_calories_value);
        cardioCals = findViewById(R.id.cardio_calories_value);
        weightCals = findViewById(R.id.weightlifting_calories_value);
        date = findViewById(R.id.date_value);

        addCardio = findViewById(R.id.add_cardio_button);
        addWeight = findViewById(R.id.add_weightlifting_button);
        goBack = findViewById(R.id.go_back_button);

        cardio = findViewById(R.id.cardio_list);
        weightLift = findViewById(R.id.weightlifting_list);
    }

}
