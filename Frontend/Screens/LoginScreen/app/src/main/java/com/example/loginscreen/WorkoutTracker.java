package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WorkoutTracker extends AppCompatActivity {

    private TextView totalCals, cardioCals, weightCals, date;
    private Button addCardio, addWeight, goBack, refresh;
    private ListView cardio, weightLift;

    private WeightliftListAdapter weightAdapter;
    private CardioListAdapter cardioAdapter;

    private ArrayList<WeightliftObject> totalWeightList;
    private ArrayList<CardioObject> totalCardioList;

    private HashMap<Integer, Integer> calVals = new HashMap<>();

    private String URL_GET_WEIGHT = "";
    private String URL_GET_CARDIO = "";



    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_tracker);

        initialize();
        makeJsonArrayReq();

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String currentDate = sdf.format(new Date());
        date.setText(currentDate);

        weightAdapter = new WeightliftListAdapter(this, new ArrayList<>());
        cardioAdapter = new CardioListAdapter(this, new ArrayList<>());

        cardio.setAdapter(cardioAdapter);
        weightLift.setAdapter(weightAdapter);

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(WorkoutTracker.this, Dashboard.class));
            }
        });

        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeJsonArrayReq();
            }
        });

        addWeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(WorkoutTracker.this, AddWeightLifting.class));
            }
        });

        addCardio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(WorkoutTracker.this, AddCardio.class));
            }
        });

        updateTracker();
    }

    private void updateTracker() {

        int totalCal = 0;

        if(!totalCardioList.isEmpty()) {
            for (CardioObject cardioItem: totalCardioList) {
                totalCal += cardioItem.getCalories();
            }


        }

        cardioCals.setText(String.valueOf(totalCal));
        totalCals.setText(String.valueOf(totalCal));


    }


    private void makeJsonArrayReq() {
        /**
         * THIS IS THE JSON ARRAY REQUEST FOR THE WEIGHTLIFTING GET METHOD
         */
        // this is for postman testing.
        //URL_GET_WEIGHT = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/getweights";
        URL_GET_WEIGHT = "http://coms-3090-071.class.las.iastate.edu:8080/weightlifting/user/" + UserSessionSingleton.getInstance().getUserId(); //+ UserSessionSingleton.getInstance().getUserId();
        JsonArrayRequest weightArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_GET_WEIGHT,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response: ", response.toString());
                        weightAdapter.clear();
                        totalWeightList.clear();

                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);
                                String name = jsonObject.getString("name");
                                long id = Long.parseLong(jsonObject.getString("id"));
                                int sets = Integer.parseInt(jsonObject.getString("sets"));
                                int reps = Integer.parseInt(jsonObject.getString("reps"));
                                int weight = Integer.parseInt(jsonObject.getString("weight"));

                                WeightliftObject weightItem = new WeightliftObject(name, sets, reps, weight, id);
                                totalWeightList.add(weightItem);
                                weightAdapter.add(weightItem);
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        updateTracker();


                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error: ", error.toString());
            }
        }

        ){
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }

        };
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(weightArrReq);


        /**
         * THIS IS JSON ARR REQ FOR CARDIO
         */
        //URL_GET_CARDIO = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/getcardio";
        URL_GET_CARDIO = "http://coms-3090-071.class.las.iastate.edu:8080/cardio/user/" + UserSessionSingleton.getInstance().getUserId(); // + UserSessionSingleton.getInstance().getUserId();
        JsonArrayRequest cardioArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_GET_CARDIO,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response: ", response.toString());
                        cardioAdapter.clear();
                        totalCardioList.clear();

                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);
                                String name = jsonObject.getString("name");
                                long id = Long.parseLong(jsonObject.getString("id"));
                                int duration = Integer.parseInt(jsonObject.getString("duration"));
                                int intensity = Integer.parseInt(jsonObject.getString("intensity"));

                                CardioObject cardioItem = new CardioObject(name, duration, intensity, id, 0);
                                totalCardioList.add(cardioItem);
                                cardioAdapter.add(cardioItem);
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        updateTracker();


                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("Volley Error: ", error.toString());
            }
        }

        ){
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }

        };
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(cardioArrReq);

    }


    private void initialize() {
        totalCals = findViewById(R.id.total_calories_value);
        cardioCals = findViewById(R.id.cardio_calories_value);
        date = findViewById(R.id.date_value);

        addCardio = findViewById(R.id.add_cardio_button);
        addWeight = findViewById(R.id.add_weightlifting_button);
        goBack = findViewById(R.id.go_back_button);
        refresh = findViewById(R.id.refresh_button);

        cardio = findViewById(R.id.cardio_list);
        weightLift = findViewById(R.id.weightlifting_list);

        totalWeightList = new ArrayList<>();
        totalCardioList = new ArrayList<>();

        calVals.put(1, 1);
        calVals.put(2, 2);
        calVals.put(3, 3);
        calVals.put(4, 5);
        calVals.put(5, 6);
        calVals.put(6, 9);
        calVals.put(7, 10);
        calVals.put(8, 14);
        calVals.put(9, 15);
        calVals.put(10, 20);




    }

}
