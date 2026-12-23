package controller;

import dao.CategoryDAO;
import model.Category;
import model.Session;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class CategoryController {

    private final CategoryDAO dao = new CategoryDAO();
    private Category last; // the last category saved by this controller

    // Returns null if the category was saved,
    // otherwise returns an error message to show to the user.
    public String addCategory(String name, String type) {

        if (name == null || name.trim().isEmpty()) {
            return "Category name is required.";
        }
        name = name.trim();
        if (name.length() > 50) {
            return "Category name cannot be longer than 50 characters.";
        }
        if (type == null || (!type.equals("Income") && !type.equals("Expense"))) {
            return "Category type must be Income or Expense.";
        }

        try {
            int userId = Session.getUserId();

            // Duplicate check: same name and type is not allowed for one user
            if (dao.exists(userId, name, type)) {
                return "This category already exists.";
            }

            Category c = new Category(0, userId, name, type);
            dao.addCategory(c); // saves and fills in the new id
            last = c;
            return null; // saved

        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    // All categories of the logged-in user (for lists and drop-downs)
    public List<Category> getCategories() {
        try {
            return dao.getByUser(Session.getUserId());
        } catch (SQLException e) {
            System.err.println("Could not load categories: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Only the categories of one type ("Income" or "Expense")
    public List<Category> getCategories(String type) {
        List<Category> result = new ArrayList<>();
        for (Category c : getCategories()) {
            if (c.getType().equals(type)) {
                result.add(c);
            }
        }
        return result;
    }

    public int getCount()    { return getCategories().size(); }
    public Category getLast() { return last; }
}
