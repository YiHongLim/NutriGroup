package com.example.loginscreen;

//This creates the object that the Grouplist will use for its adapter.

import android.util.EventLogTags;

/**
 * Creates the GroupObject class that is used in GroupObjectAdapter and GroupDashboard to show the groups
 * in a ListView Format.
 */
public class GroupObject {
    private String name;
    private String groupsize;
    private String description;
    private Long id;


    /**
     * Creates a constructor of the GroupObject that we can use in other classes to help initialize ListView.
     * @param name the name of the group
     * @param id the groupID
     */
    public GroupObject(String name, Long id) {
        this.name = name;
        this.groupsize = groupsize;
        this.description = description;
        this.id = id;
    }

    /**
     * Creates a getter to get the Name of the group
     * @return name of group
     */
    public String getName() {
        return name;
    }

    /**
     * Creates a getter to get the description of the group
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Creates a getter to get the group size
     * @return the size of group
     */
    public String getGroupsize() {
        return groupsize;
    }

    /**
     * Creates a Getter to get the Group ID
     * @return the ID of the group
     */
    public long getID() {
        return id;
    }

    /**
     * Updates the size of teh group by setting the new group size to groupSize
     * @param newGroupSize
     * @return
     */
    public String updateGroupSize(String newGroupSize) {
        groupsize = newGroupSize;
        return groupsize;
    }
}


