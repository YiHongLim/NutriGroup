package coms309_roundtrip.socialMedia.posts;

import com.fasterxml.jackson.annotation.JsonProperty;
import coms309_roundtrip.socialMedia.comments.Comment;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import coms309_roundtrip.user.ApplicationUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @Column(nullable = false)
    private String content;

    private String imageUrl;

    @Column(nullable = false)
    private int likeCount = 0;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private ApplicationUser user;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Comment> comments;

    @JsonProperty("username")
    private String username;

    private int commentCount = 0;

    public Post() {}

    public Post(String content, ApplicationUser user) {
        this.content = content;
        this.user = user;
    }
}