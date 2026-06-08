package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojo.Product;
import routes.Routes;

public class ProductDataDrivenTest extends BaseClass {

    @Test(dataProvider = "jsonDataProvider", dataProviderClass = utils.DataProviders.class)
    public void testAddNewProduct(Map<String, String> data) {
        String title = data.get("title");                        // Get product title from data provider
        double price = Double.parseDouble(data.get("price"));     // Get and convert product price
        String category = data.get("category");                  // Get product category
        String description = data.get("description");            // Get product description
        String image = data.get("image");                        // Get product image URL

        Product newProduct = new Product(title, price, description, image, category); // Create product object

        int productId = given()
            .contentType(ContentType.JSON)                      // Set request content type to JSON
            .body(newProduct)                                   // Set request body with product object
        .when()
            .post(Routes.CREATE_PRODUCT)                        // Send POST request to create new product
        .then()
            .log().body()                                       // Log the response body
            .statusCode(200)                                    // Validate response status code 200 OK
            .body("id", notNullValue())                         // Validate product ID is returned
            .body("title", equalTo(newProduct.getTitle()))      // Validate title in response matches
            .extract().jsonPath().getInt("id");                // Extract product ID from response

        System.out.println("Product ID======> " + productId);   // Print created product ID

        // Delete the product to clean up after test
        given()
            .pathParam("id", productId)                        // Set product ID as path parameter
        .when()
            .delete(Routes.DELETE_PRODUCT)                      // Send DELETE request
        .then()
            .statusCode(200);                                   // Validate deletion was successful

        System.out.println("Deleted Product ID======> " + productId); // Print deleted product ID
    }
}
