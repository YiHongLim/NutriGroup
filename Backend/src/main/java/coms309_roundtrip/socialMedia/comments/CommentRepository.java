package coms309_roundtrip.socialMedia.comments;

import coms309_roundtrip.socialMedia.posts.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPost(Post post);
}
