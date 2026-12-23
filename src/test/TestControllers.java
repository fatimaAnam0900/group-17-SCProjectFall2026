package test;

import controller.CategoryController;
import controller.SavingsController;
import controller.TransactionController;
import model.Category;
import model.SavingsGoal;
import model.Transaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

// Temporary class to check the three controllers. Delete it after Step 4.
public class TestControllers {

    public static void main(String[] args) {

        // ---------- Category ----------
        CategoryController cc = new CategoryController();
        System.out.println("1) Add category (empty name)  : " + cc.addCategory("", "Expense"));
        System.out.println("2) Add 'Controller Test'      : " + cc.addCategory("Controller Test", "Expense"));
        System.out.println("3) Add same category again    : " + cc.addCategory("Controller Test", "Expense"));
        System.out.println("   Last saved: " + cc.getLast());

        // ---------- Transaction ----------
        TransactionController tc = new TransactionController();
        List<Category> expenseCategories = cc.getCategories("Expense");
        int categoryId = expenseCategories.get(0).getCategoryId();
        System.out.println("4) Add transaction (amount 0) : "
            + tc.addTransaction("Expense", BigDecimal.ZERO, categoryId, LocalDate.now(), "x"));
        System.out.println("5) Add transaction 100.00     : "
            + tc.addTransaction("Expense", new BigDecimal("100.00"), categoryId,
                                LocalDate.now(), "Saved by controller test"));
        System.out.println("   Last saved: " + tc.getLast());

        // ---------- Savings goal ----------
        SavingsController sc = new SavingsController();
        System.out.println("6) Add goal (past date)       : "
            + sc.addGoal("Old Goal", new BigDecimal("1000"), LocalDate.now().minusDays(1), null));
        System.out.println("7) Add goal 'Controller Goal' : "
            + sc.addGoal("Controller Goal", new BigDecimal("2000"),
                         LocalDate.now().plusMonths(6), new BigDecimal("500")));
        System.out.println("   Last saved: " + sc.getLast());

        // ---------- Read back from the database ----------
        System.out.println("\nCategories in database: " + cc.getCount());
        System.out.println("Transactions in database: " + tc.getCount());
        tc.getTransactions().forEach(t -> System.out.println("  " + t));
        System.out.println("Savings goals in database: " + sc.getCount());
        sc.getGoals().forEach(g -> System.out.println("  " + g));
    }
}
