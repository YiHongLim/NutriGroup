package roundtrip1.user;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


/**
 *
 * @author Mikhail McDade
 *
 */

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findById(long id);

    @Transactional
    void deleteById(long id);

    User findByEmailId(String emailId);

    @Transactional
    void deleteByEmailId(String emailId);

    void deleteByUsername(String userName);
}
