package routes;

public class Routes {

    // The Routes class defines all the API endpoints for interacting with the Fake Store API.
    // It contains constants for base URL and all REST API paths related to Products, Users, Carts, and Authentication.
    // This approach avoids hardcoding URL strings throughout the code and makes it easier to maintain and update endpoints.

    public static final String BASE_URL                  = "https://fakestoreapi.com";            // Base URL of the Fake Store API

    // ==========================
    // Product-related Endpoints
    // ==========================
    public static final String GET_ALL_PRODUCTS         = "/products";                            // Fetch all products
    public static final String GET_PRODUCT_BY_ID        = "/products/{id}";                       // Fetch a product by its ID
    public static final String GET_PRODUCTS_WITH_LIMIT  = "/products?limit={limit}";              // Fetch products with a limit
    public static final String GET_PRODUCTS_SORTED      = "/products?sort={order}";               // Fetch products sorted
    public static final String GET_ALL_CATEGORIES       = "/products/categories";                 // Fetch all categories
    public static final String GET_PRODUCTS_BY_CATEGORY = "/products/category/{category}";        // Fetch products by category
    public static final String CREATE_PRODUCT           = "/products";                            // Create a new product
    public static final String UPDATE_PRODUCT           = "/products/{id}";                       // Update a product by ID
    public static final String DELETE_PRODUCT           = "/products/{id}";                       // Delete a product by ID

    // ==========================
    // User-related Endpoints
    // ==========================
    public static final String GET_ALL_USERS            = "/users";                               // Fetch all users
    public static final String GET_USER_BY_ID           = "/users/{id}";                          // Fetch a user by ID
    public static final String GET_USERS_WITH_LIMIT     = "/users?limit={limit}";                 // Fetch users with a limit
    public static final String GET_USERS_SORTED         = "/users?sort={order}";                  // Fetch users sorted
    public static final String CREATE_USER              = "/users";                               // Create a new user
    public static final String UPDATE_USER              = "/users/{id}";                          // Update a user by ID
    public static final String DELETE_USER              = "/users/{id}";                          // Delete a user by ID

    // ==========================
    // Cart-related Endpoints
    // ==========================
    public static final String GET_ALL_CARTS            = "/carts";                               // Fetch all carts
    public static final String GET_CART_BY_ID           = "/carts/{id}";                          // Fetch a cart by ID
    public static final String GET_CARTS_BY_DATE_RANGE  = "/carts?startdate={startdate}&enddate={enddate}"; // Fetch carts within a date range
    public static final String GET_USER_CART            = "/carts/user/{userId}";                 // Fetch all carts for a user
    public static final String GET_CARTS_WITH_LIMIT     = "/carts?limit={limit}";                 // Fetch carts with a limit
    public static final String GET_CARTS_SORTED         = "/carts?sort={order}";                  // Fetch carts sorted
    public static final String CREATE_CART              = "/carts";                               // Create a new cart
    public static final String UPDATE_CART              = "/carts/{id}";                          // Update a cart by ID
    public static final String DELETE_CART              = "/carts/{id}";                          // Delete a cart by ID

    // ==========================
    // Authentication Endpoint
    // ==========================
    public static final String AUTH_LOGIN               = "/auth/login";                          // User login endpoint
}
