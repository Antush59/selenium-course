package ru.example.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Демонстрация RestAssured на jsonplaceholder и httpbin.
 * Это примеры, а не ДЗ: ДЗ делается на dummyjson.com.
 */
class ApiBasicsTest {

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    void getSinglePost() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("title", not(emptyString()));
    }

    @Test
    void listContainsHundredPosts() {
        List<Map<String, Object>> posts = given()
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("$");

        assertEquals(100, posts.size());
    }

    @Test
    void createPostWithJsonString() {
        String body = """
                {"title":"foo","body":"bar","userId":1}
                """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("foo"))
                .body("id", notNullValue());
    }

    @Test
    void createPostWithPojo() {
        NewPost newPost = new NewPost("pojo title", "pojo body", 1);

        Post created = given()
                .contentType(ContentType.JSON)
                .body(newPost)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .extract()
                .as(Post.class);

        assertEquals("pojo title", created.title);
        assertTrue(created.id > 0);
    }

    @Test
    void updatePost() {
        Post update = new Post();
        update.userId = 1;
        update.id = 1;
        update.title = "updated";
        update.body = "bar";

        given()
                .contentType(ContentType.JSON)
                .body(update)
                .when()
                .put("/posts/1")
                .then()
                .statusCode(200)
                .body("title", equalTo("updated"));
    }

    @Test
    void deletePost() {
        given()
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
    }

    @Test
    void queryParamsAndJsonPath() {
        JsonPath json = given()
                .queryParam("search", "selenium")
                .queryParam("page", 2)
                .when()
                .get("https://httpbin.org/get")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath();

        System.out.println(json.getString("args.search"));
        assertEquals("selenium", json.getString("args.search"));
        assertEquals("2", json.getString("args.page"));
    }

    @Test
    void basicAuth() {
        given()
                .auth().basic("user", "passwd")
                .when()
                .get("https://httpbin.org/basic-auth/user/passwd")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true));
    }

    @Test
    void basicAuthWithoutCredentialsIs401() {
        given()
                .when()
                .get("https://httpbin.org/basic-auth/user/passwd")
                .then()
                .statusCode(401);
    }

    @Test
    void responseMatchesJsonSchema() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    static class Post {
        public int userId;
        public int id;
        public String title;
        public String body;
    }

    static class NewPost {
        public String title;
        public String body;
        public int userId;

        NewPost(String title, String body, int userId) {
            this.title = title;
            this.body = body;
            this.userId = userId;
        }
    }
}
