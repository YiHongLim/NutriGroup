package com.example.loginscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import android.widget.TextView;


import org.java_websocket.handshake.ServerHandshake;


public class DirectMessageScreen extends AppCompatActivity implements WebSocketListener{
    private Button goBack, send;
    private TextView dmConversation;
    private EditText messageText;
    private String message = "";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dm_screen);

        initialize();

        WebSocketManager.getInstance().setWebSocketListener(DirectMessageScreen.this);

        send.setOnClickListener(v -> {
            String message = messageText.getText().toString();
            if(!message.isEmpty()) {
                WebSocketManager.getInstance().sendMessage(message);

                dmConversation.append("\n" + message);
                messageText.setText("");
            }
        });


        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(DirectMessageScreen.this, SocialMedia.class));
            }
        });



    }


    private void initialize() {
        goBack = findViewById(R.id.goBack);
        send = findViewById(R.id.sendButton);
        messageText = findViewById(R.id.messageEditText);
        dmConversation = findViewById(R.id.tx1);
    }


    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {
        Log.d("WebSocket", "Connected to Server");
        runOnUiThread(() -> {
            dmConversation.append("\nConnection Opened.");
        });

    }

    @Override
    public void onWebSocketMessage(String message) {
        runOnUiThread(() -> {
            String currentConversation = messageText.getText().toString();
            if (message.contains("joined:")) {
                String[] parts = message.split("joined:");
                String user = parts[0].trim();
                String customMessage = parts[1].trim();
                messageText.setText(currentConversation + "\n"  + " user joined: " + customMessage);
            } else {
                messageText.setText(currentConversation + "\n" + message);
            }
        });
    }


    @SuppressLint("SetTextI18n")
    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        String closedBy = remote ? "server" : "local";
        runOnUiThread(() -> {
            String currentConversation = messageText.getText().toString();
            messageText.setText(currentConversation + "\n---\nConnection closed by " + closedBy + "\nReason: " + reason);
        });
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onWebSocketError(Exception ex) {
        Log.e("WebSocket", "Error: " + ex.getMessage());
        runOnUiThread(() -> {
            String currentConversation = messageText.getText().toString();
            messageText.setText(currentConversation + "\nError: " + ex.getMessage());
        });
    }
}
