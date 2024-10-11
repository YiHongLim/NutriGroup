package roundtrip1.user;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;


/**
 *
 * @author Mikhail McDade
 *
 */

@Setter
@Getter
@Entity
public class User
{

    /*
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String firstName;

    @Column(nullable = false, unique = true)
    private String emailId;

    @Column(nullable = false, unique = true)
    private String password;

    private boolean ifActive;


    public User(String lastName, String firstName, String emailId, String password, boolean ifActive) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.emailId = emailId;
        this.password = password;
        this.ifActive = ifActive;
    }

    public User() {
    }

    // =============================== Getters and Setters for each field ================================== //


    public String getUsername(){ return firstName + lastName; }

}
