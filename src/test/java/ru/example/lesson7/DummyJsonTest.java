package ru.example.lesson7;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.example.api.DummyJsonClient;
import ru.example.api.model.LoginResponse;
import ru.example.api.model.NewProduct;
import ru.example.api.model.Product;

import java.util.List;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class DummyJsonTest {

    private static final DummyJsonClient CLIENT = new DummyJsonClient();

    @BeforeAll
    static void setUp() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    void getProductByIdWhenExistsReturns200() {
        int id = 1;
        CLIENT.getProduct(id)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(id))
                .body("title", not(emptyString()));
    }

    @Test
    void checkListLengthProducts() {
        int limit = 5;
        int skip = 0;
        Response response = CLIENT.getProducts(limit, skip)
                .then()
                .statusCode(200)
                .extract()
                .response();

        int total = response.path("total");
        List<Map<String, Object>> products = response.path("products");

        assertTrue(total > 0);
        assertFalse(products.isEmpty());
        assertTrue(products.size() <= total);
        assertEquals(limit, products.size());
    }

    @Test
    void checkPostProduct() {
        CLIENT.addProduct(new NewProduct("T-Shirt for kids", 12.25))
                .then()
                .statusCode(201)
                .body("title", equalTo("T-Shirt for kids"))
                .body("id", notNullValue());
    }

    @Test
    void checkUpdateProduct() {
        CLIENT.updateProduct(1, new Product(1, "New Any Things", 19.99))
                .then()
                .statusCode(200)
                .body("title", equalTo("New Any Things"));
    }

    @Test
    void checkDeleteProduct() {
        CLIENT.deleteProduct(1)
                .then()
                .statusCode(200)
                .body("isDeleted", equalTo(true));
    }

    @Test
    void checkAuth() {
        LoginResponse login = CLIENT.login("emilys", "emilyspass")
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);

        assertFalse(login.accessToken().isEmpty());
        assertEquals(1, login.id());
    }

    @Test
    void checkCurrentUser() {
        String token = CLIENT.login("emilys", "emilyspass")
                .then()
                .statusCode(200)
                .extract()
                .path("accessToken");

        CLIENT
                .getCurrentUserWithToken(token)
                .then()
                .statusCode(200)
                .body("username", equalTo("emilys"))
                .body("id", equalTo(1));
    }

    @Test
    void checkFalseCurrentUser() {
        CLIENT.getCurrentUserWithoutToken()
                .then()
                .statusCode(401)
                .body("message", equalTo("Access Token is required"));
    }

    @Test
    void checkFakeProduct() {
        int id = 999999;
        CLIENT.getProduct(id)
                .then()
                .statusCode(404)
                .contentType(ContentType.JSON)
                .body("message", containsString("not found"));
    }

    @Test
    void checkFailPassword() {
        CLIENT.login("emilys", "pass")
                .then()
                .statusCode(400)
                .contentType(ContentType.JSON)
                .body("message", equalTo("Invalid credentials"));
    }

    @Test
    void queryParamsAndJsonPath() {
        int limit = 5;
        int skip = 0;
        CLIENT.getProducts(limit, skip)
                .then()
                .statusCode(200)
                .body("products.size()", equalTo(limit))
                .body("products.size()", lessThanOrEqualTo(limit))
                .body("products.title", everyItem(not(blankString())));
    }

    @Test
    void convertResponseProduct() {
        int id = 1;
        Product product = CLIENT.getProduct(id)
                .then()
                .statusCode(200)
                .extract()
                .as(Product.class);

        assertEquals(id, product.id());
        assertEquals("Essence Mascara Lash Princess", product.title());
        assertEquals(9.99, product.price());
    }

    @Test
    void checkJsonSchema() {
        CLIENT.getProduct(1)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/product-schema.json"));
    }
}
