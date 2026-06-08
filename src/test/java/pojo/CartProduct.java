package pojo;

public class CartProduct {

    private int productId;   // ID of the product in the cart
    private int quantity;    // Quantity of the product in the cart

    // Constructor to initialize productId and quantity
    public CartProduct(int productId, int quantity) {
        this.productId = productId;   // Set product ID
        this.quantity = quantity;     // Set quantity
    }

    // ==========================
    // Getters
    // ==========================
    public int getProductId() {
        return productId;            // Return product ID
    }

    public int getQuantity() {
        return quantity;             // Return quantity
    }

    // ==========================
    // Setters
    // ==========================
    public void setProductId(int productId) {
        this.productId = productId;  // Set product ID
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;    // Set quantity
    }
    
    
    @Override public String toString() 
    { 
    	return "CartProduct{" + "productId=" + productId + ", quantity=" + quantity + '}';
}}
