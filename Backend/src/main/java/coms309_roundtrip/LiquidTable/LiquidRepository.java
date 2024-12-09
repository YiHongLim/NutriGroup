package coms309_roundtrip.LiquidTable;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface LiquidRepository extends JpaRepository<Liquid, Long> {

    List<Liquid> findByUserIdAndDate(Long userId, LocalDate date);

    List<Liquid> findByUserId(Long userId);

    List<Liquid> findByDate(LocalDate date);
}
