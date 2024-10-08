package com.example.loginscreen;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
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
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;


public class RegisterScreen extends AppCompatActivity {

    Button register, btlogin; //Initializes the buttons for the register page
    TextView regtitle, fnametext, lnametext, usertext, passtext, emailtext; //Initializes the textviews for the page.
    EditText fnameEdit, lnameedit, useredit, passedit, emailedit; //Initializes the edittext for the page.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_screen); //Sets the screen to register screen

        //Initializes the Buttons for the screen
        btlogin = findViewById(R.id.backToLoginButton);
        register = findViewById(R.id.signupButton);

        //Initializes the Text for the textview
        regtitle = findViewById(R.id.registrationTitle);
        fnametext = findViewById(R.id.firstNameLabel);
        lnametext = findViewById(R.id.lastNameLabel);
        usertext = findViewById(R.id.usernameLabel);
        passtext = findViewById(R.id.passwordLabel);
        emailtext = findViewById(R.id.emailLabel);

        //Initializes the Text for editText
        fnameEdit = findViewById(R.id.firstNameInput);
        lnameedit = findViewById(R.id.lastNameInput);
        useredit = findViewById(R.id.usernameInput);
        passedit = findViewById(R.id.passwordInput);
        emailedit = findViewById(R.id.emailInput);






    }


}
