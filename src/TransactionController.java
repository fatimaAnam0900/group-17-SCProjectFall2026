import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// TransactionController is the CONTROLLER class (MVC) for UC-2 Add Transaction.
// The screen (View) sends the entered data here. The controller checks it,
// and then asks TransactionDAO to save it in the database.
public class TransactionController {

    private final TransactionDAO dao = new TransactionDAO();
    private Transaction last; // the last transaction saved by this controller

    // categoryId comes from the category drop-down (a Category object has the id).
    // Returns null if the transaction was saved, otherwise an error message.
    public String addTransaction(String type, BigDecimal amount, int categoryId,
                                 LocalDate date, String description) {

        if (type == null || (!type.equals("Income") && !type.equals("Expense"))) {
            return "Transaction type must be Income or Expense.";
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Amount must be greater than zero.";
        }
        if (categoryId <= 0) {
            return "Category is required.";
        }
        if (date == null || date.isAfter(LocalDate.now())) {
            return "Date is required and cannot be in the future.";
        }
        if (description != null && description.length() > 255) {
            return "Description cannot be longer than 255 characters.";
        }

        try {
            Transaction t = new Transaction(0, Session.getUserId(), categoryId, type,
                                            amount, null, date, description);
            dao.addTransaction(t); // saves and fills in the new id
            last = t;
            return null; // saved

        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    // All transactions of the logged-in user, newest first (for the display screen)
    public List<Transaction> getTransactions() {
        try {
            return dao.getByUser(Session.getUserId());
        } catch (SQLException e) {
            System.err.println("Could not load transactions: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public int getCount()         { return getTransactions().size(); }
    public Transaction getLast()  { return last; }
}
