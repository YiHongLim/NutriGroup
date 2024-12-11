package coms309_roundtrip.groups;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
//import coms309_roundtrip.chat.GroupMessage;
import coms309_roundtrip.user.ApplicationUser;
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

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "group_members",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @JsonIgnore
    private List<ApplicationUser> members;

//    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL)
//    @JsonBackReference
//    private List<GroupMessage> messages;

    public Group() {}

    public Group(String groupName) {
        this.groupName = groupName;
    }

}
