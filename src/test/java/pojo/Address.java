package pojo;

public class Address {

    private String city;           // City name
    private String street;         // Street name
    private int number;            // Street number
    private String zipcode;        // Zip code
    private Geolocation geolocation; // Geolocation object (latitude and longitude)

    // Constructor to initialize all fields
    public Address(String city, String street, int number, String zipcode, Geolocation geolocation) {
        this.city = city;                  // Set city
        this.street = street;              // Set street
        this.number = number;              // Set street number
        this.zipcode = zipcode;            // Set zip code
        this.geolocation = geolocation;    // Set geolocation
    }

    // ==========================
    // Getters
    // ==========================
    public String getCity() {
        return city;                       // Return city
    }

    public String getStreet() {
        return street;                     // Return street
    }

    public int getNumber() {
        return number;                     // Return street number
    }

    public String getZipcode() {
        return zipcode;                     // Return zip code
    }

    public Geolocation getGeolocation() {
        return geolocation;                // Return geolocation
    }

    // ==========================
    // Setters
    // ==========================
    public void setCity(String city) {
        this.city = city;                  // Set city
    }

    public void setStreet(String street) {
        this.street = street;              // Set street
    }

    public void setNumber(int number) {
        this.number = number;              // Set street number
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;            // Set zip code
    }

    public void setGeolocation(Geolocation geolocation) {
        this.geolocation = geolocation;    // Set geolocation
    }
}
