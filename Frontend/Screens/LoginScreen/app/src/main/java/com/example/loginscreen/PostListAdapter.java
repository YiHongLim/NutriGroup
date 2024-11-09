package com.example.loginscreen;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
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

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostListAdapter extends ArrayAdapter<PostItemObject> {

    private List<PostItemObject> posts;
    private Context context;
    private boolean likeClicked = false;
    private boolean userOwned;
    private String URL_DEL_POST = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/deleteuserpost";
    private String username = UserSessionSingleton.getInstance().getUsername();
    private WebSocketClient webSocketClient;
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
        //initWebSocket();
    }
/*
    private void initWebSocket() {
        try {
            webSocketClient = new WebSocketClient(new URI("wss://your-websocket-url")) {
                @Override
                public void onOpen(ServerHandshake handshakedata) {
                    Log.d("WebSocket", "Connected to server");
                }

                @Override
                public void onMessage(String message) {
                    Log.d("WebSocket", "Message received: " + message);
                }

                @Override
                public void onClose(int code, String reason, boolean remote) {
                    Log.d("WebSocket", "Disconnected from server");
                }

                @Override
                public void onError(Exception ex) {
                    Log.e("WebSocket", "Error: " + ex.getMessage());
                }
            };
            webSocketClient.connect();
        } catch (URISyntaxException e) {
            Log.e("WebSocket", "URI Syntax Exception: " + e.getMessage());
        }
    }
*/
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
                // URL for the PUT request
                String URL_PUT_REQ = "https://4b6b5ea5-9e37-42e9-82e0-0732215a079d.mock.pstmn.io/like";
                JSONObject putData = new JSONObject();

                // Decide whether to like or unlike
                /*
                try {
                    if (!likeClicked) {
                        likeClicked = true;
                        putData.put("likes", post.getLikes() + 1);
                        sendLikeWebSocketMessage(post.getPostId());
                    } else {
                        likeClicked = false;
                        putData.put("likes", post.getLikes() - 1);
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                */
                // Create the PUT request
                JsonObjectRequest objReq = new JsonObjectRequest(
                        Request.Method.PUT,
                        URL_PUT_REQ,
                        putData,
                        new Response.Listener<JSONObject>() {
                            @Override
                            public void onResponse(JSONObject response) {
                                Log.d("Volley Response: ", response.toString());
                                if (!likeClicked) {
                                    Toast.makeText(context, "johndo has liked your post", Toast.LENGTH_LONG).show();
                                    like_count.setText("21");
                                    likeClicked = true;
                                } else {
                                    Toast.makeText(context, "You have un-liked this post", Toast.LENGTH_LONG).show();
                                    likeClicked = false;
                                    like_count.setText("20");
                                }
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
                        // Uncomment and set headers if needed
                        // headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                        // headers.put("Content-Type", "application/json");
                        return headers;
                    }

                    @Override
                    protected Map<String, String> getParams() {
                        Map<String, String> params = new HashMap<>();
                        // Uncomment and set parameters if needed
                        // params.put("param1", "value1");
                        // params.put("param2", "value2");
                        return params;
                    }
                };

                // Add the request to the Volley request queue
                Volley.newRequestQueue(context).add(objReq);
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
                //URL_DEL_POST += post.getPostId();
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
                    protected Map<String, String> getParams() {
                        Map<String, String> params = new HashMap<>();
                        params.put("postId", String.valueOf(post.getPostId()));
                        return params;
                    }

                    @Override
                    public Map<String, String> getHeaders() throws AuthFailureError {
                        Map<String, String> headers = new HashMap<>();
                        headers.put("Content-Type", "application/x-www-form-urlencoded");
                        return headers;
                    }
                };

                Volley.newRequestQueue(context).add(deletePostReq);

            }
        });


        return convertView;
    }
/*
    private void sendLikeWebSocketMessage(long postId) {
        if (webSocketClient != null && webSocketClient.isOpen()) {
            String message = username + " has liked your post!";
            webSocketClient.send(message);
        }
    }


    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {
        Log.d("WebSocket", "Connected to server");

    }



    @Override
    public void onWebSocketMessage(String message) {
        Log.d("WebSocket", "Message received: " + message);

    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        Log.d("WebSocket", "Disconnected from server");

    }

    @Override
    public void onWebSocketError(Exception ex) {
        Log.e("WebSocket", "Error: " + ex.getMessage());

    }

 */
}
