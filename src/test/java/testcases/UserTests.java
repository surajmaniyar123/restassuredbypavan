package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import pojo.User;
import routes.Routes;

public class UserTests extends BaseClass 
{

    // 1) Fetch all users
    @Test
    public void testGetAllUsers() {
        given()
        .when()
            .get(Routes.GET_ALL_USERS)                     // GET all users
        .then()
            .statusCode(200)                                // Validate response code
            .log().body()                                   // Log response body
            .contentType(ContentType.JSON)                  // Validate content type
            .body("size()", greaterThan(0));                // Validate non-empty response
    }

    // 2) Fetch a user by ID
    @Test
    public void testGetUserById() {
        int userId = configReader.getIntProperty("userId"); // Get user ID from config

        given()
            .pathParam("id", userId)                       // Set path parameter
        .when()
            .get(Routes.GET_USER_BY_ID)                    // GET request for single user
        .then()
            .log().body()                                   // Log response body
            .statusCode(200);                               // Validate response code
    }

    // 3) Fetch users with limit
    @Test
    public void testGetUsersWithLimit() {
        int limit = configReader.getIntProperty("limit");   // Get limit from config

        given()
            .pathParam("limit", limit)                     // Set path parameter
        .when()
            .get(Routes.GET_USERS_WITH_LIMIT)              // GET limited users
        .then()
            .statusCode(200)                               // Validate response code
            .log().body()                                  // Log response body
            .body("size()", equalTo(limit));               // Validate response size
    }

    // 4) Fetch users sorted descending
    @Test
    void testGetUsersSorted() {
        Response response = given()
            .pathParam("order", "desc")                     // Set descending order
        .when()
            .get(Routes.GET_USERS_SORTED)                  // GET sorted users
        .then()
            .statusCode(200)                               // Validate response code
            .extract().response();                          // Extract response

        List<Integer> userIds = response.jsonPath().getList("id", Integer.class); // Parse IDs
        assertThat(isSortedDesceding(userIds), is(true));                         // Validate descending sort
    }

    // 5) Fetch users sorted ascending
    @Test
    void testGetUsersSortedAsc() {
        Response response = given()
            .pathParam("order", "asc")                      // Set ascending order
        .when()
            .get(Routes.GET_USERS_SORTED)                  // GET sorted users
        .then()
            .statusCode(200)                               // Validate response code
            .extract().response();                          // Extract response

        List<Integer> userIds = response.jsonPath().getList("id", Integer.class); // Parse IDs
        assertThat(isSortedAsceding(userIds), is(true));                           // Validate ascending sort
    }

    // 6) Create a new user
    @Test
    public void testCreateUser() {
        User newUser = Payload.userPayload();                  // Generate user payload

        int id = given()
            .contentType(ContentType.JSON)                    // Set content type
            .body(newUser)                                     // Set request body
        .when()
            .post(Routes.CREATE_USER)                          // POST request to create user
        .then()
            .log().body()                                      // Log response
            .statusCode(201)                                   // Validate response code
            .body("id", notNullValue())                        // Validate ID is generated
            .extract().jsonPath().getInt("id");               // Extract user ID

        System.out.println("Generated UserID=====:" + id);    // Print generated ID
    }

    // 7) Update an existing user
    @Test
    public void testUpdateUser() {
        int userId = configReader.getIntProperty("userId");    // Get user ID from config
        User updateUser = Payload.userPayload();               // Generate updated payload

        given()
            .contentType(ContentType.JSON)                    // Set content type
            .pathParam("id", userId)                          // Set path parameter
            .body(updateUser)                                  // Set request body
        .when()
            .put(Routes.UPDATE_USER)                           // PUT request to update user
        .then()
            .log().body()                                      // Log response
            .statusCode(200)                                   // Validate response code
            .body("username", equalTo(updateUser.getUsername())); // Validate updated username
    }

    // 8) Delete a user
    @Test
    void testDeleteUser() {
        int userId = configReader.getIntProperty("userId");    // Get user ID from config

        given()
            .pathParam("id", userId)                          // Set path parameter
        .when()
            .delete(Routes.DELETE_USER)                        // DELETE request
        .then()
            .statusCode(200);                                  // Validate response code
    }
}
