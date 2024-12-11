package coms309_roundtrip.WorkoutTracker.Cardio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CardioRepository extends JpaRepository<Cardio, Long> {
    List<Cardio> findByUserId(Long userId);
}
