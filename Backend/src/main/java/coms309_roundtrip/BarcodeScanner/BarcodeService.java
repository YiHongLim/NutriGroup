package coms309_roundtrip.BarcodeScanner;

import org.springframework.stereotype.Service;

@Service
public class BarcodeService {

    public boolean validateBarcode(Barcode barcode) {
        // A basic validation checking for 12-digit EAN format
        String barcodePattern = "\\d{12}";
        return barcode.getCode().matches(barcodePattern);
    }

    // Method to retrieve product details based on the barcode
    public String getProductDetails(Barcode barcode) {
        String code = barcode.getCode();

        if (code.startsWith("123456")) {
            return "Product Name: Example Product A, Category: Electronics";
        } else if (code.startsWith("654321")) {
            return "Product Name: Example Product B, Category: Grocery";
        } else {
            return null;  // Product not found
        }
    }
}
