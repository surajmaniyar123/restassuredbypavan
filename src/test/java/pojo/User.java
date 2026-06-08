package pojo;

/*
 Example structure of a User object:
 {
    id:20,
    email:String,
    username:String,
    password:String,
    name:{
        firstname:String,
        lastname:String
    },
    address:{
        city:String,
        street:String,
        number:Number,
        zipcode:String,
        geolocation:{
            lat:String,
            long:String
        }
    },
    phone:String
 }
*/
public class User {

    private String email;     // User's email address
    private String username;  // User's username
    private String password;  // User's password
    private Name name;        // Name object containing first and last names
    private Address address;  // Address object containing city, street, number, zipcode, and geolocation
    private String phone;     // User's phone number

    // Constructor to initialize all fields
    public User(String email, String username, String password, Name name, Address address, String phone) {
        this.email = email;        // Set email
        this.username = username;  // Set username
        this.password = password;  // Set password
        this.name = name;          // Set Name object
        this.address = address;    // Set Address object
        this.phone = phone;        // Set phone number
    }

    // ==========================
    // Getters
    // ==========================
    public String getEmail() {
        return email;              // Return email
    }

    public String getUsername() {
        return username;           // Return username
    }

    public String getPassword() {
        return password;           // Return password
    }

    public Name getName() {
        return name;               // Return Name object
    }

    public Address getAddress() {
        return address;            // Return Address object
    }

    public String getPhone() {
        return phone;              // Return phone number
    }

    // ==========================
    // Setters
    // ==========================
    public void setEmail(String email) {
        this.email = email;        // Set email
    }

    public void setUsername(String username) {
        this.username = username;  // Set username
    }

    public void setPassword(String password) {
        this.password = password;  // Set password
    }

    public void setName(Name name) {
        this.name = name;          // Set Name object
    }

    public void setAddress(Address address) {
        this.address = address;    // Set Address object
    }

    public void setPhone(String phone) {
        this.phone = phone;        // Set phone number
    }
}
