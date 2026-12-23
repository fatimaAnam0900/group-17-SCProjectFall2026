package controller;

public class AuthValidator {

    public static String validateLogin(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            return "Please enter your email.";
        }
        email = email.trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return "Please enter a valid email address.";
        }
        if (password == null || password.isEmpty()) {
            return "Please enter your password.";
        }
        return null;
    }

    public static String validateSignup(String name, String email, String password, String confirmPassword) {
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty() || confirmPassword == null || confirmPassword.isEmpty()) {
            return "Please fill in all fields.";
        }
        if (name.trim().length() > 50) {
            return "Name must be at most 50 characters.";
        }
        email = email.trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return "Please enter a valid email address.";
        }
        if (password.length() < 6) {
            return "Password must contain at least 6 characters.";
        }
        if (!password.equals(confirmPassword)) {
            return "Passwords do not match.";
        }
        return null;
    }
}
