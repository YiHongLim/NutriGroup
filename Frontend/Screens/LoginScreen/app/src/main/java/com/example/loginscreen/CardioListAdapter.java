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

public class CardioListAdapter extends ArrayAdapter<CardioObject> {

    private List<CardioObject> cardios;
    private Context context;
    private String URL_DEL_CARDIO;

    public CardioListAdapter(Context context, List<CardioObject> cardios) {
        super(context, 0);
        this.cardios = cardios;
        this.context = context;
    }

    @NonNull
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        CardioObject cardio = getItem(position);

        if(convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.cardio_list, parent, false);
        }

        assert cardio != null;

        TextView cardioName = convertView.findViewById(R.id.cardio_name);
        TextView duration = convertView.findViewById(R.id.duration_value);
        TextView intensity = convertView.findViewById(R.id.intensity_value);
        TextView calories = convertView.findViewById(R.id.calories_value);
        Button delete = convertView.findViewById(R.id.delete_button);

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteCardio(cardio, position);
            }
        });

        return convertView;
    }

    private void deleteCardio(CardioObject cardio, int position) {
        URL_DEL_CARDIO = "http://coms-3090-071.class.las.iastate.edu:8080/cardio/" + String.valueOf(cardio.getCardioId());


        StringRequest deletePostReq = new StringRequest(
                Request.Method.DELETE,
                URL_DEL_CARDIO,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(context, "Cardio Successfully Deleted", Toast.LENGTH_LONG).show();
                        cardios.remove(position);
                        notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "Deletion failed", Toast.LENGTH_LONG).show();
                        Log.e("Volley Error: ", error.toString());
                    }
                }
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                // Add Authorization header (replace with actual token from your session)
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
