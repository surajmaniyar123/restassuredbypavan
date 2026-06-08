package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;

public class SchemaTests extends BaseClass {

    // 1) Test to validate product JSON schema
    @Test
    public void testProductSchema() {
        int productId = configReader.getIntProperty("productId"); // Get product ID from config

        given()
            .pathParam("id", productId)                          // Set path parameter
        .when()
            .get(Routes.GET_PRODUCT_BY_ID)                       // GET request to fetch product
        .then()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json")); // Validate schema
    }

    // 2) Test to validate cart JSON schema
    @Test
    public void testCartSchema() {
        int cartId = configReader.getIntProperty("cartId");       // Get cart ID from config

        given()
            .pathParam("id", cartId)                             // Set path parameter
        .when()
            .get(Routes.GET_CART_BY_ID)                           // GET request to fetch cart
        .then()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json")); // Validate schema
    }

    // 3) Test to validate user JSON schema
    @Test
    public void testUserSchema() {
        int userId = configReader.getIntProperty("userId");       // Get user ID from config

        given()
            .pathParam("id", userId)                             // Set path parameter
        .when()
            .get(Routes.GET_USER_BY_ID)                           // GET request to fetch user
        .then()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json")); // Validate schema
    }
}
