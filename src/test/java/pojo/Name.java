package pojo;

public class Name {

    private String firstname;  // First name of the user
    private String lastname;   // Last name of the user

    // Constructor to initialize firstname and lastname
    public Name(String firstname, String lastname) {
        this.firstname = firstname;  // Set first name
        this.lastname = lastname;    // Set last name
    }

    // ==========================
    // Getters
    // ==========================
    public String getFirstname() {
        return firstname;            // Return first name
    }

    public String getLastname() {
        return lastname;             // Return last name
    }

    // ==========================
    // Setters
    // ==========================
    public void setFirstname(String firstname) {
        this.firstname = firstname;  // Set first name
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;    // Set last name
    }
}
