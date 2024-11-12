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

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class CommentsScreen extends AppCompatActivity{

    private TextView postUsername, postCaption;
    private ListView commentList;
    private Button goBack, postComment, refresh;
    private EditText commentEdit;
    private CommentListAdapter adapter;
    private String comment;
    private String id = "";
    private String POST_URL = "";
    private String GET_COMMENT_URL = "";
    private String GET_POST_BY_ID_URL = "";




    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.comments);

        initialize();
        long postId = getIntent().getLongExtra("POSTID", -1);

        id = String.valueOf(postId);
        if(postId != -1) {
            Log.d("Comments: ", "loading comments for post ID: " + id);
            GET_POST_BY_ID_URL = "http://coms-3090-071.class.las.iastate.edu:8080/posts/" + id;
        }



        // set adapter and get all comments for respective post
        commentList.setAdapter(adapter);
        getPostComemnts();

        // call post method
        postComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                postComment();
            }
        });

        // go back to social media screen
        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(CommentsScreen.this, SocialMedia.class));
            }
        });

        // refresh comment page
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(CommentsScreen.this, CommentsScreen.class));
            }
        });


    }

    /**
     * Get method to get all comments on a post
     */
    private void getPostComemnts() {
        // get post object by post id, access comments through it
        JsonObjectRequest objReq = new JsonObjectRequest(
                Request.Method.GET,
                GET_POST_BY_ID_URL,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            JSONArray commentsArray = response.getJSONArray("comments");

                            adapter.clear();
                            for (int i = 0; i < commentsArray.length(); i++) {
                                JSONObject commentObject = commentsArray.getJSONObject(i);
                                String comment = commentObject.getString("content");

                                CommentObject commentObj = new CommentObject(comment);
                                adapter.add(commentObj);
                                adapter.notifyDataSetChanged();

                            }

                        } catch (JSONException e) {
                            throw new RuntimeException(e);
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(objReq);
    }

    /**
     * Post method to post comment on a post
     * NEED TO GRAB USER ID
     */
    private void postComment() {
        // Ensure the comment input is properly fetched
        String comment = commentEdit.getText().toString();

        if (comment.isEmpty()) {
            Toast.makeText(getApplicationContext(), "Comment cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = UserSessionSingleton.getInstance().getUserId();
        String POST_URL = "http://coms-3090-071.class.las.iastate.edu:8080/comments/add/" + id + "/" + userId;

        JSONObject postBody = new JSONObject();
        try {
            postBody.put("user", Long.parseLong(UserSessionSingleton.getInstance().getUserId()));
            postBody.put("content", comment);
            //postBody.put("post", id);
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Error posting comment", Toast.LENGTH_LONG).show();
            return;
        }

        StringRequest request = new StringRequest(
                Request.Method.POST,
                POST_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the response
                        Toast.makeText(getApplicationContext(), "Comment posted", Toast.LENGTH_LONG).show();
                        adapter.notifyDataSetChanged(); // Update UI, if necessary
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error response
                        Toast.makeText(getApplicationContext(), "Comment failed to post", Toast.LENGTH_LONG).show();
                        error.printStackTrace();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                // Convert the JSON body to a byte array
                try {
                    return postBody.toString().getBytes("utf-8");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    return super.getBody();
                }
            }
        };

        // Add the request to the queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
    }

    private void initialize() {


        commentList = findViewById(R.id.comment_list);

        commentEdit = findViewById(R.id.post_comment);

        postComment = findViewById(R.id.post_comment_btn);
        goBack = findViewById(R.id.comment_back);
        refresh = findViewById(R.id.refresh);

        adapter = new CommentListAdapter(this, new ArrayList<>());
    }


}
