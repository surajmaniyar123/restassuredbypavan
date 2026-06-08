package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.Cart;
import routes.Routes;

public class CartTests extends BaseClass {

    @Test
    public void testGetAllCarts() {
        given()
            .when()
                .get(Routes.GET_ALL_CARTS)                     // Send GET request to fetch all carts
            .then()
                .statusCode(200)                               // Validate response status is 200 OK
                .body("size()", greaterThan(0));              // Validate response is not empty
    }

    @Test
    public void testGetCartById() {
        int cartId = configReader.getIntProperty("cartId");   // Get cartId from config

        given()
            .pathParam("id", cartId)                          // Set path parameter for cart ID
            .when()
                .get(Routes.GET_CART_BY_ID)                  // Send GET request for specific cart
            .then()
                .statusCode(200)                              // Validate response status is 200 OK
                .log().body()                                 // Log the response body
                .body("id", equalTo(cartId));                // Validate the response contains correct cart ID
    }

    @Test
    public void testGetCartsByDateRange() {
        String startDate = configReader.getProperty("startdate"); // Get start date from config
        String endDate = configReader.getProperty("enddate");     // Get end date from config

        Response response = given()
            .pathParam("startdate", startDate)                   // Set start date path param
            .pathParam("enddate", endDate)                       // Set end date path param
            .when()
                .get(Routes.GET_CARTS_BY_DATE_RANGE)            // Send GET request for carts in date range
            .then()
                .statusCode(200)                                 // Validate status 200 OK
                .body("size()", greaterThan(0)) // Validate response is not empty
                .extract().response();                          // Extract response for further validation

        List<String> cartDates = response.jsonPath().getList("date"); // Extract cart dates from response

       assertThat(validateCartDatesWithinRange(cartDates, startDate, endDate), is(true)); // Validate dates are within range
        
        
       
    }

    @Test
    public void testGetUserCart() {
        int userId = configReader.getIntProperty("userId");    // Get userId from config

        given()
            .pathParam("userId", userId)                       // Set path parameter for user ID
            .when()
                .get(Routes.GET_USER_CART)                     // Send GET request for user’s carts
            .then()
                .statusCode(200)                               // Validate response status 200 OK
                .body("userId", everyItem(equalTo(userId)));   // Validate all carts belong to the user
    }

    @Test
    public void testGetCartsWithLimit() {
        int limit = configReader.getIntProperty("limit");     // Get limit from config

        given()
            .pathParam("limit", limit)                         // Set limit path parameter
            .when()
                .get(Routes.GET_CARTS_WITH_LIMIT)             // Send GET request with limit
            .then()
                .statusCode(200)                               // Validate status 200 OK
                .body("size()", lessThanOrEqualTo(limit));     // Validate response size does not exceed limit
    }

    @Test
    public void testGetCartsSorted() {
        Response response = given()
            .pathParam("order", "desc")                        // Set order to descending
            .when()
                .get(Routes.GET_CARTS_SORTED)                 // Send GET request for sorted carts
            .then()
                .statusCode(200)                               // Validate status 200 OK
                .body("size()", greaterThan(0))               // Validate response is not empty
                .extract().response();                         // Extract response

        List<Integer> cartIds = response.jsonPath().getList("id", Integer.class); // Extract cart IDs

        assertThat(isSortedDesceding(cartIds), is(true));    // Validate cart IDs are sorted descending
    }

    @Test
    public void testGetCartsSortedAsc() {
        Response response = given()
            .pathParam("order", "asc")                         // Set order to ascending
            .when()
                .get(Routes.GET_CARTS_SORTED)                 // Send GET request for sorted carts
            .then()
                .statusCode(200)                               // Validate status 200 OK
                .body("size()", greaterThan(0))               // Validate response is not empty
                .extract().response();                         // Extract response

        List<Integer> cartIds = response.jsonPath().getList("id", Integer.class); // Extract cart IDs

        assertThat(isSortedAsceding(cartIds), is(true));     // Validate cart IDs are sorted ascending
    }

    @Test
    public void testCreateCart() {
        int userId = configReader.getIntProperty("userId");  // Get userId from config
        Cart newCart = Payload.cartPayload(userId);          // Generate cart payload with userId

        given()
            .contentType(ContentType.JSON)                   // Set content type to JSON
            .body(newCart)                                   // Set request body
            .when()
                .post(Routes.CREATE_CART)                    // Send POST request to create cart
            .then()
                .statusCode(201)                              // Validate status 200 OK
                .log().body()                                 // Log response body
                .body("id", notNullValue())                  // Validate cart ID is returned
                .body("userId", notNullValue())              // Validate user ID is returned
                .body("products.size()", greaterThan(0));    // Validate products list is not empty
    }

    @Test
    public void testUpdateCart() {
        int userId = configReader.getIntProperty("userId");  // Get userId from config
        int cartId = configReader.getIntProperty("cartId");  // Get cartId from config

        Cart updateCart = Payload.cartPayload(userId);       // Generate cart payload for update

        given()
            .pathParam("id", cartId)                         // Set cart ID path param
            .contentType(ContentType.JSON)                   // Set content type to JSON
            .body(updateCart)                                // Set request body
            .when()
                .put(Routes.UPDATE_CART)                     // Send PUT request to update cart
            .then()
                .statusCode(200)                              // Validate status 200 OK
                .body("id", equalTo(cartId))                 // Validate response has correct cart ID
                .body("userId", notNullValue())              // Validate user ID exists
                .body("products.size()", equalTo(1));        // Validate only 1 product is in cart
    }

    @Test
    public void testDeleteCart() {
        int cartId = configReader.getIntProperty("cartId");  // Get cartId from config

        given()
            .pathParam("id", cartId)                         // Set cart ID path param
            .when()
                .delete(Routes.DELETE_CART)                 // Send DELETE request for cart
            .then()
                .statusCode(200);                             // Validate response status 200 OK
    }
}
