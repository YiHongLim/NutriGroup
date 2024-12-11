package com.example.loginscreen;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.ListView;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Christian Ordaz, cordaz@iastate.edu
 */
public class Dashboard extends AppCompatActivity {

    private TextView firstName, calGoal, calPercent, cals, proteinGoal, proteinPercent, protein, carbGoal, carbPercent, carbs, fatGoal, fatPercent, fat;
    private Button addFood, refresh, dashboard, groups, social, profile, setGoal, barcodeScanner, workout, water;

    private FoodListAdapter adapter;
    private ListView listView;
    private ArrayList<FoodItemObject> totalList = new ArrayList<>();

    private boolean goalSet;

    private String GET_GOAL_URL = "http://coms-3090-071.class.las.iastate.edu:8080/users/" + UserSessionSingleton.getInstance().getUserId() + "/personalGoals";
    //private String GET_GOAL_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/goal";

    // get user name
    private static final String URL_JSON_NAME = "";
    // for food, its a get, del, put, and post
    private static final String URL_JSON_ARRAY = "http://coms-3090-071.class.las.iastate.edu:8080/food";
   // private static final String URL_JSON_ARRAY = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/food";
    //private static final String URL_JSON_ARRAY_PUT = "";

    /**
     * When the Dashboard Activity starts, it will first initialize all variables
     * through a helper method, greet the  user, and get their macro goals.
     * @param savedInstanceState
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard);
        // init all views/buttons
        initialize();

        adapter = new FoodListAdapter(this, new ArrayList<>());
        listView.setAdapter(adapter);

        firstName.setText("Hello, " + UserSessionSingleton.getInstance().getUsername());
        getGoal();




        // when the user refreshes, iterate through each food and add up macros then update dashboard
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeJsonArrayReq();
            }
        });

        // when the user refreshes, iterate through each food and add up macros then update dashboard
        barcodeScanner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Dashboard.this, BarcodeScanner.class);
                startActivity(intent);
            }
        });



        workout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Dashboard.this, WorkoutTracker.class));
            }
        });

        // When the user clicks, take them to a new screen where they can create a new food, or add an already existing food
        // When they select or create a food, add it to the foods list
        addFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // need to push the adapter to the add food class, so if successful it adds (or make refresh)

                startActivity(new Intent(Dashboard.this, AddFood.class));
            }
        });

        //when the user clicks on the dashboard button, it brings them to the dashboard class.
        dashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Dashboard.this, Dashboard.class));
            }
        });

        //when the user clicks on groups, it brings them to the group dashboard.
        groups.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Dashboard.this, GroupDashboard.class));
            }
        });

        social.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Dashboard.this, SocialMedia.class));
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Dashboard.this, UserInfo.class));
            }
        });

        setGoal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!goalSet) {
                    // go to create goal screen
                    startActivity(new Intent(Dashboard.this, CreatePersonalGoal.class));
                } else {
                    // go to update goal
                    startActivity(new Intent(Dashboard.this, UpdatePersonalGoal.class));
                }
            }
        });

        water.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Dashboard.this, waterDashboard.class));
            }
        });




    }

    /**
     * Helper method to check if the current time is past 6:00 PM,
     * and sets a boolean accordingly
     * @return true if it is past 6:00 PM, false otherwise
     */
    private boolean isPastSixPM() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        return hour >= 18; // 6 PM is hour 18
    }

    /**
     * This will send a notification to the current user
     * if they have not made 50% progress on their calorie goal
     * and if it is passed 6:00 PM
     */
    private void sendProgressNotification() {
        String channelId = "progress_channel";
        NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        // Create the notification channel if needed
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(channelId, "Progress Notifications", NotificationManager.IMPORTANCE_HIGH);
            notificationManager.createNotificationChannel(channel);
        }

        // Create the notification
        Notification notification = new NotificationCompat.Builder(this, channelId)
                .setContentTitle("MAKE PROGRESS!")
                .setContentText("Your calorie progress is less than 50%. Keep pushing!")
                .setSmallIcon(android.R.drawable.ic_dialog_info) // Make sure you have an icon
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .build();

        // Trigger the notification
        notificationManager.notify(1, notification);
    }

    /**
     * Get the users macro goal information from the DB and sets
     * the macro tracker's goals accordingly.
     */
    private void getGoal() {
        JsonObjectRequest goalReq = new JsonObjectRequest(
                Request.Method.GET,
                GET_GOAL_URL,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response: ", response.toString());
                        if (response.has("calorieGoal") && response.has("proteinGoal") &&
                                response.has("carbGoal") && response.has("fatGoal")) {

                            try {
                                int calorieGoalValue = response.getInt("calorieGoal");
                                int proteinGoalValue = response.getInt("proteinGoal");
                                int carbGoalValue = response.getInt("carbGoal");
                                int fatGoalValue = response.getInt("fatGoal");

                                // Set goal values in TextViews
                                calGoal.setText(String.valueOf(calorieGoalValue));
                                proteinGoal.setText(String.valueOf(proteinGoalValue));
                                carbGoal.setText(String.valueOf(carbGoalValue));
                                fatGoal.setText(String.valueOf(fatGoalValue));


                                int calPercentage = (int) ((Integer.parseInt(cals.getText().toString()) / (double) calorieGoalValue) * 100);
                                int proteinPercentage = (int) ((Integer.parseInt(protein.getText().toString()) / (double) proteinGoalValue) * 100);
                                int carbPercentage = (int) ((Integer.parseInt(carbs.getText().toString()) / (double) carbGoalValue) * 100);
                                int fatPercentage = (int) ((Integer.parseInt(fat.getText().toString()) / (double) fatGoalValue) * 100);

                                // Convert percentages to String before setting in TextView
                                calPercent.setText(String.valueOf(calPercentage));
                                proteinPercent.setText(String.valueOf(proteinPercentage));
                                carbPercent.setText(String.valueOf(carbPercentage));
                                fatPercent.setText(String.valueOf(fatPercentage));
                                // Save these values to be used for calculating percentages
                                goalSet = true;
                                Toast.makeText(getApplicationContext(), "User Goal Found", Toast.LENGTH_LONG).show();

                                // Call updateDashboard to reflect the updated goals
                                updateDashboard();

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        } else {
                            // No goals found, set goalSet to false
                            goalSet = false;
                            Toast.makeText(getApplicationContext(), "No goals found for user", Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "User does not have a goal", Toast.LENGTH_LONG).show();
                        Log.e("Volley Error: ", error.toString());
                    }
                }
        );
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(goalReq);
    }


    /**
     * When the user clicks loads into Dashboard or clicks the Refresh button
     * it will update the dashboard. This will set the macro totals on the tracker,
     * and update percentages based on the macro goals.
     */
    private void updateDashboard() {
        double calTotal = 0, proteinTotal = 0, fatTotal = 0, carbTotal = 0;

        // Sum up the nutrients from the food items
        if (!totalList.isEmpty()) {
            for (FoodItemObject foodItem : totalList) {
                calTotal += foodItem.getCals();
                proteinTotal += foodItem.getProtein();
                fatTotal += foodItem.getFat();
                carbTotal += foodItem.getCarbs();
            }

            // Update the current nutrient values
            cals.setText(String.valueOf(calTotal));
            protein.setText(String.valueOf(proteinTotal));
            carbs.setText(String.valueOf(carbTotal));
            fat.setText(String.valueOf(fatTotal));

            // Parse goal values from TextViews
            int calorieGoalValue = Integer.parseInt(calGoal.getText().toString());
            int proteinGoalValue = Integer.parseInt(proteinGoal.getText().toString());
            int carbGoalValue = Integer.parseInt(carbGoal.getText().toString());
            int fatGoalValue = Integer.parseInt(fatGoal.getText().toString());

            // Calculate and update percentages
            int calPercentage = (int) ((calTotal / calorieGoalValue) * 100);
            int proteinPercentage = (int) ((proteinTotal / proteinGoalValue) * 100);
            int carbPercentage = (int) ((carbTotal / carbGoalValue) * 100);
            int fatPercentage = (int) ((fatTotal / fatGoalValue) * 100);

            // Set percentage values in TextViews
            calPercent.setText(String.valueOf(calPercentage));
            proteinPercent.setText(String.valueOf(proteinPercentage));
            carbPercent.setText(String.valueOf(carbPercentage));
            fatPercent.setText(String.valueOf(fatPercentage));

            if(isPastSixPM()) {
                Toast.makeText(getApplicationContext(), "You have less the 50% progress made and it is past 6:00 PM, MAKE PROGRESS!", Toast.LENGTH_LONG).show();
            }
        }
    }


    /**
     * This helper method gets the food that the user has stored in their tracker.
     * It will update the food List View to showcase each individual food, their macros,
     * and the user can modify/delete the food.
     */
    private void makeJsonArrayReq() {
        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_JSON_ARRAY,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response: ", response.toString());
                        // for loop to iterate each JSON arr object

                        adapter.clear();
                        totalList.clear();

                        for(int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);
                                String name = jsonObject.getString("name");
                                int id = Integer.parseInt(jsonObject.getString("id"));
                                double calories = Double.parseDouble(jsonObject.getString("calories"));
                                double fat = Double.parseDouble(jsonObject.getString("fat"));
                                double carbohydrates = Double.parseDouble(jsonObject.getString("carbohydrates"));
                                double protein = Double.parseDouble(jsonObject.getString("protein"));
                                int servings = Integer.parseInt(jsonObject.getString("servingSize"));


                                FoodItemObject foodItem = new FoodItemObject(id, name, calories, protein, carbohydrates, fat, servings);
                                totalList.add(foodItem);
                                adapter.add(foodItem);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                        updateDashboard();



                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
    }

    /**
     * Helper method to initialize most of the variables
     */
    private void initialize() {

        firstName = findViewById(R.id.first_name);

        cals = findViewById(R.id.cal_num);
        calGoal = findViewById(R.id.cal_goal_num);
        calPercent = findViewById(R.id.cal_perc_num);

        protein = findViewById(R.id.protein_num);
        proteinGoal = findViewById(R.id.protein_goal_num);
        proteinPercent = findViewById(R.id.protein_perc_num);

        carbs = findViewById(R.id.carbs_num);
        carbGoal = findViewById(R.id.carb_goal_num);
        carbPercent = findViewById(R.id.carb_perc_num);

        fat = findViewById(R.id.fat_num);
        fatGoal = findViewById(R.id.fat_goal_num);
        fatPercent = findViewById(R.id.fat_perc_num);

        addFood = findViewById(R.id.add_button);
        refresh = findViewById(R.id.refresh);
        barcodeScanner = findViewById(R.id.barcodebutton);
        workout = findViewById(R.id.workout_button);

        listView = findViewById(R.id.listView);

        dashboard = findViewById(R.id.dash);
        groups = findViewById(R.id.group);
        profile = findViewById(R.id.profile);
        social = findViewById(R.id.social);

        setGoal = findViewById(R.id.setGoal);
        water = findViewById(R.id.water);

    }
}
