package controller;

import dao.TransactionDAO;
import model.ReportSummary;
import model.Session;
import model.Transaction;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// TransactionController is the CONTROLLER class (MVC) for Transactions & Reports.
public class TransactionController {

    public static final String UPDATED = "Transaction updated successfully!";
    public static final String DELETED = "Transaction deleted successfully!";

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

    public List<Transaction> getTransactionsByPeriod(String period) {
        LocalDate today = LocalDate.now();
        List<Transaction> all = getTransactions();
        List<Transaction> filtered = new ArrayList<>();

        for (Transaction t : all) {
            if ("Weekly".equalsIgnoreCase(period)) {
                if (!t.getDate().isBefore(today.minusDays(6)) && !t.getDate().isAfter(today)) {
                    filtered.add(t);
                }
            } else if ("Monthly".equalsIgnoreCase(period)) {
                if (t.getDate().getYear() == today.getYear()
                        && t.getDate().getMonth() == today.getMonth()) {
                    filtered.add(t);
                }
            } else {
                filtered.add(t);
            }
        }
        return filtered;
    }

    public Transaction getById(int id) {
        try {
            return dao.findById(Session.getUserId(), id);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load transaction: " + e.getMessage(), e);
        }
    }

    public String updateTransaction(int id, String type, BigDecimal amount, int categoryId,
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
            Transaction t = new Transaction(id, Session.getUserId(), categoryId, type,
                                            amount, null, date, description);
            return dao.updateTransaction(t) ? UPDATED : "This transaction no longer exists.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public String deleteTransaction(int id) {
        if (id <= 0) {
            return "Invalid transaction selected for deletion.";
        }
        try {
            return dao.deleteTransaction(Session.getUserId(), id)
                    ? DELETED : "This transaction no longer exists.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public ReportSummary generateReport(String period) {
        LocalDate today = LocalDate.now();
        LocalDate start;
        if ("Weekly".equals(period)) {
            start = today.minusDays(6);
        } else if ("Monthly".equals(period)) {
            start = today.withDayOfMonth(1);
        } else {
            start = today.withDayOfYear(1);
        }
        try {
            return dao.reportForPeriod(Session.getUserId(), start, today);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not generate report: " + e.getMessage(), e);
        }
    }

    public int getCount()         { return getTransactions().size(); }
    public Transaction getLast()  { return last; }
}
