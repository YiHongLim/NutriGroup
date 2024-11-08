package com.example.loginscreen;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

import org.java_websocket.handshake.ServerHandshake;

public class GroupMessageView extends AppCompatActivity implements WebSocketListener {

    private Button sendButton, backButton;
    private EditText messageEditText;
    private TextView conversationTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.group_message_view);

        sendButton = findViewById(R.id.sendButton);
        backButton = findViewById(R.id.backButton);
        messageEditText = findViewById(R.id.messageEditText);
        conversationTextView = findViewById(R.id.tx1);

        WebSocketManager.getInstance().setWebSocketListener(GroupMessageView.this);

        sendButton.setOnClickListener(v -> {
            String message = messageEditText.getText().toString();
            if (!message.isEmpty()) {
                WebSocketManager.getInstance().sendMessage(message);

                conversationTextView.append("\n" + message);
                messageEditText.setText("");  // Clear input after sending
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupMessageView.this, SingleGroupDashboard.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {
        Log.d("WebSocket", "Connected to server");
        runOnUiThread(() -> {
            conversationTextView.append("\nConnection opened.");
        });
    }

    @Override
    public void onWebSocketMessage(String message) {
        runOnUiThread(() -> {
            String currentConversation = conversationTextView.getText().toString();
            if (message.contains("joined:")) {
                String[] parts = message.split("joined:");
                String user = parts[0].trim();
                String customMessage = parts[1].trim();
                conversationTextView.setText(currentConversation + "\n"  + " user joined: " + customMessage);
            } else {
                conversationTextView.setText(currentConversation + "\n" + message);
            }
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        String closedBy = remote ? "server" : "local";
        runOnUiThread(() -> {
            String currentConversation = conversationTextView.getText().toString();
            conversationTextView.setText(currentConversation + "\n---\nConnection closed by " + closedBy + "\nReason: " + reason);
        });
    }

    @Override
    public void onWebSocketError(Exception ex) {
        Log.e("WebSocket", "Error: " + ex.getMessage());
        runOnUiThread(() -> {
            String currentConversation = conversationTextView.getText().toString();
            conversationTextView.setText(currentConversation + "\nError: " + ex.getMessage());
        });
    }
}
