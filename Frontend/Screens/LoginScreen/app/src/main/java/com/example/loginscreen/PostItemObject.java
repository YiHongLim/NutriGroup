package com.example.loginscreen;

public class PostItemObject {
    // fields involved with a post
    private String username, caption, imageUrl;
    private int likes, comments;
    private long postId;

    /**
     * Constructor
     * @param postId
     * @param username
     * @param caption
     * @param likes
     * @param comments
     */
    public PostItemObject (long postId, String username, String caption, int likes, int comments, String imageUrl) {
        this.postId = postId;
        this.username = username;
        this.caption = caption;
        this.likes = likes;
        this.comments = comments;
        this.imageUrl = imageUrl;
    }

    /**
     * Getter methods for each variable
     */
    public String getPostUsername() { return username; }

    public String getCaption() { return caption; }

    public long getPostId() { return postId; }

    public int getLikes() { return likes; }

    public int getComments() { return comments; }

    public String getImageUrl() { return imageUrl; }

    /**
     * Setter methods for variables that will change
     */
    public void updateLikes(int newLikes) { likes = newLikes; }

    public void updateComments(int newComments) { comments = newComments; }







}
