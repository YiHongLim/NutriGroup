package roundtrip1.user;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findById(int id);

    User findByUsername(String username);

    User findByEmail(String email);

    @Transactional
    void deleteById(long id);

    @Transactional
    void deleteByEmail(String email);

    List<User> findAll();

}
