package com.example.loginscreen;

import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;



import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;


import java.net.URI;

/**
 * Singleton WebSocketManager instance used for managing WebSocket connections
 * in the Android application.
 */
public class WebSocketManager extends AppCompatActivity implements WebSocketListener {

    private static WebSocketManager instance;
    private MyWebSocketClient webSocketClient;
    private WebSocketListener webSocketListener;
    private String entranceMessage; // New field to store entrance message

    private WebSocketManager() {}

    /**
     * Retrieves a synchronized instance of the WebSocketManager.
     *
     * @return A synchronized instance of WebSocketManager.
     */
    public static synchronized WebSocketManager getInstance() {
        if (instance == null) {
            instance = new WebSocketManager();
        }
        return instance;
    }

    /**
     * Sets the WebSocketListener for this WebSocketManager instance.
     *
     * @param listener The WebSocketListener to be set.
     */
    public void setWebSocketListener(WebSocketListener listener) {
        this.webSocketListener = listener;
    }

    /**
     * Removes the currently set WebSocketListener.
     */
    public void removeWebSocketListener() {
        this.webSocketListener = null;
    }

    /**
     * Initiates a WebSocket connection with a hardcoded server URL.
     */
    public void connectWebSocket() {
        try {
            String serverUrl = "ws://coms-3090-071.class.las.iastate.edu:8080/chat/user";  //For testing purposes with the jar file
            URI serverUri = URI.create(serverUrl);
            webSocketClient = new MyWebSocketClient(serverUri);
            webSocketClient.connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
    /**
     * Sends a WebSocket message to the connected WebSocket server.
     *
     * @param message The message to be sent to the WebSocket server.
     */
    public void sendMessage(String message) {
        if (webSocketClient != null && webSocketClient.isOpen()) {
            webSocketClient.send(message);
        }
    }

    /**
     * Disconnects the WebSocket connection.
     */
    public void disconnectWebSocket() {
        if (webSocketClient != null) {
            webSocketClient.close();
        }
    }

    // Method to set entrance message
    public void setEntranceMessage(String message) {
        this.entranceMessage = message;
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {

    }

    @Override
    public void onWebSocketMessage(String message) {

    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {

    }

    @Override
    public void onWebSocketError(Exception ex) {

    }

    private class MyWebSocketClient extends WebSocketClient {

        private MyWebSocketClient(URI serverUri) {
            super(serverUri);
        }

        @Override
        public void onOpen(ServerHandshake handshakedata) {
            Log.d("WebSocket", "Connected");

            // Log the entrance message
            String entranceMessage = WebSocketManager.getInstance().entranceMessage;
            Log.d("WebSocket", "Entrance message: " + entranceMessage);

            if (webSocketListener != null) {
                webSocketListener.onWebSocketOpen(handshakedata);
            }
        }

        @Override
        public void onMessage(String message) {
            Log.d("WebSocket", "Received message: " + message);
            if (webSocketListener != null) {
                webSocketListener.onWebSocketMessage(message);
            }
        }

        @Override
        public void onClose(int code, String reason, boolean remote) {
            Log.d("WebSocket", "Closed");
            if (webSocketListener != null) {
                webSocketListener.onWebSocketClose(code, reason, remote);
            }
        }

        @Override
        public void onError(Exception ex) {
            Log.d("WebSocket", "Error");
            if (webSocketListener != null) {
                webSocketListener.onWebSocketError(ex);
            }
        }
    }
}
