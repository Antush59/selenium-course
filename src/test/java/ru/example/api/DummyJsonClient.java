package ru.example.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.example.api.model.NewProduct;
import ru.example.api.model.Product;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class DummyJsonClient {

    private final RequestSpecification specification;

    public DummyJsonClient() {
        this.specification = new RequestSpecBuilder()
                .setBaseUri("https://dummyjson.com/")
                .setContentType(ContentType.JSON)
                .build();
    }

    public Response getProduct(int id) {
        return given()
                .spec(specification)
                .get("/products/{id}", id);
    }

    public Response getProducts(int limit, int skip) {
        return given()
                .spec(specification)
                .queryParam("limit", limit)
                .queryParam("skip", skip)
                .when()
                .get("/products/");
    }

    public Response addProduct(NewProduct product) {
        return given()
                .spec(specification)
                .contentType(ContentType.JSON)
                .body(product)
                .when()
                .post("/products/add");
    }

    public Response updateProduct(int id, Product product) {

        return given()
                .spec(specification)
                .contentType(ContentType.JSON)
                .body(product)
                .when()
                .put("/products/{id}", id);
    }

    public Response deleteProduct(int id) {
        return given()
                .spec(specification)
                .contentType(ContentType.JSON)
                .delete("/products/{id}", id);
    }

    public Response login(String username, String password) {
        return given()
                .spec(specification)
                .body(Map.of("username", username, "password", password))
                .when()
                .post("/auth/login");
    }

    public Response getCurrentUserWithToken(String token) {
        return given()
                .spec(specification)
                .auth().oauth2(token)
                .when()
                .get("/auth/me");
    }

    public Response getCurrentUserWithoutToken() {
        return given()
                .spec(specification)
                .when()
                .get("/auth/me");
    }
}
