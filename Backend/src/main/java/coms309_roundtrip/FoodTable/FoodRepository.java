package coms309_roundtrip.FoodTable;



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
public interface FoodRepository extends JpaRepository<Food, Long>
{
    Optional<Food> findById(long id);

    @Transactional
    void deleteById(Long id);

}
