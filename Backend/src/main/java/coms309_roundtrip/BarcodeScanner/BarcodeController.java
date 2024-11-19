package coms309_roundtrip.BarcodeScanner;

import coms309_roundtrip.socialMedia.comments.Comment;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Get a product by code")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the product",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class)) }),
            @ApiResponse(responseCode = "404", description = "product not found",
                    content = @Content)
    })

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

    @Operation(summary = "Get a product by code")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the product",
                    content = { @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Comment.class)) }),
            @ApiResponse(responseCode = "404", description = "product not found",
                    content = @Content)
    })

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
