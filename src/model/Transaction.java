package model;

import java.math.BigDecimal;
import java.time.LocalDate;

// Transaction is the MODEL class (MVC). It only holds data.
// Fields follow the transactions table.
// 'category' is the category NAME (filled by a JOIN, used for display).
// 'categoryId' is what is saved in the database.
public class Transaction {

    private int transactionId;
    private int userId;
    private int categoryId;
    private String type;        // "Income" or "Expense"
    private BigDecimal amount;
    private String category;
    private LocalDate date;
    private String description;

    // Old constructor (still used by the current screens and controller)
    public Transaction(String type, BigDecimal amount, String category, LocalDate date) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // New constructor: used with the database
    public Transaction(int transactionId, int userId, int categoryId, String type,
                       BigDecimal amount, String category, LocalDate date,
                       String description) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.categoryId = categoryId;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    public int getTransactionId()  { return transactionId; }
    public int getUserId()         { return userId; }
    public int getCategoryId()     { return categoryId; }
    public String getType()        { return type; }
    public BigDecimal getAmount()  { return amount; }
    public String getCategory()    { return category; }
    public LocalDate getDate()     { return date; }
    public String getDescription() { return description; }

    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    @Override
    public String toString() {
        return type + " | " + amount + " | " + category + " | " + date;
    }
}
