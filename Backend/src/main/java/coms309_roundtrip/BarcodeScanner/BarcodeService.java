package coms309_roundtrip.BarcodeScanner;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class BarcodeService {

    private static final String API_URL = "https://world.openfoodfacts.org/api/v0/product/";

    public boolean validateBarcode(Barcode barcode) {
        String barcodePattern = "\\d{12,13}"; // 12/13-digit EAN format
        return barcode.getCode().matches(barcodePattern);
    }

    public String getProductDetails(Barcode barcode) {
        RestTemplate restTemplate = new RestTemplate();
        String url = API_URL + barcode.getCode() + ".json";
        try {
            String jsonResponse = restTemplate.getForObject(url, String.class);
            assert jsonResponse != null;
            return parseProductDetails(jsonResponse);
        } catch (HttpClientErrorException e) {
            return "Product not found or invalid barcode.";
        }
    }

    private String parseProductDetails(String jsonResponse) {

        ObjectMapper objectMapper = new ObjectMapper();

        try {
            JsonNode rootNode = objectMapper.readTree(jsonResponse);

            if (rootNode.path("status").asInt() == 1) {
                JsonNode productNode = rootNode.path("product");

                String name = productNode.path("product_name").asText("Unknown Product");
                String servingSize = productNode.path("serving_size").asText("Unknown");
                double calories = productNode.path("nutriments").path("energy-kcal").asDouble(0);
                double protein = productNode.path("nutriments").path("proteins_100g").asDouble(0);
                double fat = productNode.path("nutriments").path("fat_100g").asDouble(0);
                double carbohydrates = productNode.path("nutrients").path("carbohydrates_100g").asDouble(0);

                return String.format(
                        "{\n\"name\": \"%s\",\n\"calories\": %.2f,\n\"protein\": %.2f,\n\"fat\": %.2f,\n\"carbohydrates\": %.2f,\n\"servingSize\": \"%s\"\n}",
                        name, calories, protein, fat, carbohydrates, servingSize
                );
            } else {
                return "Product not found. The barcode may not be in the database.";
            }
        } catch (Exception e) {
            return "Error: Failed to process product details.";
        }

    }
    
}
