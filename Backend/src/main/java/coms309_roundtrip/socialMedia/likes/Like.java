package coms309_roundtrip.socialMedia.likes;

import coms309_roundtrip.socialMedia.posts.Post;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Setter
@Getter
@Entity
@Table(name = "likes",
uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "post_id"})
})
public class Like {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long likeId;

    @ManyToOne
    @JoinColumn(name="user_id", nullable = false)
    private ApplicationUser user;

    @ManyToOne
    @JoinColumn(name="post_id", nullable = false)
    private Post post;

    @Column(name = "created_at", nullable = false)
    private Timestamp createdAt;

    public Like() {
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }

    public Like(ApplicationUser user, Post post) {
        this.user = user;
        this.post = post;
        this.createdAt = new Timestamp(System.currentTimeMillis());
    }

}
