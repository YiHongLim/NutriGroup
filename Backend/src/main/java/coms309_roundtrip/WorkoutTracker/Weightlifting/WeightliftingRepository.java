package coms309_roundtrip.WorkoutTracker.Weightlifting;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WeightliftingRepository extends JpaRepository<Weightlifting, Long> {
    List<Weightlifting> findByUserId(Long userId);
}
