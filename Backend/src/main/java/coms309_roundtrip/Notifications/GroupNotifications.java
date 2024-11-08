package coms309_roundtrip.Notifications;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.groups.Group;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "group_notifications")
public class GroupNotifications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "group_id", nullable = true)
    @JsonBackReference
    private Group group;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonManagedReference
    private ApplicationUser user;

    public GroupNotifications() {}

    public GroupNotifications(String content, Group group, ApplicationUser user) {
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.group = group;
        this.user = user;
    }

    public GroupNotifications(String content, Group group) {
        this(content, group, null);
    }

}
