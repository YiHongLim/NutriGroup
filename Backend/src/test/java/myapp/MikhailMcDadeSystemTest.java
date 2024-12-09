package myapp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import coms309_roundtrip.BackendApplication;
import coms309_roundtrip.FoodTable.Food;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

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
    /**
    @Test
    public void updateFoodTest() {
        long testId = 1;
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .param("calories", 150)
                .param("protein", 10)
                .param("fat", 3)
                .param("carbohydrates", 12)
                .param("servingSize", 2)
                .param("name", "Updated Test Food")
                .when()
                .put("/food/edit/{id}", testId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }
    **/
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
}
