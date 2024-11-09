package coms309_roundtrip.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.groups.Group;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "users")
public class ApplicationUser {

    // Getters and Setters
    @Id
    @Column(nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = true)
    private String firstName;

    @Column(nullable = true)
    private String lastName;

    @Column(nullable = false)
    private boolean ifActive;

    @Column(nullable = true)
    private String description;

    @Column(nullable = true)
    private String profilePictureUrl;


    @ManyToMany(mappedBy = "members")
    @JsonIgnore
    private List<Group> groups;

    // Constructors
    public ApplicationUser() {}

    public ApplicationUser(String username, String password, String email, String profilePictureUrl) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.profilePictureUrl = profilePictureUrl;
    }

    public ApplicationUser(String username, String password, String email, String firstName, String lastName, boolean ifActive, String profilePictureUrl) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.ifActive = ifActive;
        this.profilePictureUrl = profilePictureUrl;

    }

    public ApplicationUser(String firstName, String lastName, String email, String password, boolean ifActive) {
        this.username = lastName + firstName;
        this.email = email;
        this.password = password;
        this.ifActive = ifActive;
    }
}