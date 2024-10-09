package coms309_roundtrip.UserGroups;

import coms309_roundtrip.ApplicationUsers.user.ApplicationUser;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "userGroup")
public class UserGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String groupName;

    @Column(nullable = false)
    private int groupSize;

    @ManyToMany(mappedBy = "groups")
    List<ApplicationUser> members;

    @ManyToMany
    @JoinTable(
            name = "group_leaders", // Separate join table for leaders
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    List<ApplicationUser> leaders;

    public UserGroup() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public int getGroupSize() {
        return groupSize;
    }

    public void setGroupSize(int groupSize) {
        this.groupSize = groupSize;
    }

    public List<ApplicationUser> getMembers() {
        return members;
    }

    public void setMembers(List<ApplicationUser> members) {
        this.members = members;
    }

    public List<ApplicationUser> getLeaders() {
        return leaders;
    }

    public void setLeaders(List<ApplicationUser> leaders) {
        this.leaders = leaders;
    }
}
