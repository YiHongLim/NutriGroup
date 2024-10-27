package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import org.java_websocket.handshake.ServerHandshake;

import java.util.Objects;

public class ChatActivity1 extends AppCompatActivity implements WebSocketListener{

    private Button sendBtn, backMainBtn;
    private EditText msgEtx;
    private TextView msgTv1, msgTv2;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat1);

        /* initialize UI elements */
        sendBtn = (Button) findViewById(R.id.sendBtn);
        backMainBtn = (Button) findViewById(R.id.backMainBtn);
        msgEtx = (EditText) findViewById(R.id.msgEdt);
        msgTv1 = (TextView) findViewById(R.id.tx1);
        msgTv2 = (TextView) findViewById(R.id.tx2);
        username = getIntent().getStringExtra("USER1");
        /* connect this activity to the websocket instance */
        WebSocketManager1.getInstance().setWebSocketListener(ChatActivity1.this);

        msgTv1.setText(username + "'s messages");

        /* send button listener */
        sendBtn.setOnClickListener(v -> {
            try {
                // send message, with user name
                WebSocketManager1.getInstance().sendMessage(username + ": " + msgEtx.getText().toString());
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage().toString());
            }
        });

        /* back button listener */
        backMainBtn.setOnClickListener(view -> {
            // got to chat activity
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
    }


    @SuppressLint("SetTextI18n")
    @Override
    public void onWebSocketMessage(String message) {
        /**
         * In Android, all UI-related operations must be performed on the main UI thread
         * to ensure smooth and responsive user interfaces. The 'runOnUiThread' method
         * is used to post a runnable to the UI thread's message queue, allowing UI updates
         * to occur safely from a background or non-UI thread.
         */
        runOnUiThread(() -> {
            String s = msgTv1.getText().toString();
            // determine which user sent the message, display accodringly
            if(message.contains(": ")) {
                String [] messageList = message.split(": ");
                String whichUser = messageList[0];
                if (Objects.equals(whichUser, username)) {
                    msgTv1.setText(s + "\n" + username + ": " + message);
                } else {
                    msgTv2.setText(s + "\n" + whichUser + ": " + message);
                }
            }


        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        String closedBy = remote ? "server" : "local";
        runOnUiThread(() -> {
            String s = msgTv1.getText().toString();
            msgTv1.setText(s + "---\nconnection closed by " + closedBy + "\nreason: " + reason);
        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}