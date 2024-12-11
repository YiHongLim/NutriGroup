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

/**
 * Implements a Dashboard that extends the Group Dashboard to show a single group and the groups users
 * The group users are shown in a list format and you are able to view their profile straight from this page.
 */
public class SingleGroupDashboard extends AppCompatActivity implements WebSocketListener {

    private TextView groupNameText, groupCaloriesText, groupProteinText, groupCarbsText, groupFatText, membersHeader;
    private Button backButton, groupDashboardButton, groupProgressDashboardButton, chatButton;
    private ListView groupMembersListView;
    private ArrayList<SingleGroupObject> singleGroupList = new ArrayList<>();
    private SingleGroupAdapter adapter;

    //private static final String GETUSERS = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/getUsers";
    private static final String GETUSERS = "http://coms-3090-071.class.las.iastate.edu:8080/users";


    /**
     * Creates the layout of the page using savedInstanceState if something goes wrong, and initializing
     * all the values with the XML files.
     * @param savedInstanceState
     */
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

            /**
             * if the back button is pressed, it will return the user to the group dashboard
             * @param view the current view.
             */
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingleGroupDashboard.this, GroupDashboard.class);
                startActivity(intent);
            }
        });

        groupDashboardButton.setOnClickListener(new View.OnClickListener() {
            /**
             * if the groupDashboard button is pressed, it brings you to the group dashboard.
             * @param view the current view.
             */
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingleGroupDashboard.this, SingleGroupDashboard.class);
                startActivity(intent);
            }
        });

        groupProgressDashboardButton.setOnClickListener(new View.OnClickListener() {
            /**
             * if the group progress button is pressed, it brings you to the group Progress Dashboard.
             * @param view the current view.
             */
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingleGroupDashboard.this, GroupProgressDashboard.class);
                startActivity(intent);
            }
        });

        chatButton.setOnClickListener(new View.OnClickListener() {
            /**
             * if the chat button is pressed, it brings you to the chat page and connects you to the
             * WebSocketManager.
             * @param view the current view.
             */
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


    /**
     * Uses a GET REQ through a JSON array to get a list of users that fills the Listview the page has associated
     * with.
     */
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
//                                int totalCalories = username.getInt("totalcalories");
//                                int totalProtein = username.getInt("totalprotein");
//                                int totalCarbs = username.getInt("totalcarbs");
//                                int totalFat = username.getInt("totalfat");

                                SingleGroupObject groupObject = new SingleGroupObject(userName); //totalCalories, totalProtein, totalCarbs, totalFat);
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

    /**
     * Updates the group totals for calories, protein, carbs, and fat by calculating the total of all users
     * in the group and setting the text to the value.
     */
    private void updateGroupTotals() {
        int totalCalories = 0;
        int totalProtein = 0;
        int totalCarbs = 0;
        int totalFat = 0;

        for (SingleGroupObject member : singleGroupList) {
//            totalCalories += member.getTotalCalories();
//            totalProtein += member.getTotalProtein();
//            totalCarbs += member.getTotalCarbs();
//            totalFat += member.getTotalFat();
        }

        groupCaloriesText.setText("Total Calories: " + totalCalories + " kcal");
        groupProteinText.setText("Total Protein: " + totalProtein + " g");
        groupCarbsText.setText("Total Carbohydrates: " + totalCarbs + " g");
        groupFatText.setText("Total Fat: " + totalFat + " g");
    }

    /**
     * placement method for onWebSocketOpen
     * @param handshakedata Information about the server handshake.
     */
    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {

    }

    /**
     * placement method for onWebSocketMessage
     * @param message The received WebSocket message.
     */
    @Override
    public void onWebSocketMessage(String message) {

    }

    /**
     * Placement method for onWebSocketClose
     * @param code   The status code indicating the reason for closure.
     * @param reason A human-readable explanation for the closure.
     * @param remote Indicates whether the closure was initiated by the remote endpoint.
     */
    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {

    }

    /**
     * placement method for onWebSocketError
     * @param ex The exception that describes the error.
     */
    @Override
    public void onWebSocketError(Exception ex) {

    }
}
