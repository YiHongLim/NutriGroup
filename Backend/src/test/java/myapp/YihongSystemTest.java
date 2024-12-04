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
import org.springframework.test.context.junit4.SpringRunner;

import static com.jayway.jsonpath.internal.path.PathCompiler.fail;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = BackendApplication.class)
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
    public void getCommentsByPostIdTest() {
        Long postId = 1L;

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .when()
                .get("/comments/post/" + postId);

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        try {
            JSONArray commentsArray = new JSONArray(responseBody);
            assertTrue(commentsArray.length() > 0, "Should return at least one comment");
            JSONObject firstComment = commentsArray.getJSONObject(0);
            assertNotNull(firstComment.get("content"), "Comment content should not be null");
        } catch (JSONException e) {
            fail("Response is not a valid JSON Array");
        }
    }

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
    public void updateCommentTest() {
        Long commentId = 1L;

        JSONObject requestBody = new JSONObject();
        try {
            requestBody.put("content", "Updated comment content");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(requestBody.toString())
                .when()
                .put("/comments/update/" + commentId);

        assertEquals(200, response.getStatusCode());

        String responseBody = response.getBody().asString();
        try {
            JSONObject updatedComment = new JSONObject(responseBody);
            assertEquals("Updated comment content", updatedComment.get("content"),
                    "Comment content should be updated");
        } catch (JSONException e) {
            fail("Response is not a valid JSON object");
        }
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
}