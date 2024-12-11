package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.Group;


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

public class GroupDashboard extends AppCompatActivity {

    private TextView greeting, currentGroups, currHeader, allGroups;
    private Button addGroup, groups, dashboardButton, refresh, social, profile, friends;
    private ListView current, all;
    private GroupListAdapter adapter;
    private ArrayList<GroupObject> groupList = new ArrayList<>();

    private static final String USERNAME_URL = ""; //Ask backend guys for this.
    private static final String JSONARRAY = "http://coms-3090-071.class.las.iastate.edu:8080/groups";
    //private static final String JSONARRAY = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/getGroups";

    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.group_dashboard);


        //initializes the variables
        greeting = findViewById(R.id.greetingText);
        currentGroups = findViewById(R.id.currentGroupsText);
        currHeader = findViewById(R.id.currentGroupsHeader);
        allGroups = findViewById(R.id.allGroupsHeader);

        addGroup = findViewById(R.id.addGroupButton);
        groups = findViewById(R.id.group);
        dashboardButton = findViewById(R.id.dash);
        refresh = findViewById(R.id.refreshButton);
        profile = findViewById(R.id.profile);
        social = findViewById(R.id.social);

        current = findViewById(R.id.currentGroupsListView);
        all = findViewById(R.id.allGroupsListView);
        friends = findViewById(R.id.addFriendsButton);
        getGroups();

        //when the user clicks this button, it will bring them to the add group page.
        addGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupDashboard.this, AddGroup.class);
                startActivity(intent);
            }
        });

        //when the user clicks this button, it will bring them to the group page.
        groups.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupDashboard.this, GroupDashboard.class);
                startActivity(intent);
            }
        });

        //when the user clicks this button, it will bring them to the main dashboard.
        dashboardButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Intent intent = new Intent(GroupDashboard.this, Dashboard.class);
                startActivity(intent);
            }
        });

        social.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(GroupDashboard.this, SocialMedia.class));
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(GroupDashboard.this, UserInfo.class));
            }
        });

        //when the user clicks this button, it will get the groups and display them in the list.
        refresh.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                getGroups();
            }
        });

        friends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(GroupDashboard.this, FriendsDashboard.class));
            }
        });
    }

    private void getGroups() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                JSONARRAY,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {

                        // Parse the JSON response and add it to the group list
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject group = response.getJSONObject(i);
                                String groupName = group.getString("groupName");
                                Long id = group.getLong("id");

                                //String groupName = group.getString("name"); //used for postman testing.
                                //Long id = group.getLong("groupsize"); //used for postman testing.


                                // Create a GroupObject and add it to the list
                                GroupObject groupObject = new GroupObject(groupName, id);
                                groupList.add(groupObject);

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(GroupDashboard.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                            }
                        }
                        adapter = new GroupListAdapter(GroupDashboard.this, groupList);

                        current.setAdapter(adapter);
                        all.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        Toast.makeText(getApplicationContext(), "Failed to fetch groups", Toast.LENGTH_SHORT).show();
                    }
                }
        );
        // Add the request to the Volley request queue
        Volley.newRequestQueue(this).add(jsonArrayRequest);

    }

}
