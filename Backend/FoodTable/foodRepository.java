package coms309_roundtrip.ApplicationUsers.FoodTable;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


/**
 *
 * @author Mikhail McDade
 *
 */

@Repository
public interface foodRepository extends JpaRepository<food, Long>
{
    Optional<food> findById(long id);

    @Transactional
    void deleteById(Long id);

}
