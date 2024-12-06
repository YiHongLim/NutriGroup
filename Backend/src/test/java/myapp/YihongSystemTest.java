package myapp;

import coms309_roundtrip.BackendApplication;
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
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;

import static com.jayway.jsonpath.internal.path.PathCompiler.fail;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = BackendApplication.class)
@TestPropertySource(properties = "spring.security.enabled=false")
@RunWith(SpringRunner.class)
public class YihongSystemTest {

    @LocalServerPort
    int port;

    @Before
    public void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

//    @Test
//    public void getCommentsByPostIdTest() {
//        Long postId = 1L;
//
//        // Send the GET request to fetch comments by postId
//        Response response = RestAssured.given()
//                .header("Content-Type", "application/json")
//                .when()
//                .get("/comments/post/" + postId);
//
//        // Assert the response status is 200 OK
//        assertEquals(200, response.getStatusCode(), "Expected HTTP status 200 but got " + response.getStatusCode());
//
//        String responseBody = response.getBody().asString();
//
//        try {
//            // Parse the response body as a JSON Array
//            JSONArray commentsArray = new JSONArray(responseBody);
//            System.out.println("Response Body: " + responseBody);
//
//            // Assert that the response contains at least one comment
//            assertTrue(commentsArray.length() > 0, "Should return at least one comment");
//
//            // Get the last comment in the array
//            JSONObject firstComment = commentsArray.getJSONObject(commentsArray.length() - 1);
//
//        } catch (JSONException e) {
//            // Fail the test if the response is not a valid JSON Array
//            fail("Response is not a valid JSON Array: " + e.getMessage());
//        }
//    }

    @Test
    public void addCommentTest() {
        Long postId = 1L;
        Long userId = 1L;

        JSONObject requestBody = new JSONObject();
        try {
            requestBody.put("content", "This is a test comment");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/comments/add/" + postId + "/" + userId);

        assertEquals(201, response.getStatusCode());

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("Comment: \"This is a test comment\" added"),
                "Response should confirm comment addition");
    }

    @Test
    public void deleteCommentTest() {
        Long commentId = 1L;

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/comments/delete/" + commentId);

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("Comment deleted"), "Response should confirm comment deletion");
    }

    @Test
    public void addLikeTest() {
        Long postId = 1L;
        Long userId = 1L;

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .post("/likes/add/" + postId + "/" + userId);

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("Like added"), "Response should confirm like addition");
    }

    @Test
    public void preventDuplicateLikeTest() {
        Long postId = 1L;
        Long userId = 1L;

        // Add a like first
        RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .post("/likes/add/" + postId + "/" + userId);

        // Attempt to add the same like again
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .post("/likes/add/" + postId + "/" + userId);

        assertEquals(400, response.getStatusCode());
        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("User already liked this post"),
                "Response should indicate duplicate like prevention");
    }

    @Test
    public void removeLikeTest() {
        Long postId = 1L;
        Long userId = 1L;

        // Add a like first
        RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .post("/likes/add/" + postId + "/" + userId);

        // Now remove the like
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .delete("/likes/remove/" + postId + "/" + userId);

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        assertTrue(responseBody.contains("Like removed successfully"),
                "Response should confirm like removal");
    }
}