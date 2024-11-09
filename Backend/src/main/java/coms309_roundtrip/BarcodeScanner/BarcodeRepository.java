package coms309_roundtrip.BarcodeScanner;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BarcodeRepository extends JpaRepository<Barcode, Long> {

    // Custom query to find a Barcode by its code
    Optional<Barcode> findByCode(String code);
}
