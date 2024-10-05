package com.example.androidexample;

public class ListItemObjectNew {
    private String name;
    private String email;
    private String id;
    public ListItemObjectNew(String name, String email, String id) {
        this.name = name;
        this.email = email;
        this.id = id;
    }

    // create get methods for each field required

    public String getName() { return name; }

    public String getEmail() { return email; }

    public String getId() { return id; }
}
