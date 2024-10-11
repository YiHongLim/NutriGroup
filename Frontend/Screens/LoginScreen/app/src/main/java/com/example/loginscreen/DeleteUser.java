package com.example.loginscreen;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import com.android.volley.AuthFailureError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import android.view.View;
import android.widget.Toast;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class DeleteUser extends AppCompatActivity {

    Button delete, btlogin;
    TextView deleteTitle, user, pass, passconfirmed;
    EditText useredit, passedit, passconfedit;
    String username, password, confirmedpass;

    //public static final String URL_GET_USERS = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/users";
    //public static final String URL_DELETE_REQ = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/username";
    //public stat final String URL_GET_USERS =  "http://coms-3090-071.class.las.iastate.edu:8080/users"
    //public stat final String URL_DELETE_REQ = "https://http://coms-3090-071.class.las.iastate.edu:8080/users/delete/username


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.delete_user_page);

        delete = findViewById(R.id.deleteUserButton);
        btlogin = findViewById(R.id.backToLoginButton);

        deleteTitle = findViewById(R.id.deleteUserTitle);
        user = findViewById(R.id.usernameLabel);
        pass = findViewById(R.id.passwordLabel);
        passconfirmed = findViewById(R.id.confirmPasswordLabel);

        useredit = findViewById(R.id.usernameInput);
        passedit = findViewById(R.id.passwordInput);
        passconfedit = findViewById(R.id.confirmPasswordInput);

        btlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DeleteUser.this, LoginScreen.class);
                startActivity(intent);
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                username = useredit.getText().toString();
                password = passedit.getText().toString();
                confirmedpass = passconfedit.getText().toString();

                if (username.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter a Username", Toast.LENGTH_LONG).show();
                } else if (password.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please enter a Password", Toast.LENGTH_LONG).show();
                } else if (confirmedpass.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Please confirm your password", Toast.LENGTH_LONG).show();
                } else if (!password.equals(confirmedpass)) {
                    Toast.makeText(getApplicationContext(), "Passwords do not match", Toast.LENGTH_LONG).show();
                } else {
                    fetchAllUsersAndDelete();
                }
            }
        });
    }

    private void fetchAllUsersAndDelete() {
        JsonObjectRequest getUsersRequest = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_USERS,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            String fetchedUsername = response.getString(username);
                            if (fetchedUsername.equals(username)) {
                                deleteUser();  // Call the delete function if username matches
                            } else {
                                Toast.makeText(getApplicationContext(), "User not found", Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(getApplicationContext(), "Error parsing user data", Toast.LENGTH_LONG).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Error fetching users: " + error.getMessage(), Toast.LENGTH_LONG).show();
                        error.printStackTrace();
                    }
                }
        );

        Volley.newRequestQueue(getApplicationContext()).add(getUsersRequest);
    }

    private void deleteUser() {
        JSONObject deleteBody = new JSONObject();
        try {
            deleteBody.put("username", username);
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(getApplicationContext(), "Error creating JSON request", Toast.LENGTH_SHORT).show();
            return;
        }

        JsonObjectRequest deleteRequest = new JsonObjectRequest(
                Request.Method.DELETE,
                URL_DELETE_REQ,
                deleteBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(getApplicationContext(), "User deleted successfully", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Error deleting user: " + error.getMessage(), Toast.LENGTH_LONG).show();
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }
        };

        Volley.newRequestQueue(getApplicationContext()).add(deleteRequest);
    }
}
