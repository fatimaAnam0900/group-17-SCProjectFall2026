package controller;

import model.Session;
import model.User;

/** Shared authentication session state and facade. */
public class AuthController {
    public static final String REGISTERED = "Account created successfully.";
    public static final String LOGGED_IN = "Login successful.";

    public String register(String name, String email, String password, String confirmPassword) {
        return new SignupController().register(name, email, password, confirmPassword);
    }

    public String login(String email, String password) {
        return new LoginController().login(email, password);
    }

    static void setCurrentUser(User user) {
        Session.setUser(user);
    }

    public void logout() {
        Session.clear();
    }

    public User getCurrentUser() {
        return Session.getUser();
    }
}
