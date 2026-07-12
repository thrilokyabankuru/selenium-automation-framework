package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    String baseUrl = "https://jsonplaceholder.typicode.com";

    // Test 1 — GET request — verify status code
    @Test
    public void testGetPost() {
        given()
                .when()
                .get(baseUrl + "/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1));

        System.out.println("✅ GET Post Test PASSED!");
    }

    // Test 2 — GET request — verify all posts
    @Test
    public void testGetAllPosts() {
        given()
                .when()
                .get(baseUrl + "/posts")
                .then()
                .statusCode(200)
                .body("size()", equalTo(100));

        System.out.println("✅ GET All Posts Test PASSED!");
    }

    // Test 3 — POST request — create new post
    @Test
    public void testCreatePost() {
        String requestBody = "{ \"title\": \"Test Post\", " +
                "\"body\": \"This is a test\", " +
                "\"userId\": 1 }";

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post(baseUrl + "/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Test Post"))
                .body("userId", equalTo(1));

        System.out.println("✅ POST Create Post Test PASSED!");
    }
}