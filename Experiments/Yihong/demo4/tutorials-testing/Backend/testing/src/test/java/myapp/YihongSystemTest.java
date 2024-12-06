package myapp;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import static com.jayway.jsonpath.internal.path.PathCompiler.fail;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@RunWith(SpringRunner.class)
public class YihongSystemTest {

    @LocalServerPort
    int port;

    @Before
    public void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

    @Test
    public void getNonEmptyCheck() {
        Response response = RestAssured.given().
                header("Content-Type", "text/plain").
                when()
                .get("/data");

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        assertFalse(responseBody.isEmpty());
    }

    @Test
    public void specialCharacterInputTest() {
        Response response = RestAssured.given().
                header("Content-Type", "text/plain").
                body("!@ $%^ &*()").
                when().
                post("/reverse");

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        try {
            JSONArray jsonArray = new JSONArray(responseBody);
            JSONObject lastEntry = jsonArray.getJSONObject(jsonArray.length() - 1);
            assertEquals(")(*& ^%$ @!", lastEntry.get("data"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void largeInputTest() {
        StringBuilder largeString = new StringBuilder();
        for (int i = 0; i < 100000; i++) {
            largeString.append("A");
        }

        Response response = RestAssured.given().
                header("Content-Type", "text/plain").
                body(largeString.toString()).
                when().
                post("/capitalize");

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        try {
            JSONArray jsonArray = new JSONArray(responseBody);
            JSONObject lastEntry = jsonArray.getJSONObject(jsonArray.length() - 1);
            assertEquals(largeString.toString(), lastEntry.get("data"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void nullOrMissingInputTest() {
        // Send a request to /reverse with a null input
        Response response = RestAssured.given()
                .header("Content-Type", "text/plain")
                .body("")  // Simulating missing input
                .when()
                .post("/reverse");

        // Check the response code is 400 (Bad Request) or a handled error code
        assertEquals(400, response.getStatusCode(), "The endpoint should return 400 for missing input");

        // Optionally check the error message in the response body
        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("Input cannot be null or empty"),
                "Response should contain an appropriate error message");
    }
}
