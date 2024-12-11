package coms309_roundtrip.Notifications;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.groups.Group;
import coms309_roundtrip.socialMedia.comments.Comment;
import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "notification")

public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private LocalDateTime time;

    @ManyToOne
    @JoinColumn(name = "group_id", nullable = true)
    @JsonBackReference
    private Group group;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonManagedReference
    private ApplicationUser user;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    @ManyToOne
    @JoinColumn(name = "comment_id")
    private Comment comment;

    @Transient
    private Long userId;

    @Transient
    private Long postId;

    @Transient
    private Long commentId;

    public Notification() {}

    public Notification(String content, Group group, ApplicationUser user, Post post, Comment comment) {
        this.content = content;
        this.time = LocalDateTime.now();
        this.group = group;
        this.user = user;
        this.post = post;
        this.comment = comment;
    }

    public Notification(String content, ApplicationUser user) {
        this(content, null, user, null, null);
    }

    public Notification(String content, Post post) {
        this(content, null, null, post, null);
    }

    public Notification(String content, Comment comment) {
        this(content, null, null, null, comment);
    }

    public Long getUserId() {
        return user != null ? user.getId() : null;
    }

    public Long getPostId() {
        return post != null ? post.getId() : null;
    }

    public Long getCommentId() {
        return comment != null ? comment.getId() : null;
    }


}
