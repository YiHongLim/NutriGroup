package com.example.loginscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class UserInfo extends AppCompatActivity {

    ImageView bannerImg, profileImg;

    TextView username, fullName, description, email, password;
    Button edit, goBack, post;

    private boolean userOwned = true;

    private ListView userPostList;

    private PostListAdapter adapter;

    private String id = "";

    private String profileUrl = "";
    private String bannerUrl = "";

    //public static final String URL_GET_REQ ="https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io//user?id=1";
    private String URL_GET_REQ = "";
    //public String URL_GET_POST_REQ = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/getpostbyid";
    private String URL_GET_POST_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/posts/user/" + UserSessionSingleton.getInstance().getUserId();


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.user_info);
        // initialize helper for better organization due to number of elements
        initialize();

        userPostList.setAdapter(adapter);

        makeJsonObjReq();


        getPostsByUser();



        edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(UserInfo.this, EditUserInfo.class);
                intent.putExtra("USERID", id);
                startActivity(intent);
            }
        });

        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UserInfo.this, Dashboard.class));
            }
        });

        post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(UserInfo.this, AddPost.class));
            }
        });

    }





    private void getPostsByUser() {


        /**
         * SAME AS OTHER POST REQ FOR SOCIAL, CHANGE POST OBJECT TO UNCOVER DEL AND PUT METHODS
         *  DEL AND PUT WILL NEED TO BE CREATED
         *  ON CLICK LISTENERS NEED TO BE CREATED
         */
        JsonArrayRequest jsonArrayReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_GET_POST_REQ,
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

// Add the request to the Volley request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrayReq);


    }


    private void makeJsonObjReq () {
        URL_GET_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/users/" + UserSessionSingleton.getInstance().getUserId();
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_REQ,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            username.setText(response.getString("username"));
                            //password.setText(response.getString("password"));
                            description.setText(response.getString("description"));
                            email.setText(response.getString("email"));

                            profileUrl = response.getString("profilePictureUrl");

                            imageReq();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Make Request Failed", Toast.LENGTH_LONG).show();

                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Need to remember to add this every time
        Volley.newRequestQueue(this).add(jsonObjReq);


    };

    private void imageReq() {
        ImageRequest imageRequest = new ImageRequest(
                profileUrl,
                new Response.Listener<Bitmap>() {
                    @Override
                    public void onResponse(Bitmap response) {
                        profileImg.setImageBitmap(response);
                    }
                },
                0,
                0,
                ImageView.ScaleType.FIT_XY,
                Bitmap.Config.RGB_565,
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        );

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(imageRequest);

    }

    private void initialize() {
        profileImg = findViewById(R.id.profile_picture);
        edit = findViewById(R.id.edit_button);
        username = findViewById(R.id.username_text);
        //password = findViewById(R.id.password_text);
        description = findViewById(R.id.description_text);
        email = findViewById(R.id.email_text);
        goBack = findViewById(R.id.goBack);
        post = findViewById(R.id.add_post);
        userPostList = findViewById(R.id.post_list);

        adapter = new PostListAdapter(this, new ArrayList<>(), userOwned);
    }





}