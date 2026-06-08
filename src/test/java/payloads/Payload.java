package payloads;

import java.text.SimpleDateFormat;          // For formatting Date objects to Strings
import java.util.ArrayList;                // For creating dynamic lists
import java.util.Date;                     // For current date
import java.util.List;                     // List interface
import java.util.Locale;                   // Locale for date formatting
import java.util.Random;                   // For generating random numbers

import com.github.javafaker.Faker;         // Library to generate fake data

import pojo.Address;                       // Address POJO
import pojo.Cart;                          // Cart POJO
import pojo.CartProduct;                   // CartProduct POJO
import pojo.Geolocation;                   // Geolocation POJO
import pojo.Login;                         // Login POJO
import pojo.Name;                          // Name POJO
import pojo.Product;                       // Product POJO
import pojo.User;                          // User POJO

public class Payload {

    private static final Faker faker = new Faker();                       // Faker instance to generate fake data
    private static final String categories[] = {"electronics", "furniture", "clothing", "books", "beauty"};  // Example product categories
    private static final Random random = new Random();                   // Random instance for generating random values

    // ==========================
    // Product Payload
    // ==========================
    public static Product productPayload() {
        String name        = faker.commerce().productName();             // Generate random product name
        double price       = Double.parseDouble(faker.commerce().price());// Generate random price and convert to double
        String description = faker.lorem().sentence();                   // Generate random description
        String imageUrl    = "https://i.pravatar.cc/100";                // Placeholder image URL
        String category    = categories[random.nextInt(categories.length)]; // Random category from array

        return new Product(name, price, description, imageUrl, category); // Create and return Product object
        
       // Product product = new Product (name, price, description, imageUrl, category);// General Approach
       // return product;
    }

    // ==========================
    // User Payload
    // ==========================
    public static User userPayload() {
        // Generate name
        String firstname = faker.name().firstName();                     // Random first name
        String lastname  = faker.name().lastName();                      // Random last name
        Name name        = new Name(firstname, lastname);               // Create Name object

        // Generate location
        String lat = faker.address().latitude();                         // Random latitude
        String lng = faker.address().longitude();                        // Random longitude
        Geolocation location = new Geolocation(lat, lng);               // Create Geolocation object

        // Generate address
        String city    = faker.address().city();                         // Random city
        String street  = faker.address().streetName();                   // Random street
        int number     = random.nextInt(100);                            // Random street number
        String zipcode = faker.address().zipCode();                      // Random zip code
        Address address = new Address(city, street, number, zipcode, location); // Create Address object

        // Generate user credentials
        String email       = faker.internet().emailAddress();            // Random email
        String username    = faker.name().username();                    // Random username
        String password    = faker.internet().password();                // Random password
        String phonenumber = faker.phoneNumber().cellPhone();            // Random phone number

        return new User(email, username, password, name, address, phonenumber); // Create and return User object
    }

    // ==========================
    // Cart Payload
    // ==========================
    public static Cart cartPayload(int userId) {
        List<CartProduct> products = new ArrayList<>();                  // List to store products in the cart

        // Add one random product to the cart
        int productId = random.nextInt(100);                             // Random product ID
        int quantity  = random.nextInt(10) + 1;                          // Random quantity between 1 and 10
        CartProduct cartProduct = new CartProduct(productId, quantity);  // Create CartProduct object
        products.add(cartProduct);                                        // Add to products list

        // Generate current date in yyyy-MM-dd format
        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH); // Date formatter
        String date = outputFormat.format(new Date());                   // Convert current date to String

        return new Cart(userId, date, products);                         // Create and return Cart object
    }

    // ==========================
    // Login Payload
    // ==========================
    public static Login loginPayload() {
        String username = faker.name().username();                       // Random username
        String password = faker.internet().password();                   // Random password

        return new Login(username, password);                            // Create and return Login object
    }
}
