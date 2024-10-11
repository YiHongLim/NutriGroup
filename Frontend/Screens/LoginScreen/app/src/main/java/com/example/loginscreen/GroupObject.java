package com.example.loginscreen;

//This creates the object that the Grouplist will use for its adapter.

public class GroupObject {
    private String name;
    private String groupsize;

    public GroupObject(String name, String desc, String members, String groupsize) {
        this.name = name;
        this.groupsize = groupsize;
    }

    public String getName() {
        return name;
    }

    public String getGroupsize() {
        return groupsize;
    }

    public String updateGroupSize(String newGroupSize) {
        groupsize = newGroupSize;
        return groupsize;
    }
}


