package com.example.loginscreen;

//This creates the object that the Grouplist will use for its adapter.

import android.util.EventLogTags;

public class GroupObject {
    private String name;
    private String groupsize;
    private String description;
    private Long id;


    public GroupObject(String name, Long id) {
        this.name = name;
        this.groupsize = groupsize;
        this.description = description;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getGroupsize() {
        return groupsize;
    }

    public long getID() {
        return id;
    }

    public String updateGroupSize(String newGroupSize) {
        groupsize = newGroupSize;
        return groupsize;
    }
}


