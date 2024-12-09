package coms309_roundtrip.socialMedia.addFriend;

import com.fasterxml.jackson.annotation.JsonIgnore;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "friends")
public class addFriend {  // Changed from addFriend to AddFriend

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private ApplicationUser user;

    @ManyToOne
    @JoinColumn(name = "friend_id", nullable = false)
    private ApplicationUser friend;

    public addFriend() {}

    public addFriend(ApplicationUser user, ApplicationUser friend) {
        this.user = user;
        this.friend = friend;
    }
}