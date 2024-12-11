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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class NotificationCenter extends AppCompatActivity {

    private ListView notiList;
    private Button deleteNoti, goComment, goBack;
    private TextView likeUserName, commentUserName;

    private NotificationListAdapter notiAdapter;

    private String userId = UserSessionSingleton.getInstance().getUserId();

    private String URL_GET_NOTI = "http://coms-3090=071.class.las.iastate.edu:8080/notifications/user/" + UserSessionSingleton.getInstance().getUserId();
    private String URL_DEL_NOTI = "http://coms-3090=071.class.las.iastate.edu:8080/notifications/"; // add notification id




    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.notification_center);
        initialize();

        notiAdapter = new NotificationListAdapter(this, new ArrayList<>());
        notiList.setAdapter(notiAdapter);

        getNotis();


        // when user clicks go back, go back to social media.
        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(NotificationCenter.this, SocialMedia.class));
            }
        });
    }

    // helper to get all notifications by user id
    private void getNotis() {
        //URL_GET_NOTI = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/getnoti";
        URL_GET_NOTI = "http://coms-3090-071.class.las.iastate.edu:8080/notifications/user/" + UserSessionSingleton.getInstance().getUserId();
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                URL_GET_NOTI,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response: ", response.toString());

                        notiAdapter.clear();

                        for (int i = 0; i < response.length(); i++) {

                            // create object make into adapter
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);


                                String content = jsonObject.getString("content");
                                JSONObject userObject = jsonObject.getJSONObject("user");

                                String username = userObject.getString("username");

                                long id = Long.parseLong(jsonObject.getString("id"));


                                long postId = -1; // Default value for when postId is null
                                if (jsonObject.has("post") && !jsonObject.isNull("post")) {
                                    try {
                                        postId = Long.parseLong(jsonObject.getString("post"));
                                    } catch (NumberFormatException e) {
                                        Log.e("NotificationCenter", "Invalid postId format");
                                    }
                                }


                                NotificationObject notification = new NotificationObject(id, content, username, postId);
                                notiAdapter.add(notification);


                            } catch (JSONException e) {
                                throw new RuntimeException(e);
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrayRequest);
    }


    // helper to make initializing more readable
    private void initialize() {
        notiList = findViewById(R.id.notification_list);

        goBack = findViewById(R.id.go_back_button);

    }
}
