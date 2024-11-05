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

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import java.util.List;

import android.widget.ArrayAdapter;

public class PostListAdapter extends ArrayAdapter<PostItemObject> {

    private List<PostItemObject> posts;
    private Context context;
    private long postId;

    /**
     * Constructer for PostListAdapter
     * @param context
     * @param posts
     */
    public PostListAdapter(Context context, List<PostItemObject> posts) {
        super(context, 0, posts);
        this.posts = posts;
        this.context = context;
    }

    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Get the post data for the post in this position
        PostItemObject post = getItem(position);

        // Check if an existing view is being reused, otherwise inflate the view
        if(convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.post_list_layout, parent, false);
        }

        TextView like_count = convertView.findViewById(R.id.like_amount);
        TextView comment_count = convertView.findViewById(R.id.comment_amount);
        TextView postUsername = convertView.findViewById(R.id.username);
        TextView post_caption = convertView.findViewById(R.id.caption);
        Button likeButton = convertView.findViewById(R.id.like_button);
        Button commentButton = convertView.findViewById(R.id.comment_button);

        assert post != null;

        // Populate the data
        like_count.setText(String.valueOf(post.getLikes()));
        comment_count.setText(String.valueOf(post.getComments()));
        postUsername.setText(post.getPostUsername());
        post_caption.setText(post.getCaption());

        postId = post.getPostId();

        // On click listeners for add and comment
        likeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // call put method, as well as websocket notification
            }
        });

        commentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // go to comments screen

            }
        });


        return convertView;
    }


}
