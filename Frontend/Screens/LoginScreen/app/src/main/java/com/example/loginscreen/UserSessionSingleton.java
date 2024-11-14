package com.example.loginscreen;

public class UserSessionSingleton {
    private static UserSessionSingleton instance;
    private String username;
    private String userId;
    private String postId;

    private UserSessionSingleton() {
        // Private constructor to prevent instantiation
    }

    public static synchronized UserSessionSingleton getInstance() {
        if (instance == null) {
            instance = new UserSessionSingleton();
        }
        return instance;
    }

    // Setters and Getters for username and userId
    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public void setPostId(String postId) { this.postId = postId; }

    public String getPostId() { return postId; }
}
