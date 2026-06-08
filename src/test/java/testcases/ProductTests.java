package testcases;

import pojo.Product;
import routes.Routes;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.util.List;

public class ProductTests extends BaseClass 
{

    // 1) Test to retrieve all products
    @Test
    public void testGetAllProducts() {
        given()
        .when()
            .get(Routes.GET_ALL_PRODUCTS)               // Send GET request to fetch all products
        .then()
            .statusCode(200)                            // Validate status code 200 OK
            .body("size()", greaterThan(0));            // Validate response is not empty
    }

    // 2) Test to retrieve a single product by ID
    @Test
    public void testGetSingleProductById() {
        int productId = configReader.getIntProperty("productId"); // Read product ID from config

        given()
            .pathParam("id", productId)                // Set product ID as path parameter
        .when()
            .get(Routes.GET_PRODUCT_BY_ID)             // Send GET request for single product
        .then()
            .statusCode(200)                            // Validate status code
            .log().body();                              // Log response body
    }

    // 3) Test to retrieve a limited number of products
    @Test
    public void testGetLimitedProducts() {
        int limit = configReader.getIntProperty("limit");       // Read limit from config

        given()
            .pathParam("limit", limit)                          // Set limit as path parameter
        .when()
            .get(Routes.GET_PRODUCTS_WITH_LIMIT)               // GET request with limit
        .then()
            .statusCode(200)
            .log().body()
            .body("size()", equalTo(3));                        // Validate size matches expected
    }

    // 4) Test to retrieve products sorted in descending order
    @Test
    public void testGetSortedProducts() {
        Response response = given()
            .pathParam("order", "desc")                        // Set order to descending
        .when()
            .get(Routes.GET_PRODUCTS_SORTED)                  // GET request for sorted products
        .then()
            .statusCode(200)
            .extract().response();                             // Extract response for further validation

        List<Integer> productIds = response.jsonPath().getList("id", Integer.class); // Extract product IDs
        assertThat(isSortedDesceding(productIds), is(true));   // Validate descending order
        
        
     /*  List<Integer> sortedIds = new ArrayList<>(productIds);// Create a copy of the original list
        sortedIds.sort(Collections.reverseOrder());// Sort the copy in descending order
        Assert.assertEquals(productIds, sortedIds, "Products are NOT in descending order");// Compare original list with sorted list
        
    */
    }

    // 5) Test to retrieve products sorted in ascending order
    @Test
    public void testGetSortedProductsAsc() {
        Response response = given()
            .pathParam("order", "asc")                         // Set order to ascending
        .when()
            .get(Routes.GET_PRODUCTS_SORTED)
        .then()
            .statusCode(200)
            .extract().response();

        List<Integer> productIds = response.jsonPath().getList("id", Integer.class);
        assertThat(isSortedAsceding(productIds), is(true));    // Validate ascending order
        
        
   /*     List<Integer> sortedIds = new ArrayList<>(productIds); // Create a copy of the original list
			Collections.sort(sortedIds);      	 // Sort the copy in ascending order
			Assert.assertEquals(productIds, sortedIds, "Products are NOT in ascending order");// Compare original list with sorted list
*/	
    }

    // 6) Test to get all product categories
    @Test
    public void testGetAllCategories() {
        given()
        .when()
            .get(Routes.GET_ALL_CATEGORIES)                    // GET request for all categories
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0));                   // Validate non-empty response
    }

    // 7) Test to get products by category
    @Test
    public void testGetProductsByCategory() {
        given()
            .pathParam("category", "electronics")            // Set category as path parameter
        .when()
            .get(Routes.GET_PRODUCTS_BY_CATEGORY)            // GET request for category
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0))                  // Validate non-empty
            .body("category", everyItem(notNullValue()))    // Validate category field exists for all products
            .body("category", everyItem(equalTo("electronics"))) // Validate all categories match for all products
            .log().body();                                   // Log response
    }

    // 8) Test to add a new product
    @Test
    public void testAddNewProduct() {
        Product newProduct = Payload.productPayload();         // Generate new product payload

        int productId = given()
            .contentType(ContentType.JSON)                    // Set content type to JSON
            .body(newProduct)                                 // Set request body
        .when()
            .post(Routes.CREATE_PRODUCT)                      // POST request to create product
        .then()
            .log().body()
            .statusCode(201)
            .body("id", notNullValue())                       // Validate ID is returned
            .body("title", equalTo(newProduct.getTitle()))   // Validate title matches
            .extract().jsonPath().getInt("id");             // Extract product ID

        System.out.println("Created Product ID: " + productId);
    }

    // 9) Test to update an existing product
    @Test
    public void testUpdateProduct() {
        int productId = configReader.getIntProperty("productId"); // Read product ID from config
        Product updatedPayload = Payload.productPayload();        // Generate new payload

        given()
            .contentType(ContentType.JSON)
            .body(updatedPayload)
            .pathParam("id", productId)                         // Set ID to update
        .when()
            .put(Routes.UPDATE_PRODUCT)                         // PUT request to update
        .then()
            .log().body()
            .statusCode(200)
            .body("title", equalTo(updatedPayload.getTitle())); // Validate updated title
    }

    // 10) Test to delete a product
    @Test
    public void testDeleteProduct() {
        int productId = configReader.getIntProperty("productId"); // Read product ID

        given()
            .pathParam("id", productId)                         // Set ID to delete
        .when()
            .delete(Routes.DELETE_PRODUCT)                      // DELETE request
        .then()
            .statusCode(200);                                   // Validate successful deletion
    }
}
