package com.example.loginscreen;

/**
 * @author Christian Ordaz
 */
public class PostItemObject {
    // fields involved with a post
    private String username, caption, imageUrl;
    private int likes, comments;
    private long postId;

    /**
     * Constructor for a Social Media Post Object
     * @param postId This is the post ID for each post, important for liking, commenting, and deleting
     * @param username This is the username of the user that posted this image, it will be displayed on the social media page
     * @param caption This is the caption that the user set for the post, to detail a message they want to send
     * @param likes This will display the amount of likes a post has, updated when the user likes or unlikes a post
     * @param comments This will display the amount of comments a post has, updated when a user comments.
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
     * Gets the username from the user that posted
     * @return the username of the poster
     */
    public String getPostUsername() { return username; }

    /**
     * Gets the caption for the post
     * @return the string caption that the user has set
     */
    public String getCaption() { return caption; }

    /**
     * Gets the post ID for the post
     * @return the post Id that the backend sets for this post
     */
    public long getPostId() { return postId; }


    /**
     * Gets the amount of likes this post has
     * @return the int value of likes it currently has
     */
    public int getLikes() { return likes; }

    /**
     * Gets the amount of comments this post has
     * @return the int value of comments it currently has
     */
    public int getComments() { return comments; }

    /**
     * Gets the image url from the DB to set the image
     * @return the String value for the image url so the image can be displayed
     */
    public String getImageUrl() { return imageUrl; }
}
