package coms309_roundtrip.BarcodeScanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/barcode")
public class BarcodeController {

    private final BarcodeService barcodeService;

    @Autowired
    public BarcodeController(BarcodeService barcodeService) {
        this.barcodeService = barcodeService;
    }

    // Endpoint to scan a barcode and return validation status
    @PostMapping("/scan")
    public ResponseEntity<String> scanBarcode(@RequestBody String barcodeData) {
        Barcode barcode = new Barcode(barcodeData);
        boolean isValid = barcodeService.validateBarcode(barcode);

        if (isValid) {
            return ResponseEntity.ok("Barcode is valid: " + barcode.getCode());
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid barcode format.");
        }
    }

    // Endpoint to retrieve product details from the barcode
    @GetMapping("/product/{code}")
    public ResponseEntity<String> getProductDetails(@PathVariable String code) {
        Barcode barcode = new Barcode(code);
        String productInfo = barcodeService.getProductDetails(barcode);

        if (productInfo != null) {
            return ResponseEntity.ok("Product Info: " + productInfo);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found.");
        }
    }
}
