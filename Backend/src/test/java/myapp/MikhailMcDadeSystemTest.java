package myapp;

import coms309_roundtrip.BackendApplication;
import coms309_roundtrip.FoodTable.Food;
import coms309_roundtrip.LiquidTable.Liquid;
import coms309_roundtrip.user.ApplicationUser;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = BackendApplication.class)
public class MikhailMcDadeSystemTest {

    @LocalServerPort
    int port;

    @BeforeEach
    public void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

    @Test
    public void testGetAllFood() {

        Response response = RestAssured.given()
                .contentType("application/json")
                .get("/food");

        assertEquals(200, response.getStatusCode());

        List<Food> foodList = response.jsonPath().getList("", Food.class);
        assertFalse(foodList.isEmpty());
        assertTrue(foodList.stream().anyMatch(food -> "Apple".equals(food.getName())));
    }


    @Test
    public void getUserByUsernameTest() {
        String username = "johndoe";
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/users/username/" + username);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }

    @Test
    public void loginUserTest() {
        String username = "johndoe";
        String password = "password123";

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .param("username", username)
                .param("password", password)
                .when()
                .get("/users/login");

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }

    @Test
    public void deleteFoodTest() {
        long testId = 1; // Replace with an existing ID or dynamically create one

        // Delete the food item
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/food/delete/{foodId}", testId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        String responseBody = response.getBody().asString();
        assertNotNull(responseBody);
        assertTrue(responseBody.contains("food deleted successfully (id): " + testId));
    }

    @Test
    public void getAllLogsTest() {
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/liquidTracker");

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        assertNotNull(response.getBody());
    }

    @Test
    public void listAllUsersTest() {
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/users");

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }

    @Test
    public void getLogsByDateTest() {
        String date = LocalDate.now().toString();

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/liquidTracker/date/{date}", date);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);

        String responseBody = response.getBody().asString();
        assertNotNull(responseBody);
    }


    @Test
    public void getUserByIdTest() {
        Long userId = 1L;
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/users/" + userId);

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode);
    }
}
