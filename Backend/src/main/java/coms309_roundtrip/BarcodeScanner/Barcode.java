package coms309_roundtrip.BarcodeScanner;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.regex.Pattern;

@Setter
@Getter
@Entity
public class Barcode {

    // Getter and Setter for code
    private String code;

    @Getter
    @Setter
    @Id
    private Long id;

    public Barcode(String code) {
        this.code = code;
    }

    public Barcode() {

    }

    public boolean isValid() {
        String barcodePattern = "\\d{12}"; // Example: EAN-13 barcode pattern (12 digits)
        return Pattern.matches(barcodePattern, this.code);
    }

    public String getProductCode() {
        return code.substring(0, 6);
    }

    @Override
    public String toString() {
        return "Barcode [code=" + code + "]";
    }

}
