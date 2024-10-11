package coms309_roundtrip.ApplicationUsers.groups;

import com.fasterxml.jackson.annotation.JsonBackReference;
import coms309_roundtrip.ApplicationUsers.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "groups")
public class Group {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = false)
    private String groupName;

    @ManyToMany
    @JoinTable(
            name = "group_members",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonBackReference  // Use this to prevent the loop
    private List<ApplicationUser> members;

    public Group() {}

    public Group(String groupName) {
        this.groupName = groupName;
    }

}
