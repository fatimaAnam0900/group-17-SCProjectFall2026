package model;

// User is the MODEL class (MVC). It only holds data.
// Fields follow the users table: user_id, username, email, password.
public class User {

    private int userId;
    private String username;
    private String email;
    private String password;

    // Used when the user is read from the database
    public User(int userId, String username, String email, String password) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Used for a new user (the database creates the id)
    public User(String username, String email, String password) {
        this(0, username, email, password);
    }

    public int getUserId()      { return userId; }
    public String getUsername() { return username; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }

    public void setUserId(int userId) { this.userId = userId; }

    @Override
    public String toString() {
        return userId + " | " + username + " | " + email;
    }
}
