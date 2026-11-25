// Category is the MODEL class (MVC). It only holds data.
// Fields follow the Week 8 Category class (name and type).
// categoryId and userId will be added when the database is connected.
public class Category {

    private String name;
    private String type; // "Income" or "Expense"

    public Category(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() { return name; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return name + " | " + type;
    }
}
