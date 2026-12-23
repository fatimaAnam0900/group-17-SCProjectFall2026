package controller;

import dao.UserDAO;
import model.User;

import java.sql.SQLException;

/** Controller for the Login view. */
public class LoginController {
    private final UserDAO userDAO = new UserDAO();

    public String login(String email, String password) {
        email = email == null ? "" : email.trim();
        String error = AuthValidator.validateLogin(email, password);
        if (error != null) {
            return error;
        }
        try {
            User user = userDAO.authenticate(email, password);
            if (user == null) {
                return "Invalid email or password.";
            }
            AuthController.setCurrentUser(user);
            return AuthController.LOGGED_IN;
        } catch (SQLException ex) {
            return "Database error: " + ex.getMessage();
        }
    }
}
