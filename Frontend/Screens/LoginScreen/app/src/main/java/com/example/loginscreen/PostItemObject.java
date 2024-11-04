package com.example.loginscreen;

public class PostItemObject {
    // fields involved with a post
    private String username, caption;
    private int id, likes, comments;

    /**
     * Constructor
     * @param id
     * @param username
     * @param caption
     * @param likes
     * @param comments
     */
    public PostItemObject (int id, String username, String caption, int likes, int comments) {
        this.id = id;
        this.username = username;
        this.caption = caption;
        this.likes = likes;
        this.comments = comments;
    }

    /**
     * Getter methods for each variable
     */
    public String getPostUsername() { return username; }

    public String getCaption() { return caption; }

    public int getPostId() { return id; }

    public int getLikes() { return likes; }

    public int getComments() { return comments; }

    /**
     * Setter methods for variables that will change
     */
    public void updateLikes(int newLikes) { likes = newLikes; }

    public void updateComments(int newComments) { comments = newComments; }







}
