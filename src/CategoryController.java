import java.util.ArrayList;
import java.util.List;

// CategoryController is the CONTROLLER class (MVC) for UC-4 Add Category.
// The screen (View) sends the entered data here. The controller checks it,
// creates a Category (Model) and keeps it.
// Right now categories are kept in a list in memory.
// Later this class will call the database code (DAO) instead.
public class CategoryController {

    private final List<Category> categories = new ArrayList<>();

    // Accepts the data from the screen.
    // Returns null if the category was accepted,
    // otherwise returns an error message to show to the user.
    public String addCategory(String name, String type) {

        // The controller checks again, so wrong data is never accepted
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

        // Duplicate check: same name and type is not allowed
        // (the database has the same rule: UNIQUE user_id, name, type)
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(name) && c.getType().equals(type)) {
                return "This category already exists.";
            }
        }

        categories.add(new Category(name, type));
        return null; // accepted
    }

    public int getCount() {
        return categories.size();
    }

    public Category getLast() {
        if (categories.isEmpty()) {
            return null;
        }
        return categories.get(categories.size() - 1);
    }
}
