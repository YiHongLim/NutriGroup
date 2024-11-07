package coms309_roundtrip.chat;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "messages")
@Data
@Setter
@Getter
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long senderId;
    private String senderUsername;

    private Long receiverId;
    private String receiverUsername;

    private long groupId;
    private String groupName;

    @Column
    private String userName;

    @Lob
    private String content;



    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "sent")
    private Date sent = new Date();

    public Message() {};

    public Message(String username, String content) {
        this.userName = username;
        this.content = content;
    }
}
