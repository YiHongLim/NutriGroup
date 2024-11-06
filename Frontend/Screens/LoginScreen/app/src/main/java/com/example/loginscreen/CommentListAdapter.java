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

import java.util.List;

public class CommentListAdapter extends ArrayAdapter<CommentObject> {
    private List<CommentObject> comments;
    private Context context;


    public CommentListAdapter(Context context, List<CommentObject> comments) {
        super(context, 0, comments);
        this.comments = comments;
        this.context = context;

    }

    @SuppressLint("SetTextI18n")
    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        // Get the data item for this position
        CommentObject item = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.comment_list_layout, parent, false);
        }

        TextView username = convertView.findViewById(R.id.comment_username);
        TextView comment = convertView.findViewById(R.id.user_comment);

        assert item != null;

        username.setText(item.getUser());
        comment.setText(item.getComment());



        return convertView;
    }


}
