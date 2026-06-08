package pojo;

public class Login {

    private String username;  // Username for login
    private String password;  // Password for login

    // Constructor to initialize username and password
    public Login(String username, String password) {
        this.username = username;  // Set username
        this.password = password;  // Set password
    }

    // ==========================
    // Getters
    // ==========================
    public String getUsername() {
        return username;           // Return username
    }

    public String getPassword() {
        return password;           // Return password
    }

    // ==========================
    // Setters
    // ==========================
    public void setUsername(String username) {
        this.username = username;  // Set username
    }

    public void setPassword(String password) {
        this.password = password;  // Set password
    }
}
