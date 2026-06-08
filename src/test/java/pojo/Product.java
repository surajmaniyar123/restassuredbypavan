package pojo;

public class Product {

    private String title;        // Product title/name
    private double price;        // Product price
    private String description;  // Product description
    private String image;        // URL or path to product image
    private String category;     // Product category

    // Constructor to initialize all product fields
    public Product(String title, double price, String description, String image, String category) {
        this.title       = title;       // Set product title
        this.price       = price;       // Set product price
        this.description = description; // Set product description
        this.image       = image;       // Set product image
        this.category    = category;    // Set product category
    }

    // ==========================
    // Getters
    // ==========================
    public String getTitle() {
        return title;                 // Return product title
    }

    public double getPrice() {
        return price;                 // Return product price
    }

    public String getDescription() {
        return description;           // Return product description
    }

    public String getImage() {
        return image;                 // Return product image
    }

    public String getCategory() {
        return category;              // Return product category
    }

    // ==========================
    // Setters
    // ==========================
    public void setTitle(String title) {
        this.title = title;           // Set product title
    }

    public void setPrice(double price) {
        this.price = price;           // Set product price
    }

    public void setDescription(String description) {
        this.description = description; // Set product description
    }

    public void setImage(String image) {
        this.image = image;           // Set product image
    }

    public void setCategory(String category) {
        this.category = category;     // Set product category
    }
}
