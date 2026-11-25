import java.math.BigDecimal;
import java.time.LocalDate;

// Transaction is the MODEL class (MVC). It only holds data.
// Fields follow the Week 8 Transaction class.
// Later, 'category' will become a categoryId when the database is connected.
public class Transaction {

    private String type;        // "Income" or "Expense"
    private BigDecimal amount;
    private String category;
    private LocalDate date;

    public Transaction(String type, BigDecimal amount, String category, LocalDate date) {
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getType()        { return type; }
    public BigDecimal getAmount()  { return amount; }
    public String getCategory()    { return category; }
    public LocalDate getDate()     { return date; }

    @Override
    public String toString() {
        return type + " | " + amount + " | " + category + " | " + date;
    }
}
