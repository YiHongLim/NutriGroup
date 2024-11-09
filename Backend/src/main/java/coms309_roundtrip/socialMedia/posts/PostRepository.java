package coms309_roundtrip.socialMedia.posts;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
    Post findByContent(String s);
}
