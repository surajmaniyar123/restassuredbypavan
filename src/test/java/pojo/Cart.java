package pojo;

import java.util.List;                 // List interface for storing multiple CartProduct objects

public class Cart {

    private int userId;                 // ID of the user who owns the cart
    private String date;                // Date of cart creation in String format (e.g., "yyyy-MM-dd")
    private List<CartProduct> products; // List of products in the cart

    // Constructor to initialize all fields
    public Cart(int userId, String date, List<CartProduct> products) {
        this.userId = userId;           // Set user ID
        this.date = date;               // Set cart date
        this.products = products;       // Set list of products
    }

    // ==========================
    // Getters
    // ==========================
    public int getUserId() {
        return userId;                  // Return user ID
    }

    public String getDate() {
        return date;                    // Return cart date
    }

    public List<CartProduct> getProducts() {
        return products;                // Return list of products
    }

    // ==========================
    // Setters
    // ==========================
    public void setUserId(int userId) {
        this.userId = userId;           // Set user ID
    }

    public void setDate(String date) {
        this.date = date;               // Set cart date
    }

    public void setProducts(List<CartProduct> products) {
        this.products = products;       // Set list of products
    }
}
