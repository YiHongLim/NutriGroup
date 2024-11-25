package coms309_roundtrip.BarcodeScanner;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class BarcodeService {

    private static final String API_URL = "https://world.openfoodfacts.org/api/v0/product/";

    public boolean validateBarcode(Barcode barcode) {
        String barcodePattern = "\\d{12}"; // 12-digit EAN format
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
        // Basic JSON parsing (you can use a library like Jackson or Gson for structured parsing)
        if (jsonResponse.contains("\"status\":1")) { // Check if product exists
            int start = jsonResponse.indexOf("\"product_name\":\"") + 16;
            int end = jsonResponse.indexOf("\"", start);
            String productName = jsonResponse.substring(start, end);
            return "Product found: " + productName;
        }
        return "Product details unavailable.";
    }
    
}
