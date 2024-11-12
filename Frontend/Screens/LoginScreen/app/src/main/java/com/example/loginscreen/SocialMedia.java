package com.example.loginscreen;

import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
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

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class SocialMedia extends AppCompatActivity{

    private ImageButton notiButton, dmButton;
    private ListView postList;
    private Button social, group, dashboard, profile, refresh, delete;
    private WebSocketClient webSocketClient;

    private String userId = UserSessionSingleton.getInstance().getUserId();

    private PostListAdapter adapter;

    //private static final String URL_JSON_ARRAY = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/post";
    private String URL_JSON_ARRAY = "http://coms-3090-071.class.las.iastate.edu:8080/posts";
    private boolean userOwned = false;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.social_media);
        initialize();
        //initializeWebSocket();

        postList.setAdapter(adapter);

        // get all posts
        getPosts();


        // on clicks
        social.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                refresh();
            }
        });

        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                refresh();
            }
        });

        dashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SocialMedia.this, Dashboard.class));
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SocialMedia.this, UserInfo.class));
            }
        });

        group.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SocialMedia.this, GroupDashboard.class));
            }
        });

    }

    private void refresh() {
        getPosts();
    }

    // get method to get all posts (might need one for following
    private void getPosts() {
        JsonArrayRequest jsonArrayReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_JSON_ARRAY,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response: ", response.toString());

                        adapter.clear();

                        // loop that iterates through each response
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);


                                String username = jsonObject.getString("username");
                                String caption = jsonObject.getString("content");
                                String imageUrl = jsonObject.getString("imageUrl");
                                int likes = Integer.parseInt(jsonObject.getString("likeCount"));



                                int comments = Integer.parseInt(jsonObject.getString("commentCount"));
                                long id = Long.parseLong(jsonObject.getString("id"));


                                JSONObject userObject = jsonObject.optJSONObject("user");
                                if (userObject != null) {
                                    String user = userObject.optString("id");

                                    // Compare userId with the session's userId
                                    if (user.equals(UserSessionSingleton.getInstance().getUserId())) {
                                        UserSessionSingleton.getInstance().setPostId(String.valueOf(id));
                                    }
                                }

                                PostItemObject postItem = new PostItemObject(id, username, caption, likes, comments, imageUrl);
                                adapter.add(postItem);


                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error: ", error.toString());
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrayReq);
    }



    /**
     * method to initialize all variables
     */
    private void initialize() {
        notiButton = findViewById(R.id.notification_button);
        dmButton = findViewById(R.id.dm_button);

        postList = findViewById(R.id.list);

        social = findViewById(R.id.social);
        group = findViewById(R.id.group);
        dashboard = findViewById(R.id.dash);
        profile = findViewById(R.id.profile);
        refresh = findViewById(R.id.refresh);

        delete = findViewById(R.id.delete);

        adapter = new PostListAdapter(this, new ArrayList<>(), userOwned);
    }

    /*



    private void initializeWebSocket() {
        URI uri = URI.create("ws://your_websocket_server_url");  // Replace with your server URL
        webSocketClient = new WebSocketClient(uri) {
            @Override
            public void onOpen(ServerHandshake handshakedata) {
                Log.d("WebSocket", "Connected to notification server");
            }

            @Override
            public void onMessage(String message) {
                runOnUiThread(() -> showNotification(message));
            }

            @Override
            public void onClose(int code, String reason, boolean remote) {
                Log.d("WebSocket", "Connection closed");
            }

            @Override
            public void onError(Exception ex) {
                Log.e("WebSocket", "Error: " + ex.getMessage());
            }
        };
        webSocketClient.connect();
    }

    private void showNotification(String message) {
        Toast.makeText(SocialMedia.this, message, Toast.LENGTH_SHORT).show();
        // Alternatively, update a TextView or ListView with the message
    }
    */
}
