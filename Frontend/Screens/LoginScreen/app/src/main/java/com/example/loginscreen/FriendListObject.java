package com.example.loginscreen;

public class FriendListObject {
    private String username;
    private long id;

    // Constructor
    public FriendListObject(String username, long id) {
        this.username = username;
        this.id = id;
    }

    // Getter methods
    public String getUsername() {
        return username;
    }

    public long getId() {
        return id;
    }
}
