package com.example.loginscreen;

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
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;


import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostListAdapter extends ArrayAdapter<PostItemObject> {

    private List<PostItemObject> posts;
    private Context context;
    private boolean likeClicked = false;
    private boolean userOwned;
    private String URL_DEL_POST = "";
    private String username = UserSessionSingleton.getInstance().getUsername();

    private static final String CHANNEL_ID = "like_channel";
    private WebSocketClient webSocketClient;
    private static final String WEBSOCKET_URL = "ws://coms-3090-071.class.las.iastate.edu:8080/notification/johndoe";

    /**
     * Constructer for PostListAdapter
     * @param context
     * @param posts
     */
    public PostListAdapter(Context context, List<PostItemObject> posts, boolean userOwned) {
        super(context, 0, posts);
        this.posts = posts;
        this.context = context;
        this.userOwned = userOwned;
        createNotificationChannel();
        initWebSocket();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                // Show a permission request dialog to the user
                ActivityCompat.requestPermissions((Activity) context,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                        100); // 100 is the request code, you can choose any unique code here
            }
        }
    }


    // Initialize WebSocket connection
    private void initWebSocket() {
        try {
            URI uri = new URI(WEBSOCKET_URL);
            webSocketClient = new WebSocketClient(uri) {
                @Override
                public void onOpen(ServerHandshake handshakedata) {

                }

                @Override
                public void onMessage(String message) {
                    handleIncomingNotification(message);
                }

                @Override
                public void onClose(int code, String reason, boolean remote) {
                }

                @Override
                public void onError(Exception ex) {
                    ex.printStackTrace();
                }
            };

            webSocketClient.connect();
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    // Handle incoming messages and trigger notifications
    private void handleIncomingNotification(String message) {
        Log.d("Notification", "Received message: " + message);
        if (message.contains("Like Sent")) {
            sendLikeNotification(message);
            Log.d("Notification", "check");
        }
        else{
            message = "Like Sent!";
        }
    }

    // Send a notification to the user when a message is received via WebSocket
    private void sendLikeNotification(String message) {
        if (ActivityCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setContentTitle("Like Notification")
                    .setContentText(message)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true)
                    .setSmallIcon(android.R.drawable.ic_dialog_info);

            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
            notificationManager.notify((int) System.currentTimeMillis(), builder.build());
        } else {
            Log.d("Notification", "failed");
        }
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
        ImageView image = convertView.findViewById(R.id.post_image);
        Button delete = convertView.findViewById(R.id.delete);


        assert post != null;



        // Populate the data
        like_count.setText(String.valueOf(post.getLikes()));
        comment_count.setText(String.valueOf(post.getComments()));
        postUsername.setText(post.getPostUsername());
        post_caption.setText(post.getCaption());

        if(!userOwned) {
            delete.setVisibility(View.INVISIBLE);
        }

        /**
         * make method to determine whether to show delete button
         */
        String url = post.getImageUrl();

        // method to set image
        ImageRequest imageRequest = new ImageRequest(
                url,
                new Response.Listener<Bitmap>() {
                    @Override
                    public void onResponse(Bitmap response) {
                        image.setImageBitmap(response);
                    }
                },
                0,
                0,
                ImageView.ScaleType.FIT_XY,
                Bitmap.Config.RGB_565,
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        );

        VolleySingleton.getInstance(getContext()).addToRequestQueue(imageRequest);

        // On click listeners for add and comment
        likeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // URL for the POST and DELETE requests, assuming postId and userId are available
                long postId = post.getPostId();
                String userId = UserSessionSingleton.getInstance().getUserId();
                String URL_POST_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/likes/add/" + postId + "/" + userId;
                String URL_DELETE_REQ = "http://coms-3090-071.class.las.iastate.edu:8080/likes/remove/" + postId + "/" + userId;
                String URL_POST_NOTI = "http://coms-3090-071.class.las.iastate.edu:8080/notifications";
                // Check if the post has been liked
                if (!likeClicked) {
                    // Send POST request to add like
                    StringRequest postReq = new StringRequest(
                            Request.Method.POST,
                            URL_POST_REQ,
                            new Response.Listener<String>() {
                                @Override
                                public void onResponse(String response) {
                                    Log.d("Volley Response: ", response);
                                    Toast.makeText(context, response, Toast.LENGTH_LONG).show();
                                    like_count.setText(String.valueOf(post.getLikes() + 1));
                                    likeClicked = true; // Mark as liked
                                    sendLikeNotificationToServer();
                                }
                            },
                            new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {
                                    Log.e("Volley Error: ", error.toString());
                                }
                            }
                    )
                    {
                        @Override
                        public Map<String, String> getHeaders() throws AuthFailureError {
                            HashMap<String, String> headers = new HashMap<>();
                            headers.put("Content-Type", "application/json");
                            return headers;
                        }
                    };

                    // Add the POST request to the Volley request queue
                    Volley.newRequestQueue(context).add(postReq);

                    JSONObject postBody = new JSONObject();
                    try {
                        postBody.put("user", UserSessionSingleton.getInstance().getUserId());
                        postBody.put("content", "has liked your post!");
                        postBody.put("username", UserSessionSingleton.getInstance().getUsername());
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }


                    // Send POST request to add noti to user
                    StringRequest postNoti = new StringRequest(
                            Request.Method.POST,
                            URL_POST_NOTI,
                            new Response.Listener<String>() {
                                @Override
                                public void onResponse(String response) {
                                    Log.d("Volley Response: ", response);
                                    Toast.makeText(context, response, Toast.LENGTH_LONG).show();

                                }
                            },
                            new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {
                                    Log.e("Volley Error: ", error.toString());
                                }
                            }
                    )
                    {
                        @Override
                        public Map<String, String> getHeaders() throws AuthFailureError {
                            HashMap<String, String> headers = new HashMap<>();
                            headers.put("Content-Type", "application/json");
                            return headers;
                        }

                        @Override
                        public byte[] getBody() throws AuthFailureError {
                            return postBody.toString().getBytes(StandardCharsets.UTF_8); // Convert the JSON body to byte array
                        }
                    };

                    // Add the POST request to the Volley request queue
                    Volley.newRequestQueue(context).add(postNoti);






                } else {
                    // Send DELETE request to remove like
                    StringRequest deleteReq = new StringRequest(
                            Request.Method.DELETE,
                            URL_DELETE_REQ,
                            new Response.Listener<String>() {
                                @Override
                                public void onResponse(String response) {
                                    Log.d("Volley Response: ", response);
                                    Toast.makeText(context, response, Toast.LENGTH_LONG).show();
                                    like_count.setText(String.valueOf(post.getLikes()));
                                    likeClicked = false; // Mark as unliked
                                }
                            },
                            new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {
                                    Log.e("Volley Error: ", error.toString());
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

                    // Add the DELETE request to the Volley request queue
                    Volley.newRequestQueue(context).add(deleteReq);
                }
            }
        });



        commentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // go to comments screen
                Intent intent = new Intent(context, CommentsScreen.class);
                intent.putExtra("POSTID", post.getPostId());
                context.startActivity(intent);
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                URL_DEL_POST = "http://coms-3090-071.class.las.iastate.edu:8080/posts/" + post.getPostId();

                StringRequest deletePostReq = new StringRequest(
                        Request.Method.DELETE,
                        URL_DEL_POST,
                        new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                Toast.makeText(context, "Post Successfully Deleted", Toast.LENGTH_LONG).show();
                                posts.remove(position);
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
        });


        return convertView;
    }

    // Send a like message to the WebSocket server when the user clicks the like button
    private void sendLikeNotificationToServer() {
        String message = "User " + username + " liked your post!";
        if (webSocketClient != null && webSocketClient.isOpen()) {
            webSocketClient.send(message);
            Log.d("WebSocket", "Message sent: " + message);
        } else {
            Log.e("WebSocket", "WebSocket not open. Cannot send message.");
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            if (notificationManager.getNotificationChannel(CHANNEL_ID) == null) { // Check if the channel already exists
                CharSequence name = "Like Notifications";
                String description = "Notifications for user likes";
                int importance = NotificationManager.IMPORTANCE_HIGH;
                NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
                channel.setDescription(description);
                notificationManager.createNotificationChannel(channel);
            }
        }
    }

}
