package com.example.loginscreen;

import android.widget.ArrayAdapter;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

public class NotificationListAdapter extends ArrayAdapter<NotificationObject> {

    private List<NotificationObject> notifications;
    private Context context;

    String URL_DEL_NOTI = "";

    public NotificationListAdapter(Context context, List<NotificationObject> notifications) {
        super(context, 0, notifications);
        this.context = context;
        this.notifications = notifications;


    }

    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        NotificationObject notification = getItem(position);

        if(convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.notification_list_layout, parent, false);
        }

        TextView notiUserName = convertView.findViewById(R.id.user_text);
        TextView notiText = convertView.findViewById(R.id.noti_text);
        Button notiDel = convertView.findViewById(R.id.noti_delete);
        Button goToComment = convertView.findViewById(R.id.go_to_comment);


        assert notification != null;

        notiUserName.setText(String.valueOf(notification.getNotiUsername()));
        notiText.setText(String.valueOf(notification.getNotiContent()));


        // if the notification is a like notification, hide the go to comment button
        if(notiText.getText().toString().contains("liked")) {
            goToComment.setVisibility(View.INVISIBLE);
        } else {
            goToComment.setVisibility(View.INVISIBLE);
        }

        // got to the comment section
        goToComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, CommentsScreen.class);
                // intent.putExtra("POSTID", notifications.getPostId());
                context.startActivity(intent);
            }
        });

        // delete method
        notiDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                URL_DEL_NOTI = "http://coms-3090-071.class.las.iastate.edu:8080/notifications/" + notification.getNotificationID();

                StringRequest deleteNotiReq = new StringRequest(
                        Request.Method.DELETE,
                        URL_DEL_NOTI,
                        new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                Toast.makeText(context, "Notifcation Deleted", Toast.LENGTH_LONG).show();
                                notifications.remove(position);
                                notifyDataSetChanged();
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                Toast.makeText(context, "Notification not deleted", Toast.LENGTH_LONG).show();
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

                Volley.newRequestQueue(context).add(deleteNotiReq);
            }
        });

        return convertView;
    }




}
