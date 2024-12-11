package myapp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import coms309_roundtrip.BackendApplication;
import coms309_roundtrip.FoodTable.Food;
import coms309_roundtrip.LiquidTable.Liquid;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = BackendApplication.class)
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

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/food");

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }

    @Test
    public void getFoodByIdTest() {
        long testId = 1;
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/food/{id}", testId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Additional checks for response body can be added here
    }

    @Test
    public void createFoodTest() {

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

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("food created successfully"));
    }

    @Test
    public void deleteFoodTest() {
        long testId = 1;
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/food/delete/{foodId}", testId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        String responseBody = response.getBody().asString();
        assertEquals("food deleted successfully (id): " + testId, responseBody);
    }

    @Test
    public void getAllLogsTest() {
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/liquidTracker");

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }

    @Test
    public void addLogTest() {
        Liquid testLog = new Liquid();
        testLog.setAmountInMilliliters(250);

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(testLog)
                .when()
                .post("/liquidTracker/add");

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("amountInMilliliters"));
    }

    @Test
    public void getLogsByDateTest() {
        String date = "2024-12-09"; // Use a valid date for testing

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/liquidTracker/date/{date}", date);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }

    @Test
    public void editLogTest() {
        long testId = 1; // Ensure this ID exists in the database before running the test.
        Liquid updatedLog = new Liquid();
        updatedLog.setAmountInMilliliters(500);
        updatedLog.setDate(LocalDate.now());

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(updatedLog)
                .when()
                .put("/liquidTracker/edit/{id}", testId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        // Additional checks for response body can be added here
        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("amountInMilliliters"));
    }


    @Test
    public void deleteLogTest() {
        long testId = 1; // Replace with an existing ID

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/liquidTracker/delete/{id}", testId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("Log with ID " + testId + " has been deleted."));
    }

}
