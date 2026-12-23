package controller;

import dao.UserDAO;
import model.User;

import java.sql.SQLException;

/** Controller for the Signup view. */
public class SignupController {
    private final UserDAO userDAO = new UserDAO();

    public String register(String name, String email, String password, String confirmPassword) {
        name = name == null ? "" : name.trim();
        email = email == null ? "" : email.trim();
        String error = AuthValidator.validateSignup(name, email, password, confirmPassword);
        if (error != null) {
            return error;
        }
        try {
            if (userDAO.emailExists(email)) {
                return "This email is already registered.";
            }
            if (userDAO.usernameExists(name)) {
                return "This username is already taken.";
            }
            User user = new User(0, name, email, password);
            return userDAO.addUser(user) > 0 ? AuthController.REGISTERED : "Account could not be created.";
        } catch (SQLException ex) {
            return "Database error: " + ex.getMessage();
        }
    }
}
