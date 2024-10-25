package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import org.java_websocket.handshake.ServerHandshake;

public class MainActivity extends AppCompatActivity implements WebSocketListener {

    private Button connectBtn;
    private EditText serverEtx, usernameEtx, entranceMsgEtx;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        /* initialize UI elements */
        connectBtn = findViewById(R.id.connectBtn);
        serverEtx = findViewById(R.id.serverEdt);
        usernameEtx = findViewById(R.id.unameEdt);
        entranceMsgEtx = findViewById(R.id.entranceMsgEdt); // New EditText for custom entrance message

        /* connect button listener */
        connectBtn.setOnClickListener(view -> {
            String serverUrl = serverEtx.getText().toString() + usernameEtx.getText().toString();
            // Establish WebSocket connection and set listener
            WebSocketManager.getInstance().connectWebSocket(serverUrl);
            WebSocketManager.getInstance().setWebSocketListener(MainActivity.this);
            WebSocketManager.getInstance().sendMessage(usernameEtx.getText().toString() + " joined: " + entranceMsgEtx.getText().toString()); // Send entrance message
            WebSocketManager.getInstance().setEntranceMessage(entranceMsgEtx.getText().toString());


            // Go to chat activity
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("entranceMessage", entranceMsgEtx.getText().toString()); // Pass entrance message
            startActivity(intent);
        });
    }

    @Override
    public void onWebSocketMessage(String message) {}

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {}

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}
