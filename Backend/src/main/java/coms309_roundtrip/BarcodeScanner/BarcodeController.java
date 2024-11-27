package coms309_roundtrip.BarcodeScanner;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import coms309_roundtrip.FoodTable.Food;
import coms309_roundtrip.FoodTable.FoodRepository;
import coms309_roundtrip.socialMedia.comments.Comment;
import coms309_roundtrip.socialMedia.posts.Post;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/barcode")
public class BarcodeController {

    private final BarcodeService barcodeService;

    @Autowired
    private final FoodRepository foodRepository;

    public BarcodeController(BarcodeService barcodeService, FoodRepository foodRepository) {
        this.barcodeService = barcodeService;
        this.foodRepository = foodRepository;
    }

    @Operation(summary = "find food with barcode")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "scan successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Post.class))),
            @ApiResponse(responseCode = "404", description = "scan unsuccessful", content = @Content)
    })

    @PostMapping("/scan")
    public ResponseEntity<String> scanBarcode(@RequestBody Barcode barcode) {

        if (barcode == null || barcode.getCode() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Barcode is null or invalid.");
        }

        System.out.println("Received barcode: " + barcode.getCode());

        boolean isValid = barcodeService.validateBarcode(barcode);
        if (!isValid) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid barcode format.");
        }

        String productDetails = barcodeService.getProductDetails(barcode);
        if (productDetails == null || productDetails.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: Product details not found.");
        }

        System.out.println("Product details string: " + productDetails);

        ObjectMapper objectMapper = new ObjectMapper();
        try {
            JsonNode jsonNode = objectMapper.readTree(productDetails);

            if (jsonNode.get("name") == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Error: Missing product name.");
            }

            String name = jsonNode.get("name").asText();
            int calories = jsonNode.has("calories") ? jsonNode.get("calories").asInt(0) : 0;
            int protein = jsonNode.has("protein") ? jsonNode.get("protein").asInt(0) : 0;
            int fat = jsonNode.has("fat") ? jsonNode.get("fat").asInt(0) : 0;
            int carbohydrates = jsonNode.has("carbohydrates") ? jsonNode.get("carbohydrates").asInt(0) : 0;
            int servingSize = jsonNode.has("servingSize") ? jsonNode.get("servingSize").asInt(1) : 1;

            Food food = new Food();

            food.setName(name != null ? name : "Unknown Product");
            food.setCalories(calories);
            food.setProtein(protein);
            food.setFat(fat);
            food.setCarbohydrates(carbohydrates);
            food.setServingSize(servingSize);

            foodRepository.save(food);

            return ResponseEntity.ok("Product added: " + food.getName() + "\nid: " + food.getId());

        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error: Invalid product detail format.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: Failed to process product details.");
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
