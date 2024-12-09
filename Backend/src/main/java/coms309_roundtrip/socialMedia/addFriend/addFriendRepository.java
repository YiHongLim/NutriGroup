package coms309_roundtrip.socialMedia.addFriend;

import coms309_roundtrip.user.ApplicationUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface addFriendRepository extends JpaRepository<ApplicationUser, Long> {
    ApplicationUser findByUsername(String username);
    void deleteByUsername(String username);
    @Query("SELECT u FROM ApplicationUser u WHERE u.username = :username")
    public ApplicationUser addByUsername(@Param("username") String username);
}
