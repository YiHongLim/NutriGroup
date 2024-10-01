package com.example.androidexample;

public class ListItemObjectNew {
    private String name;
    private String email;
    private int id;
    public ListItemObjectNew(String name, String email, int id) {
        this.name = name;
        this.email = email;
        this.id = id;
    }

    // create get methods

    public String getName(String name) { return name; }

    public String getEmail(String email) { return email; }

    public int getId(int id) { return id; }
}
