package coms309_roundtrip.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<ApplicationUser, Long> {
    ApplicationUser findByUsername(String username);
    void deleteByUsername(String username);
    void addByUsername(String username);
}
