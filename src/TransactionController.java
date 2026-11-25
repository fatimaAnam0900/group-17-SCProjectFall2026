import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// TransactionController is the CONTROLLER class (MVC).
// The screen (View) sends the entered data here. The controller checks it,
// creates a Transaction (Model) and keeps it.
// Right now transactions are kept in a list in memory.
// Later this class will call the database code (DAO) instead.
public class TransactionController {

    private final List<Transaction> transactions = new ArrayList<>();

    // Accepts the data from the screen.
    // Returns null if the transaction was accepted,
    // otherwise returns an error message to show to the user.
    public String addTransaction(String type, BigDecimal amount,
                                 String category, LocalDate date) {

        // The controller checks again, so wrong data is never accepted
        // even if some other screen calls this method.
        if (type == null || (!type.equals("Income") && !type.equals("Expense"))) {
            return "Transaction type must be Income or Expense.";
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Amount must be greater than zero.";
        }
        if (category == null || category.trim().isEmpty()) {
            return "Category is required.";
        }
        if (date == null || date.isAfter(LocalDate.now())) {
            return "Date is required and cannot be in the future.";
        }

        // Create the Model object and keep it
        Transaction t = new Transaction(type, amount, category, date);
        transactions.add(t);

        return null; // accepted
    }

    // Returns how many transactions have been accepted so far
    public int getCount() {
        return transactions.size();
    }

    // Returns the last accepted transaction (or null if none)
    public Transaction getLast() {
        if (transactions.isEmpty()) {
            return null;
        }
        return transactions.get(transactions.size() - 1);
    }
}
