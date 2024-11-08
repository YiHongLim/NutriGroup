package coms309_roundtrip.chat;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.groups.Group;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import coms309_roundtrip.groups.*;

@Setter
@Getter
@Entity
@Table(name = "group_messages")
public class GroupMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long messageId;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private ApplicationUser sender;

    @ManyToOne
    @JoinColumn(name = "group_id", nullable = false)
    @JsonManagedReference
    private Group group;

    public GroupMessage() {}

    public GroupMessage(String content, ApplicationUser sender, Group group) {
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.sender = sender;
        this.group = group;
    }
}

