package com.example.loginscreen;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.List;

public class FriendListAdapter extends ArrayAdapter<FriendListObject> {
    private List<FriendListObject> friends;
    private Context context;

    public FriendListAdapter(Context context, List<FriendListObject> friends) {
        super(context, 0, friends);
        this.context = context;
        this.friends = friends;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        FriendListObject friend = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.friends_list_layout, parent, false);
        }

        TextView username = convertView.findViewById(R.id.userValue);
        Button addFriendButton = convertView.findViewById(R.id.addFriendButton);
        Button deleteFriendButton = convertView.findViewById(R.id.deleteFriendButton);

        if (friend != null) {
            username.setText(friend.getUsername());
        }

        addFriendButton.setOnClickListener(v -> addFriend(friend));
        deleteFriendButton.setOnClickListener(v -> removeFriend(friend, position));

        return convertView;
    }

    private void addFriend(FriendListObject friend) {
        String url = "http://coms-3090-071.class.las.iastate.edu:8080/friends/add/" + friend.getUsername() + "/" + UserSessionSingleton.getInstance().getUsername();  // Correct API endpoint

        StringRequest addRequest = new StringRequest(Request.Method.POST, url,
                response -> Toast.makeText(context, "Friend added successfully", Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(context, "Error adding friend", Toast.LENGTH_SHORT).show()) {
            @Override
            public byte[] getBody() {
                return String.format("{\"username\": \"%s\"}", friend.getUsername()).getBytes();
            }
        };

        Volley.newRequestQueue(context).add(addRequest);
    }

    private void removeFriend(FriendListObject friend, int position) {
        String url = "http://coms-3090-071.class.las.iastate.edu:8080/friends/remove/" + friend.getUsername() + "/" + UserSessionSingleton.getInstance().getUsername();  // Correct API endpoint

        StringRequest deleteRequest = new StringRequest(Request.Method.DELETE, url,
                response -> {
                    Toast.makeText(context, "Friend removed successfully", Toast.LENGTH_SHORT).show();
                    friends.remove(position);
                    notifyDataSetChanged();
                },
                error -> Toast.makeText(context, "Error removing friend", Toast.LENGTH_SHORT).show()) {
            @Override
            public byte[] getBody() {
                return String.format("{\"username\": \"%s\"}", friend.getUsername()).getBytes();
            }
        };

        Volley.newRequestQueue(context).add(deleteRequest);
    }
}
