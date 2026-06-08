package pojo;

public class Geolocation {

    private String lat;   // Latitude of the location
    private String lng;   // Longitude of the location

    // Constructor to initialize latitude and longitude
    public Geolocation(String lat, String lng) {
        this.lat = lat;   // Set latitude
        this.lng = lng;   // Set longitude
    }

    // ==========================
    // Getters
    // ==========================
    public String getLat() {
        return lat;       // Return latitude
    }

    public String getLng() {
        return lng;       // Return longitude
    }

    // ==========================
    // Setters
    // ==========================
    public void setLat(String lat) {
        this.lat = lat;   // Set latitude
    }

    public void setLng(String lng) {
        this.lng = lng;   // Set longitude
    }
}
