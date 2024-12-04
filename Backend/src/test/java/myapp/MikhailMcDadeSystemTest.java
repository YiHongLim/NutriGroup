package myapp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Before;
import org.testng.annotations.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@RunWith(SpringRunner.class)
public class MikhailMcDadeSystemTest {

    @LocalServerPort
    int port;

    @Before
    public void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

    @Test
    public void getAllFoodTest() {
        // Send request and receive response
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/food");

        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Additional checks can be added to validate the response body if needed
    }

    @Test
    public void getFoodByIdTest() {
        // Replace with an actual ID that exists in the database
        long testId = 1;
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/food/{id}", testId);

        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Additional checks for response body can be added here
    }

    @Test
    public void createFoodTest() {
        // Send request to create a new food item
        Response response = RestAssured.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .param("calories", 100)
                .param("protein", 5)
                .param("fat", 2)
                .param("carbohydrates", 10)
                .param("servingSize", 1)
                .param("name", "Test Food")
                .when()
                .post("/food/new");

        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Validate the response message
        String responseBody = response.getBody().asString();
        assertEquals("food created successfully: ", responseBody.substring(0, 29));
    }

    @Test
    public void updateFoodTest() {
        // Replace with an actual ID that exists in the database
        long testId = 1;
        Response response = RestAssured.given()
                .header("Content-Type", "application/x-www-form-urlencoded")
                .param("calories", 150)
                .param("protein", 10)
                .param("fat", 3)
                .param("carbohydrates", 12)
                .param("servingSize", 2)
                .param("name", "Updated Test Food")
                .when()
                .put("/food/edit/{id}", testId);

        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Validate that the food was updated (additional checks can be added)
    }

    @Test
    public void deleteFoodTest() {
        // Replace with an actual ID that exists in the database
        long testId = 1;
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/food/delete/{foodId}", testId);

        // Check status code
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Validate the response message
        String responseBody = response.getBody().asString();
        assertEquals("food deleted successfully (id): " + testId, responseBody);
    }
}
