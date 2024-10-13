package com.example.loginscreen;

import android.widget.TextView;
import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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
import java.util.Map;

import androidx.appcompat.app.AppCompatActivity;

public class AddGroup extends AppCompatActivity {
        TextView desc,gname;
        EditText descedit, nameedit;
        Button back, add;
        String gstring, dstring;
        //String URL_JSON_ARRAY_POST = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/addgroups";
        String URL_JSON_ARRAY_POST = "http://coms-3090-071.class.las.iastate.edu:8080/groups";

        protected void onCreate(Bundle SavedInstanceState) {
                super.onCreate(SavedInstanceState);
                setContentView(R.layout.create_group);

                desc = findViewById(R.id.group_description_textview);
                gname = findViewById(R.id.group_name_textview);

                descedit = findViewById(R.id.group_description);
                nameedit = findViewById(R.id.group_name);

                back = findViewById(R.id.back_to_groups_button);
                add = findViewById(R.id.confirm_add_button);

                //sets the onclick listeners for the buttons
                back.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                                startActivity(new Intent(AddGroup.this, GroupDashboard.class));
                        }
                });

                add.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                                addToDatabase();
                        }
                });

        }

        private void addToDatabase() {

                //changes edit text into a string
                gstring = nameedit.toString();
                dstring = descedit.toString();

                // Converts the input into a JSONObject.
                JSONObject postBody = new JSONObject();
                try {
                       postBody.put("groupName", gstring.toString());
                       postBody.put("description:", dstring);
                       postBody.put("groupsize:", "1"); //sets the value as 1, since you created the group, you are the only member.
                } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(getApplicationContext(), "Error creating JSON request", Toast.LENGTH_SHORT).show();
                        return;
                }

                JsonObjectRequest request = new JsonObjectRequest(
                        Request.Method.POST,
                        URL_JSON_ARRAY_POST,
                        postBody,
                        new Response.Listener<JSONObject>() {
                                @Override
                                public void onResponse(JSONObject response) {
                                        Toast.makeText(getApplicationContext(), "Group Successfully Created", Toast.LENGTH_SHORT).show();
                                }
                        },
                        new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {
                                        Toast.makeText(getApplicationContext(), "Error Creating a Group: " + error.getMessage(), Toast.LENGTH_LONG).show();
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

                // Adding request to the request queue (Always do this)
                VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
        }
}

