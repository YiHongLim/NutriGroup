package com.example.loginscreen;

public class NotificationObject {

    private String username, content;
    private long notificationID, postId;

    // constructor for notification object
    public NotificationObject(long notificationId, String content, String username, long postId) {
        this.notificationID = notificationId;
        this.content = content;
        this.username = username;
        this.postId = postId;
    }

    public String getNotiUsername() { return username; }

    public String getNotiContent() { return content; }

    public long getNotificationID() { return notificationID; }

    public long getPostId() { return postId; }

}
