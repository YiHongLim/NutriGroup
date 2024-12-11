package com.example.loginscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;


import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;

public class AddPost extends AppCompatActivity {

    private Button post, goBack;
    private EditText caption, image;


    private ActivityResultLauncher<String> mGetContent;

    //private String POST_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/addpost";
    private String POST_URL = "http://coms-3090-071.class.las.iastate.edu:8080/posts/" + UserSessionSingleton.getInstance().getUserId();
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_post);
        initialize();


        post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    uploadImage();
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        // go back to userInfo
        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AddPost.this, UserInfo.class));
            }
        });

    }



    private void uploadImage() throws JSONException {
        // check to see if either image preview or caption is null, if not null then run post method.
        if(image.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_LONG).show();
        } else if(caption.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please enter a caption", Toast.LENGTH_LONG).show();
        } else {
            // Create JSON Object to represent the Post
            JSONObject postBody = new JSONObject();
            postBody.put("username", UserSessionSingleton.getInstance().getUsername());
            postBody.put("content", caption.getText().toString());
            postBody.put("imageUrl", image.getText().toString());
            postBody.put("likeCount", 0);
            postBody.put("commentCount", 0);

            // Ensure no manual ID is set here unless your backend requires it
            // If the backend uses auto-generated IDs, you should omit the "id" field
            // postBody.put("id", 3);

            // Create the StringRequest
            StringRequest request = new StringRequest(
                    Request.Method.POST,
                    POST_URL,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            Log.d("Volley Response: ", response);
                            Toast.makeText(getApplicationContext(), "Post added", Toast.LENGTH_LONG).show();
                            startActivity(new Intent(AddPost.this, UserInfo.class));
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // Handle the error
                            Toast.makeText(getApplicationContext(), "Post not added", Toast.LENGTH_LONG).show();
                            Log.e("Volley Error: ", error.toString());
                        }
                    }
            ) {
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    HashMap<String, String> headers = new HashMap<>();
                    // Set Content-Type header to indicate you're sending JSON
                    headers.put("Content-Type", "application/json");
                    return headers;
                }

                @Override
                public byte[] getBody() throws AuthFailureError {
                    return postBody.toString().getBytes(StandardCharsets.UTF_8); // Convert the JSON body to byte array
                }
            };

            // Add the request to the Volley request queue
            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
        }
    }


    private void initialize() {
        post = findViewById(R.id.buttonPost);
        goBack = findViewById(R.id.goBack);

        caption = findViewById(R.id.editTextCaption);
        image = findViewById(R.id.editImageUrl);
    }
}
