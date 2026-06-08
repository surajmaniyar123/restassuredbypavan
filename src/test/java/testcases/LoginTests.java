package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import payloads.Payload;
import pojo.Login;
import routes.Routes;

public class LoginTests extends BaseClass 
{

    @Test
    public void testInvalidUserLogin() {
        Login newLogin = Payload.loginPayload();              // Generate random invalid login payload

        given()
            .contentType(ContentType.JSON)                   // Set content type to JSON
            .body(newLogin)                                  // Set request body
        .when()
            .post(Routes.AUTH_LOGIN)                         // Send POST request to login endpoint
        .then()
            .log().body()                                    // Log response body
            .statusCode(401)                                 // Validate status code 401 Unauthorized
            .body(equalTo("username or password is incorrect")); // Validate response message for invalid login
    }

    @Test
    public void testValidUserLogin() {
        String username = configReader.getProperty("username"); // Get valid username from config
        String password = configReader.getProperty("password"); // Get valid password from config

        Login newLogin = new Login(username, password);      // Create login object with valid credentials

        given()
            .contentType(ContentType.JSON)                  // Set content type to JSON
            .body(newLogin)                                 // Set request body
        .when()
            .post(Routes.AUTH_LOGIN)                        // Send POST request to login endpoint
        .then()
            .log().body()                                   // Log response body
            .statusCode(201)                                // Validate status code 200 OK
            .body("token", notNullValue());                // Validate that a token is returned in the response
    }
}
