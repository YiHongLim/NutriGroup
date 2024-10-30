package com.example.loginscreen;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

public class AddFood extends AppCompatActivity {

    Button goBack, add;
    EditText name, cal, pro, carb, fat, serv;
    String URL_JSON_ARRAY_POST = "https://coms-3090-071.class.las.iastate.edu/food/new";
    private String jsonBody;

    @Override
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
                    try {
                        // Parse inputs and ensure they're correct types
                        String foodName = name.getText().toString();
                        int calories = Integer.parseInt(cal.getText().toString());   // Parse as int
                        int protein = Integer.parseInt(pro.getText().toString());   // Parse as int
                        int carbohydrates = Integer.parseInt(carb.getText().toString()); // Parse as int
                        int fats = Integer.parseInt(fat.getText().toString());      // Parse as int
                        int servingSize = Integer.parseInt(serv.getText().toString()); // Parse as int

                        // Create a JSON object with the appropriate types
                        JSONObject postObj = new JSONObject();
                        postObj.put("name", foodName);
                        postObj.put("calories", calories);           // int type
                        postObj.put("carbohydrates", carbohydrates); // int type
                        postObj.put("protein", protein);             // int type
                        postObj.put("fat", fats);                    // int type
                        postObj.put("servingSize", servingSize);     // int type

                        // Convert the JSONObject to a string
                        // Call the method to send the JSON request as a string
                        makeJsonReq(postObj);

                    } catch (NumberFormatException e) {
                        // Show an error if there's an issue with number formatting
                        Toast.makeText(getApplicationContext(), "Please enter valid numbers for the macros", Toast.LENGTH_LONG).show();
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });
    }


    private void makeJsonReq(JSONObject postBody) {

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                URL_JSON_ARRAY_POST,
                postBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        Toast.makeText(getApplicationContext(), "Item added successfully", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(AddFood.this, Dashboard.class));
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                        Toast.makeText(getApplicationContext(), "Error adding food item: " + error.toString(), Toast.LENGTH_LONG).show();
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
