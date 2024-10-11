package com.example.loginscreen;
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
public class AddFood extends AppCompatActivity{

    Button goBack, add;
    EditText name, cal, pro, carb, fat, serv;
    String URL_JSON_ARRAY_POST = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/newFood";
    //String URL_JSON_ARRAY_POST = "https://coms-3090-071.class.las.iastate.edu/newFood";
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_food);
        initialize();
        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(AddFood.this, Dashboard.class));
            }
        });

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (name.getText().toString().isEmpty() ||
                cal.getText().toString().isEmpty() ||
                pro.getText().toString().isEmpty() ||
                carb.getText().toString().isEmpty() ||
                fat.getText().toString().isEmpty() ||
                serv.getText().toString().isEmpty()) {
                    Toast.makeText(getApplicationContext(), "At least one field is empty", Toast.LENGTH_LONG).show();
                } else {
                    // Now check if the macros (cal, pro, carb, fat) contain valid numbers
                    try {
                        // Try to parse them as doubles
                        double calories = Double.parseDouble(cal.getText().toString());
                        double protein = Double.parseDouble(pro.getText().toString());
                        double carbohydrates = Double.parseDouble(carb.getText().toString());
                        double fats = Double.parseDouble(fat.getText().toString());
                        double seringSize = Double.parseDouble(serv.getText().toString());


                        // If parsing was successful, proceed with adding the item

                        JSONObject postObj = new JSONObject();
                        postObj.put("name", name.getText().toString());
                        postObj.put("calories", Integer.parseInt(cal.getText().toString()));
                        postObj.put("carbohydrates", Integer.parseInt(carb.getText().toString()));
                        postObj.put("protein", Integer.parseInt(pro.getText().toString()));
                        postObj.put("fat", Integer.parseInt(fat.getText().toString()));
                        postObj.put("servingSize", Integer.parseInt(serv.getText().toString()));



                        makeStringReqWithBody(postObj);


                    } catch (NumberFormatException e) {
                        // If any of the inputs is not a valid double, show an error message
                        Toast.makeText(getApplicationContext(), "Please enter valid numbers for the macros", Toast.LENGTH_LONG).show();
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }


            }
        });

    }



    private void makeStringReqWithBody(JSONObject jsonBody) {
        final String mRequestBody = jsonBody.toString();

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_JSON_ARRAY_POST,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the successful response here
                        Log.d("Volley Response", response);
                        Toast.makeText(getApplicationContext(), "Item added successfully", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(AddFood.this, Dashboard.class));
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle any errors that occur during the request
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                try {
                    return mRequestBody == null ? null : mRequestBody.getBytes("utf-8");
                } catch (UnsupportedEncodingException uee) {
                    VolleyLog.d("Unsupported Encoding while trying to get the bytes of %s using %s", mRequestBody, "utf-8");
                    return null;
                }
            }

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

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }

    private void initialize() {
        goBack = findViewById(R.id.go_back_button);
        add = findViewById(R.id.add_food_button);

        name = findViewById(R.id.food_name);
        cal = findViewById(R.id.user_calories);
        pro = findViewById(R.id.user_protein);
        carb = findViewById(R.id.user_carbs);
        fat = findViewById(R.id.user_fat);
        serv = findViewById(R.id.serving_size);

    }
}
