package com.example.loginscreen;

public class CommentObject {

    private String comment;
    private String user;

    /**
     * Create string object (only need to get, no put or del)
     * @param comment
     */
    public CommentObject(String user, String comment) {
        this.comment = comment;
        this.user = user;

    }

    // Get methods
    public String getComment() { return comment; }
    public String getUser() { return user; }

}
