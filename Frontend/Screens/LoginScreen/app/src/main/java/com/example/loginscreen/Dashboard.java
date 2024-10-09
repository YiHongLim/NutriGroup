package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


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
import java.util.HashMap;
import java.util.Map;

public class Dashboard extends AppCompatActivity {

    private TextView firstName, calGoal, calPercent, cals, proteinGoal, proteinPercent, protein, carbGoal, carbPercent, carbs, fatGoal, fatPercent, fat;
    private Button addFood, refresh, delete, modify;

    private FoodListAdapter adapter;
    private ListView listView;
    private ArrayList<FoodItemObject> totalList = new ArrayList<>();


    // get user name
    private static final String URL_JSON_NAME = "";
    // for food, its a get, del, put, and post
    private static final String URL_JSON_ARRAY = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io//info?id=1";
    private static final String URL_JSON_ARRAY_DEL = "";
    private static final String URL_JSON_ARRAY_PUT = "";
    private static final String URL_JSON_ARRAY_POST = "";


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard);
        // init all views/buttons
        initialize();

        adapter = new FoodListAdapter(this, new ArrayList<>());
        listView.setAdapter(adapter);

        // when the user refreshes, iterate through each food and add up macros then update dashboard
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeJsonArrayReq();

            }
        });

        // When the user clicks, take them to a new screen where they can create a new food, or add an already existing food
        // When they select or create a food, add it to the foods list
        addFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteItemWithJson(URL_JSON_ARRAY_DEL);
            }
        });











    }


    private void makeStringReqWithBody(JSONObject jsonBody) {
        final String mRequestBody = jsonBody.toString();

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_JSON_ARRAY_POST,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the successful response here
                        Log.d("Volley Response", response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle any errors that occur during the request
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                try {
                    return mRequestBody == null ? null : mRequestBody.getBytes("utf-8");
                } catch (UnsupportedEncodingException uee) {
                    VolleyLog.d("Unsupported Encoding while trying to get the bytes of %s using %s", mRequestBody, "utf-8");
                    return null;
                }
            }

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

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }


    private void deleteItemWithJson(String deleteUrl) {
        JsonObjectRequest deleteRequest = new JsonObjectRequest(
                Request.Method.DELETE,
                deleteUrl,
                null, // No request body
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle response from server after delete
                        Log.d("Delete Response", response.toString());
                        Toast.makeText(getApplicationContext(), "Item deleted successfully", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error
                        Log.e("Delete Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Failed to delete item", Toast.LENGTH_SHORT).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                // If authentication is needed, add token or credentials
                // headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                return headers;
            }
        };

        // Add the request to the RequestQueue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(deleteRequest);
    }

    // updates when refresh
    private void updateDashboard() {
        double calTotal = 0, proteinTotal = 0, fatTotal = 0, carbTotal = 0;

        if (!totalList.isEmpty()) {
            for (FoodItemObject foodItem : totalList) {
                calTotal += Double.parseDouble(foodItem.getCals());
                proteinTotal += Double.parseDouble(foodItem.getProtein());
                fatTotal += Double.parseDouble(foodItem.getFat());
                carbTotal += Double.parseDouble(foodItem.getCarbs());
            }

            String c = String.valueOf(calTotal); // Convert to String
            String p = String.valueOf(proteinTotal);
            String f = String.valueOf(fatTotal);
            String b = String.valueOf(carbTotal);

            cals.setText(c);
            protein.setText(p);
            carbs.setText(b);
            fat.setText(f);
        }
    }


    // get req for users foods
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
                        for(int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);
                                String name = jsonObject.getString("name");
                                String calories = jsonObject.getString("calories");
                                String fat = jsonObject.getString("fat");
                                String carbohydrates = jsonObject.getString("carbohydrates");
                                String protein = jsonObject.getString("protein");

                                FoodItemObject foodItem = new FoodItemObject(name, calories, protein, carbohydrates, fat);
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

    // Init helper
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

        listView = findViewById(R.id.listView);

    }




}
