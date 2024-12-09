package com.example.loginscreen;

public class NotificationObject {

    private String username, content;
    private long notificationID;

    // constructor for notification object
    public NotificationObject(long notificationId, String content, String username) {
        this.notificationID = notificationId;
        this.content = content;
        this.username = username;
    }

    public String getNotiUsername() { return username; }

    public String getNotiContent() { return content; }

    public long getNotificationID() { return notificationID; }


}
