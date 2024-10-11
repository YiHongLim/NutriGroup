package coms309_roundtrip.ApplicationUsers.user;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.ApplicationUsers.groups.Group;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "users")
public class ApplicationUser {

    // Getters and Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Setter
    @Getter
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String email;

    @Setter
    @Getter
    private String firstName;

    @Setter
    @Getter
    private String lastName;

    @Setter
    @Getter
    private boolean ifActive;


    @ManyToMany(mappedBy = "members")
    @JsonManagedReference  // Use this to manage the serialization
    private List<Group> groups;

    // Constructors
    public ApplicationUser() {}

    public ApplicationUser(String username, String password, String email, String firstName, String lastName, boolean ifActive) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.ifActive = ifActive;
    }

    public ApplicationUser(String firstName, String lastName, String password, String email, boolean ifActive) {
        this.username = lastName + firstName;
        this.password = password;
        this.email = email;
        this.ifActive = ifActive;
    }

    public ApplicationUser(String username, String password, String email, boolean ifActive) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.ifActive = ifActive;
    }

    public void setEmailId(String emailId) { this.email = emailId; }

    public String getEmailId() { return email; }

    //    public List<UserGroup> getGroups() {
//        return userGroups;
//    }
//
//    public void setGroups(List<UserGroup> userGroups) {
//        this.userGroups = userGroups;
//    }

}