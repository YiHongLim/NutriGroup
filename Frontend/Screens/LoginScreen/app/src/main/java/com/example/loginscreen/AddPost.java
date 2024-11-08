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
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class AddPost extends AppCompatActivity {

    private Button upload, post, goBack;
    private EditText caption;
    private ImageView imgPreview;
    private Uri selectedUri;

    private ActivityResultLauncher<String> mGetContent;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_post);
        initialize();

        // allows user to upload image
        mGetContent = registerForActivityResult(new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri == null) {
                        selectedUri = uri;
                        imgPreview.setImageURI(selectedUri);
                    }

                });
        upload.setOnClickListener(v -> mGetContent.launch("image/*"));
        post.setOnClickListener(v -> uploadImage());

        // go back to userInfo
        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AddPost.this, UserInfo.class));
            }
        });

    }

    private void uploadImage() {

    }

    private void initialize() {
        upload = findViewById(R.id.buttonUploadImage);
        post = findViewById(R.id.buttonPost);
        goBack = findViewById(R.id.goBack);

        caption = findViewById(R.id.editTextCaption);

        imgPreview = findViewById(R.id.imagePreview);
    }
}
