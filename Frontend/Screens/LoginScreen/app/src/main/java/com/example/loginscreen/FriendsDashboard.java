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
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

public class FriendsDashboard extends AppCompatActivity {

    private Button buttonBack;
    private ListView listViewUsers;
    private ArrayList<FriendListObject> FriendList;
    private FriendListAdapter userAdapter;
    private TextView textViewMiddleMessage;

    private static final String JSONARRAY = "http://coms-3090-071.class.las.iastate.edu:8080/users";
    private static final String FRIENDS_URL = "http://coms-3090-071.class.las.iastate.edu:8080/friends/" + UserSessionSingleton.getInstance().getUsername();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.friends_dashboard);

        buttonBack = findViewById(R.id.buttonbackFriends);
        textViewMiddleMessage = findViewById(R.id.textViewMiddleMessage);
        listViewUsers = findViewById(R.id.listViewUsers);
        FriendList = new ArrayList<>();

        userAdapter = new FriendListAdapter(FriendsDashboard.this, FriendList);
        listViewUsers.setAdapter(userAdapter);

        getFriends();
        getUsers();

        buttonBack.setOnClickListener(v -> onBackPressed());
    }

    private void getUsers() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                JSONARRAY,
                null,
                response -> {
                    FriendList.clear();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject userObject = response.getJSONObject(i);
                            String userName = userObject.getString("username");
                            long userId = userObject.getLong("id");

                            FriendListObject user = new FriendListObject(userName, userId);
                            FriendList.add(user);
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(FriendsDashboard.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                        }
                    }
                    userAdapter.notifyDataSetChanged();
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(FriendsDashboard.this, "Failed to fetch users", Toast.LENGTH_SHORT).show();
                }
        );



        Volley.newRequestQueue(this).add(jsonArrayRequest);
    }

    private void getFriends() {
        StringRequest stringRequest = new StringRequest(
                Request.Method.GET,
                FRIENDS_URL,
                response -> {
                    textViewMiddleMessage.setText(response);
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(FriendsDashboard.this, "Failed to fetch friends", Toast.LENGTH_SHORT).show();
                }
        );

        Volley.newRequestQueue(this).add(stringRequest);
    }
}

