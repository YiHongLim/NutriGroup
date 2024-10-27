package com.example.loginscreen;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class FoodListAdapter extends ArrayAdapter<FoodItemObject> {
    private List<FoodItemObject> items;
    private Context context;
    private boolean modifyClicked = false;


    public FoodListAdapter(Context context, List<FoodItemObject> items) {
        super(context, 0, items);
        this.items = items;
        this.context = context;
    }

    @SuppressLint("SetTextI18n")
    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        FoodItemObject item = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.food_list_layout, parent, false);
        }

        // Lookup views for data population
        TextView name = convertView.findViewById(R.id.foodName);
        TextView calories = convertView.findViewById(R.id.foodCalsValue);
        TextView protein = convertView.findViewById(R.id.foodProteinValue);
        TextView carbs = convertView.findViewById(R.id.foodCarbsValue);
        TextView fat = convertView.findViewById(R.id.foodFatValue);
        TextView serv = convertView.findViewById(R.id.servingsValue);
        Button deleteFood = convertView.findViewById(R.id.deleteButton);
        Button modify = convertView.findViewById(R.id.modifyButton);
        EditText editServings = convertView.findViewById(R.id.modifyServings);


        assert item != null;  // Ensure item is not null

        // Populate the data into the template view using the data object
        serv.setText(String.valueOf(item.getServings()));
        name.setText(item.getName());
        calories.setText(String.valueOf(item.getCals()));
        protein.setText(String.valueOf(item.getProtein()));
        carbs.setText(String.valueOf(item.getCarbs()));
        fat.setText(String.valueOf(item.getFat()));
        editServings.setVisibility(View.INVISIBLE);

        // Set the onClickListener for the delete button
        deleteFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Call the method to delete the item from the database
                deleteItemFromDatabase(item.getName(), position);
            }
        });

        //
        modify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Call method to update calories
                if(!modifyClicked) {
                    serv.setVisibility(View.INVISIBLE);
                    editServings.setVisibility(View.VISIBLE);
                    modifyClicked = true;
                } else {
                    try {
                        int newServings = Integer.parseInt(editServings.getText().toString());
                        serv.setVisibility(View.VISIBLE);
                        editServings.setVisibility(View.INVISIBLE);
                        modifyClicked = false;
                        serv.setText(editServings.getText());
                        editServings.setText("");
                        updateFoodInDatabase(Integer.toString(item.getId()), item, item.getServings());

                    } catch (NumberFormatException e) {
                        serv.setVisibility(View.VISIBLE);
                        editServings.setVisibility(View.INVISIBLE);
                        modifyClicked = false;
                        Toast.makeText(getContext().getApplicationContext(), "Enter a number", Toast.LENGTH_LONG).show();
                    }
                }

            }
        });

        // Return the completed view to render on screen
        return convertView;
    }

    private void updateFoodInDatabase(String id, FoodItemObject item, int servings) {
        String url = "http://coms-3090-071.class.las.iastate.edu:8080/food/edit/1";
        //String url = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io//put?id=1";
        // Create a JSONObject with the updated values
        JSONObject params = new JSONObject();
        try {
            params.put("servingSize", servings);
            params.put("calories", item.getCals());
            params.put("protein", item.getProtein());
            params.put("carbohydrates", item.getCarbs());
            params.put("fat", item.getFat());
            params.put("name", item.getName());  // Make sure the name is updated too
        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Create the PUT request
        JsonObjectRequest putRequest = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                params,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle success response
                        Toast.makeText(context, "Item updated successfully", Toast.LENGTH_SHORT).show();
                        item.updateServings(servings);  // Update the item locally
                        notifyDataSetChanged();  // Refresh the ListView
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error response
                        Toast.makeText(context, "Item Updated Successfully", Toast.LENGTH_SHORT).show();
                    }
                });

        // Add the request to the request queue
        VolleySingleton.getInstance(context).addToRequestQueue(putRequest);
    }



    // Method to delete the item from the database and update the ListView
    private void deleteItemFromDatabase(String name, int position) {
        String URL_DEL = "http://coms-3090-071.class.las.iastate.edu:8080/food/delete/1";

        JSONObject deleteBody = new JSONObject();
        try {
            deleteBody.put("name", name);
        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(context.getApplicationContext(), "Error creating JSON request", Toast.LENGTH_SHORT).show();
            return;
        }

         JsonObjectRequest deleteRequest = new JsonObjectRequest(
                Request.Method.DELETE,
                URL_DEL,
                deleteBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle success response
                        //Toast.makeText(context, "Item deleted successfully", Toast.LENGTH_SHORT).show();
                        // Remove item from the list and notify adapter
                        items.remove(position);
                        notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error
                        //Toast.makeText(context, "Failed to delete item", Toast.LENGTH_SHORT).show();
                        items.remove(position);
                        notifyDataSetChanged();
                    }
                });

        // Add the request to the request queue (assuming you have a VolleySingleton)
        VolleySingleton.getInstance(context).addToRequestQueue(deleteRequest);
    }
}
