package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class SingleGroupDashboard extends AppCompatActivity {

    private TextView groupNameText, groupCaloriesText, groupProteinText, groupCarbsText, groupFatText, membersHeader;
    private Button backButton, groupDashboardButton, groupProgressDashboardButton;
    private ListView groupMembersListView;
    private ArrayList<SingleGroupObject> singleGroupList = new ArrayList<>();
    private SingleGroupAdapter adapter;

    private static final String GETUSERS = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/getUsers"; // Update with BackendURL Later

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.single_group_dashboard);

        groupNameText = findViewById(R.id.groupNameText);
        groupCaloriesText = findViewById(R.id.groupCaloriesText);
        groupProteinText = findViewById(R.id.groupProteinText);
        groupCarbsText = findViewById(R.id.groupCarbsText);
        groupFatText = findViewById(R.id.groupFatText);
        membersHeader = findViewById(R.id.membersHeader);

        groupMembersListView = findViewById(R.id.groupMembersListView);

        backButton = findViewById(R.id.backButton);
        groupDashboardButton = findViewById(R.id.groupDashboardButton);
        groupProgressDashboardButton = findViewById(R.id.groupProgressDashboardButton);
        getUsers();

        // Set up button listeners
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingleGroupDashboard.this, GroupDashboard.class);
                startActivity(intent);

            }
        });

        groupDashboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingleGroupDashboard.this, SingleGroupDashboard.class);
                startActivity(intent);
            }
        });

        groupProgressDashboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Handle group progress dashboard navigation
                Intent intent = new Intent(SingleGroupDashboard.this, GroupProgressDashboard.class);
                startActivity(intent);
            }
        });
    }

    private void getUsers() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                GETUSERS,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Clear the list to avoid duplication in case of refreshing
                        singleGroupList.clear();

                        // Parse the JSON response and add users to the list
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject username = response.getJSONObject(i);
                                String userName = username.getString("username");  // Example: "username" field in JSON
                                int totalCalories = username.getInt("totalcalories");
                                int totalProtein = username.getInt("totalprotein");
                                int totalCarbs = username.getInt("totalcarbs");
                                int totalFat = username.getInt("totalfat");

                                // Create the SingleGroupObject and add it to the list
                                SingleGroupObject groupObject = new SingleGroupObject(userName, totalCalories, totalProtein, totalCarbs, totalFat);
                                singleGroupList.add(groupObject);

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(SingleGroupDashboard.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                            }
                        }

                        // Set the adapter to update the ListView
                        adapter = new SingleGroupAdapter(SingleGroupDashboard.this, singleGroupList);
                        groupMembersListView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error response
                        Toast.makeText(getApplicationContext(), "Failed to fetch users", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        // Add the request to the Volley request queue
        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }

}