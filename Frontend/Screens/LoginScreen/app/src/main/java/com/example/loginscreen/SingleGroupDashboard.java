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
import com.android.volley.toolbox.Volley;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class SingleGroupDashboard extends AppCompatActivity implements WebSocketListener {

    private TextView groupNameText, groupCaloriesText, groupProteinText, groupCarbsText, groupFatText, membersHeader;
    private Button backButton, groupDashboardButton, groupProgressDashboardButton, chatButton;
    private ListView groupMembersListView;
    private ArrayList<SingleGroupObject> singleGroupList = new ArrayList<>();
    private SingleGroupAdapter adapter;

    private static final String GETUSERS = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/getUsers";
    //private static final String GETUSERS = "http://coms-3090-071.class.las.iastate.edu:8080/users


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
        chatButton = findViewById(R.id.chatButton);
        getUsers();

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
                Intent intent = new Intent(SingleGroupDashboard.this, GroupProgressDashboard.class);
                startActivity(intent);
            }
        });

        chatButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // Establish WebSocket connection and set listener
                WebSocketManager.getInstance().connectWebSocket();
                WebSocketManager.getInstance().setWebSocketListener(SingleGroupDashboard.this);
                WebSocketManager.getInstance().sendMessage(groupNameText.getText().toString() + " user has joined the chatroom.");


                Intent intent = new Intent(SingleGroupDashboard.this, GroupMessageView.class);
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
                        singleGroupList.clear();

                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject username = response.getJSONObject(i);
                                String userName = username.getString("username");
                                int totalCalories = username.getInt("totalcalories");
                                int totalProtein = username.getInt("totalprotein");
                                int totalCarbs = username.getInt("totalcarbs");
                                int totalFat = username.getInt("totalfat");

                                SingleGroupObject groupObject = new SingleGroupObject(userName, totalCalories, totalProtein, totalCarbs, totalFat);
                                singleGroupList.add(groupObject);

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(SingleGroupDashboard.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                            }
                        }

                        adapter = new SingleGroupAdapter(SingleGroupDashboard.this, singleGroupList);
                        groupMembersListView.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                        updateGroupTotals();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Failed to fetch users", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }

    private void updateGroupTotals() {
        int totalCalories = 0;
        int totalProtein = 0;
        int totalCarbs = 0;
        int totalFat = 0;

        for (SingleGroupObject member : singleGroupList) {
            totalCalories += member.getTotalCalories();
            totalProtein += member.getTotalProtein();
            totalCarbs += member.getTotalCarbs();
            totalFat += member.getTotalFat();
        }

        groupCaloriesText.setText("Total Calories: " + totalCalories + " kcal");
        groupProteinText.setText("Total Protein: " + totalProtein + " g");
        groupCarbsText.setText("Total Carbohydrates: " + totalCarbs + " g");
        groupFatText.setText("Total Fat: " + totalFat + " g");
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {

    }

    @Override
    public void onWebSocketMessage(String message) {

    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {

    }

    @Override
    public void onWebSocketError(Exception ex) {

    }
}
