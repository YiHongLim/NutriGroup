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
    private Button goBack, postComment;
    private EditText comment;




    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.comments);

        initialize();


    }

    /**
     * Get method to get all comments on a post
     */
    private void getPostComemnts() {

    }

    /**
     * Post method to post comment on a post
     */
    private void postComment() {

    }

    private void initialize() {
        postUsername = findViewById(R.id.post_username);
        postCaption = findViewById(R.id.post_caption);

        commentList = findViewById(R.id.comment_list);

        comment = findViewById(R.id.post_comment);

        postComment = findViewById(R.id.post_comment_btn);
        goBack = findViewById(R.id.comment_back);

    }


}
