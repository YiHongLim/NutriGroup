package coms309_roundtrip.socialMedia.likes;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LikeRepository extends JpaRepository<Like, Long>{
    boolean existsByPostIdAndUserId(Long postId, Long userId);

    Optional<Object> findByPostIdAndUserId(Long postId, Long userId);
}
