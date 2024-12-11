package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class GroupProgressDashboard extends AppCompatActivity {

    private TextView groupProgressTitle, totalProgressText, membersProgressHeader;
    private ProgressBar groupProgressBar;
    private Button backButton, groupDashboardButton, groupProgressDashboardButton;
    private ListView groupMembersProgressListView;
    private ArrayList<GroupProgressObject> groupProgressList = new ArrayList<>();
    private GroupProgressAdapter adapter;
    //private static final String GETUSERS = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/getUsers";
    private static final String GETUSERS  ="http://coms-3090-071.class.las.iastate.edu:8080/users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.group_progress_dashboard);

        groupProgressTitle = findViewById(R.id.groupProgressTitle);
        totalProgressText = findViewById(R.id.totalProgressText);
        groupProgressBar = findViewById(R.id.groupProgressBar);
        membersProgressHeader = findViewById(R.id.membersProgressHeader);
        groupMembersProgressListView = findViewById(R.id.groupMembersProgressListView);

        backButton = findViewById(R.id.backButton);
        groupDashboardButton = findViewById(R.id.groupDashboardButton);
        groupProgressDashboardButton = findViewById(R.id.groupProgressDashboardButton);

        getUsers();

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupProgressDashboard.this, SingleGroupDashboard.class);
                startActivity(intent);
            }
        });

        groupDashboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupProgressDashboard.this, SingleGroupDashboard.class);
                startActivity(intent);
            }
        });

        groupProgressDashboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupProgressDashboard.this, GroupProgressDashboard.class);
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
                        groupProgressList.clear();

                        int totalCalories = 0;
                        int goal = 50000;
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject user = response.getJSONObject(i);
                                String userName = user.getString("username");
//                                int calories = user.getInt("totalcalories");
//                                int protein = user.getInt("totalprotein");
//                                int carbs = user.getInt("totalcarbs");
//                                int fat = user.getInt("totalfat");

                                //totalCalories += calories;
                                GroupProgressObject groupObject = new GroupProgressObject(userName); //calories, protein, carbs, fat);
                                groupProgressList.add(groupObject);

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(GroupProgressDashboard.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                            }
                        }

                        totalProgressText.setText("Total Progress: " + totalCalories + " of " + goal + " kcal");
                        int progressPercentage = (int) ((double) totalCalories / goal * 100);
                        groupProgressBar.setProgress(progressPercentage);

                        adapter = new GroupProgressAdapter(GroupProgressDashboard.this, groupProgressList);
                        groupMembersProgressListView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Failed to fetch users", Toast.LENGTH_SHORT).show();
                        error.printStackTrace();
                    }
                }
        );

        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }
}
