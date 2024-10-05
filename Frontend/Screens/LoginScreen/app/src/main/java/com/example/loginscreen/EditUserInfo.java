package com.example.loginscreen;


import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;

import android.os.Bundle;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


import android.util.Log;
import android.view.View;
import android.widget.Switch;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;



import android.view.Menu;
import android.view.MenuItem;

public class EditUserInfo extends AppCompatActivity {

    ImageView bannerImg, profileImg;

    EditText editUsername, editFull, editDisc, editEmail, editPassword;
    TextView username, fullName, description, email, password;
    Button confirm;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.edit_user_info);
        // initialize helper for better organization due to number of elements
        initialize();










    }

    protected void initialize() {
        bannerImg = findViewById(R.id.banner_image);
        editUsername = findViewById(R.id.username_edit);
        editDisc = findViewById(R.id.description_edit);
        editEmail = findViewById(R.id.email_edit);
        editPassword = findViewById(R.id.password_edit);
        editFull = findViewById(R.id.name_edit);
        confirm = findViewById(R.id.confirm_button);
    }

    private void setEdit() {

    }

}
