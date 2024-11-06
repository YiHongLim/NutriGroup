package com.example.loginscreen;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class GroupListAdapter extends ArrayAdapter<GroupObject> {

    private List<GroupObject> items;
    private Context context;


    public GroupListAdapter(Context context, List<GroupObject> items) {
        super(context, 0, items);
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public View getView(int pos, View convertView, @NonNull ViewGroup p) {
        GroupObject item = getItem(pos);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.group_list_layout, p, false);

        }

        TextView name = convertView.findViewById(R.id.groupName);
        TextView groupSize = convertView.findViewById(R.id.groupSizeValue);
        TextView description = convertView.findViewById(R.id.description_text);
        Button joinGroup = convertView.findViewById(R.id.joinButton);
        Button deleteGroup = convertView.findViewById(R.id.deleteButton);
        Button viewGroup = convertView.findViewById(R.id.viewGroupButton);

        assert item != null; //checks to ensure that the value of the item is not null

        name.setText(item.getName());
        description.setText(item.getDescription());
        groupSize.setText(item.getGroupsize());


        //sets an on click listener for when a user clicks on the join group button
        joinGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String gs = groupSize.getText().toString();
                int ngs;
               try {
                    ngs = Integer.parseInt(gs) + 1;
                } catch (NumberFormatException e) {
                   Toast.makeText(context, "You have officially joined the group", Toast.LENGTH_SHORT).show();
                  return;
                }

                groupSize.setText(String.valueOf(ngs));
                GroupUpdate(ngs, item);
            }
        });

        //sets a click listener for when the user wants to delete a group
        deleteGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteGroupDB(item.getID(), item);
            }
        });

        viewGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, SingleGroupDashboard.class);
                context.startActivity(intent);
            }
        });

        return convertView;


    }

    private void GroupUpdate(int newGroupSize, GroupObject item) {
        String UPDATE_URL = "http://coms3090-071.class.las.iastate.edu:8080/groups/" + item.getID();

        JSONObject object = new JSONObject();
        try {
            object.put("groupsize", newGroupSize);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest put = new JsonObjectRequest(
                Request.Method.PUT,
                UPDATE_URL,
                object,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(context, "You have officially joined the group!", Toast.LENGTH_SHORT).show();
                        notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "Error joining the group: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
        );

        Volley.newRequestQueue(context).add(put);
    }

    private void deleteGroupDB(long id, GroupObject item) {
        //String DELETE_URL = "https://39741678-d9c2-425f-8b92-fc7b5f7e5af8.mock.pstmn.io/deleteGroup"; //GET THIS URL FROM HONG
        String DELETE_URL = "http://coms-3090-071.class.las.iastate.edu:8080/groups/" + item.getID();

        JsonObjectRequest deleteRequest = new JsonObjectRequest(
                Request.Method.DELETE,
                DELETE_URL,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Toast.makeText(context, "Group has been deleted", Toast.LENGTH_SHORT).show();
                        notifyDataSetChanged();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(context, "Group has been Deleted", Toast.LENGTH_SHORT).show();
                        error.printStackTrace();
                    }
                }
        );

        Volley.newRequestQueue(context).add(deleteRequest);
    }
}
