package coms309_roundtrip.socialMedia.addFriend;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import coms309_roundtrip.user.ApplicationUser;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface addFriendRepository extends JpaRepository<addFriend, Long> {

    // Custom query to check if a friendship exists between two users
    @Query("SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END FROM addFriend f WHERE f.user = :currentUser AND f.friend = :friendUser")
    boolean existsByUsers(@Param("currentUser") ApplicationUser currentUser, @Param("friendUser") ApplicationUser friendUser);

    // Find all friends of a given user
    @Query("SELECT f.friend FROM addFriend f WHERE f.user = :user")
    List<ApplicationUser> findFriendsByUser(@Param("user") ApplicationUser user);

    // Custom delete method to remove a friendship
    @Modifying
    @Query("DELETE FROM addFriend f WHERE f.user = :currentUser AND f.friend = :friendUser")
    void deleteByUsers(@Param("currentUser") ApplicationUser currentUser, @Param("friendUser") ApplicationUser friendUser);
}
