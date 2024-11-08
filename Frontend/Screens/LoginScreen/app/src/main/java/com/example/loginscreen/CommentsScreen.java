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

    private final String POST_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/postcoment";
    private String GET_COMMENT_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/comments";




    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.comments);

        initialize();
        long postId = getIntent().getLongExtra("POSTID", -1);

        if(postId != -1) {
            Log.d("Comments: ", "loading comments for post ID: " + postId);
        } else {
            //GET_COMMENT_URL += String.valueOf(postId);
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

        JsonArrayRequest jsonArrayReq = new JsonArrayRequest(
                Request.Method.GET,
                GET_COMMENT_URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response: ", response.toString());

                        adapter.clear();

                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject jsonObject = response.getJSONObject(i);

                                String commentUsername = jsonObject.getString("username");
                                String comm = jsonObject.getString("comment");

                                CommentObject commentItem = new CommentObject(commentUsername, comm);
                                adapter.add(commentItem);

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
     * Post method to post comment on a post
     * NEED TO GRAB USER ID
     */
    private void postComment() {

        comment = commentEdit.toString();

        JSONObject postBody = new JSONObject();
        try {
            //postBody.put("username", UserSessionSingleton.getInstance().getUsername());
            postBody.put("username", "mikhail");
            postBody.put("comment", comment);
            // postBody.put("id", id);
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Error posting comment", Toast.LENGTH_LONG).show();
            return;
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                POST_URL,
                postBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(getApplicationContext(), "Comment posted", Toast.LENGTH_LONG).show();
                        adapter.notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Comment failed to post", Toast.LENGTH_LONG).show();
                        error.printStackTrace();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);


    }

    private void initialize() {
        postUsername = findViewById(R.id.post_username);
        postCaption = findViewById(R.id.post_caption);

        commentList = findViewById(R.id.comment_list);

        commentEdit = findViewById(R.id.post_comment);

        postComment = findViewById(R.id.post_comment_btn);
        goBack = findViewById(R.id.comment_back);
        refresh = findViewById(R.id.refresh);

        adapter = new CommentListAdapter(this, new ArrayList<>());
    }


}
