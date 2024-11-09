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
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;

public class AddPost extends AppCompatActivity {

    private Button upload, post, goBack;
    private EditText caption;
    private ImageView imgPreview;
    private Uri selectedUri;

    private ActivityResultLauncher<String> mGetContent;

    //private String POST_URL = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/addpost";
    private String POST_URL = "";
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_post);
        initialize();

        // allows user to upload image
        mGetContent = registerForActivityResult(new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        selectedUri = uri;
                        imgPreview.setImageURI(selectedUri);
                    } else {
                        Toast.makeText(this, "image not selected", Toast.LENGTH_LONG).show();
                    }

                });
        upload.setOnClickListener(v -> mGetContent.launch("image/*"));
        post.setOnClickListener(v -> {
            try {
                uploadImage();
            } catch (JSONException e) {
                throw new RuntimeException(e);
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
        if(selectedUri == null) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_LONG).show();
        } else if(caption.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please enter a caption", Toast.LENGTH_LONG).show();
        } else {

            JSONObject postBody = new JSONObject();
            postBody.put("username", UserSessionSingleton.getInstance().getUsername());
            postBody.put("caption", caption.getText().toString());
            postBody.put("imageUrl", "https://th.bing.com/th/id/OIP.6PIZAKtW_XVRUb5p4iUdyQHaFy?w=231&h=180&c=7&r=0&o=5&dpr=1.3&pid=1.7");
            postBody.put("likes", 0);
            postBody.put("comments", 0);
            postBody.put("id", 19281);

            JsonObjectRequest request = new JsonObjectRequest(
                    Request.Method.POST,
                    POST_URL,
                    postBody,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Log.d("Volley Response: ", response.toString());
                            Toast.makeText(getApplicationContext(), "post added", Toast.LENGTH_LONG).show();
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(getApplicationContext(), "post added", Toast.LENGTH_LONG).show();
                            Log.e("Volley Error: ", error.toString());
                        }
                    }

            ){
                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {
                    HashMap<String, String> headers = new HashMap<String, String>();
                    //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    //                headers.put("Content-Type", "application/json");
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

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);




        }



    }

    private void initialize() {
        upload = findViewById(R.id.buttonUploadImage);
        post = findViewById(R.id.buttonPost);
        goBack = findViewById(R.id.goBack);

        caption = findViewById(R.id.editTextCaption);

        imgPreview = findViewById(R.id.imagePreview);
    }
}
