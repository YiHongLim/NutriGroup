package coms309_roundtrip.ApplicationUsers.user;

//import coms309_roundtrip.UserGroups.UserGroup;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "users")
public class ApplicationUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String email;


//    @ManyToMany
//    @JoinTable(
//            name = "user_group",
//            joinColumns = @JoinColumn(name = "user_id"),
//            inverseJoinColumns = @JoinColumn(name = "group_id")
//    )
//    private List<UserGroup> userGroups;

    // Constructors
    public ApplicationUser() {}

    public ApplicationUser(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

//    public List<UserGroup> getGroups() {
//        return userGroups;
//    }
//
//    public void setGroups(List<UserGroup> userGroups) {
//        this.userGroups = userGroups;
//    }

}