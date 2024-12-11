package com.example.loginscreen;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightliftListAdapter extends ArrayAdapter<WeightliftObject>{
    private List<WeightliftObject> weights;
    private Context context;
    private String URL_DEL_WEIGHT;


    public WeightliftListAdapter(Context context, List<WeightliftObject> weights) {
        super(context, 0);
        this.weights = weights;
        this.context = context;

    }

    @SuppressLint("SetTextI18n")
    @NonNull
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        WeightliftObject weight = getItem(position);

        if(convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.weight_list, parent, false);
        }

        TextView weightName = convertView.findViewById(R.id.weightlifting_name);
        TextView sets = convertView.findViewById(R.id.sets_value);
        TextView reps = convertView.findViewById(R.id.reps_value);
        TextView lbs = convertView.findViewById(R.id.weight_value);
        Button delete = convertView.findViewById(R.id.delete_button);

        weightName.setText(weight.getWeightName());
        sets.setText(Integer.toString(weight.getSets()));
        reps.setText(Integer.toString(weight.getReps()));
        lbs.setText(Integer.toString(weight.getWeight()));

        assert weight != null;

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteWeight(weight, position);
            }
        });


        return convertView;
    }


    private void deleteWeight(WeightliftObject weight, int position) {
        // Use the actual endpoint
        //String URL_DEL_WEIGHT = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/deleteweight";
        String URL_DEL_WEIGHT = "http://coms-3090-071.class.las.iastate.edu:8080/weightlifting/" + UserSessionSingleton.getInstance().getUserId();
        StringRequest deletePostReq = new StringRequest(
                Request.Method.DELETE,
                URL_DEL_WEIGHT,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(context, "Weightlifting Successfully Deleted", Toast.LENGTH_LONG).show();

                        // Validate the position before removing the item
                        if (position >= 0 && position < weights.size()) {
                            weights.remove(1);
                            notifyDataSetChanged();
                            Log.d("Deletion Success", "Weightlifting item at position " + position + " deleted.");
                        } else {
                            Log.e("Deletion Error", "Invalid position: " + position + ", List size: " + weights.size());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "Deletion failed", Toast.LENGTH_LONG).show();
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                // No parameters needed for DELETE request
                return null;
            }
        };

        Volley.newRequestQueue(context).add(deletePostReq);
    }


}
