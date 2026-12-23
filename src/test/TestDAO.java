package test;

import dao.CategoryDAO;
import dao.SavingsDAO;
import dao.TransactionDAO;
import dao.UserDAO;
import model.Category;
import model.SavingsGoal;
import model.Transaction;
import model.User;

import java.sql.SQLException;

// Temporary class to check all DAO classes. Delete it after Step 3 is complete.
public class TestDAO {

    public static void main(String[] args) {
        try {
            UserDAO userDAO = new UserDAO();
            CategoryDAO categoryDAO = new CategoryDAO();
            TransactionDAO transactionDAO = new TransactionDAO();
            SavingsDAO savingsDAO = new SavingsDAO();

            // 1) Login test (sample user from the SQL script)
            User u = userDAO.login("fatima", "test123");
            System.out.println("Login fatima/test123: " + (u == null ? "FAILED" : "OK -> " + u));
            System.out.println("Login with wrong password: "
                + (userDAO.login("fatima", "wrong") == null ? "OK (rejected)" : "FAILED"));
            if (u == null) {
                return;
            }

            // 2) Write test: add one category (only if it does not exist yet)
            if (!categoryDAO.exists(u.getUserId(), "Test Category", "Expense")) {
                Category c = new Category(0, u.getUserId(), "Test Category", "Expense");
                categoryDAO.addCategory(c);
                System.out.println("Category saved with id " + c.getCategoryId());
            }

            // 3) Read tests
            System.out.println("\nCategories:");
            categoryDAO.getByUser(u.getUserId()).forEach(x -> System.out.println("  " + x));

            System.out.println("\nTransactions:");
            transactionDAO.getByUser(u.getUserId()).forEach(x -> System.out.println("  " + x));

            System.out.println("\nSavings goals:");
            savingsDAO.getByUser(u.getUserId()).forEach(x -> System.out.println("  " + x));

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
