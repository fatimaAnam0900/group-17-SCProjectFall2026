// Category is the MODEL class (MVC). It only holds data.
// Fields follow the categories table: category_id, user_id, name, type.
public class Category {

    private int categoryId;
    private int userId;
    private String name;
    private String type; // "Income" or "Expense"

    // Old constructor (still used by the current screens and controller)
    public Category(String name, String type) {
        this.name = name;
        this.type = type;
    }

    // New constructor: used with the database
    public Category(int categoryId, int userId, String name, String type) {
        this.categoryId = categoryId;
        this.userId = userId;
        this.name = name;
        this.type = type;
    }

    public int getCategoryId() { return categoryId; }
    public int getUserId()     { return userId; }
    public String getName()    { return name; }
    public String getType()    { return type; }

    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public void setUserId(int userId)         { this.userId = userId; }

    @Override
    public String toString() {
        return name + " | " + type;
    }
}
