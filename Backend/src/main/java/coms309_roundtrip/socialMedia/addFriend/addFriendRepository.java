package coms309_roundtrip.socialMedia.addFriend;

import coms309_roundtrip.user.ApplicationUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface addFriendRepository extends JpaRepository<ApplicationUser, Long> {
    ApplicationUser findByUsername(String username);
    void deleteByUsername(String username);
    ApplicationUser addByUsername(String username);
}
