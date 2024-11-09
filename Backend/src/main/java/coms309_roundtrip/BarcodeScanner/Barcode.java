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

    // Method to validate if a barcode matches a certain pattern
    public boolean isValid() {
        String barcodePattern = "\\d{12}"; // Example: EAN-13 barcode pattern (12 digits)
        return Pattern.matches(barcodePattern, this.code);
    }

    // Additional parsing or processing methods can go here
    public String getProductCode() {
        // Example method that extracts product code if needed
        return code.substring(0, 6); // Modify as per actual requirements
    }

    @Override
    public String toString() {
        return "Barcode [code=" + code + "]";
    }

}
