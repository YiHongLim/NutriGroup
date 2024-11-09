package coms309_roundtrip.socialMedia.posts;

import coms309_roundtrip.user.ApplicationUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    Post findByContent(String s);
    List<Post> findByUser(ApplicationUser user);
}
