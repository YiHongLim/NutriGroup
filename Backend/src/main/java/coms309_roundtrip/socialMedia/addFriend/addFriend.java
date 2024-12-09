package coms309_roundtrip.socialMedia.addFriend;

import com.fasterxml.jackson.annotation.JsonIgnore;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Table(name = "friends")
public class addFriend {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private ApplicationUser user;

    public addFriend() {}

    public addFriend(ApplicationUser user) {
        this.user = user;
    }

}
