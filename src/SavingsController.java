import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class SavingsController {

    private final SavingsDAO dao = new SavingsDAO();
    private SavingsGoal last; 

    
    public String addGoal(String goalName, BigDecimal targetAmount,
                          LocalDate targetDate, BigDecimal savedAmount) {

        if (goalName == null || goalName.trim().isEmpty()) {
            return "Goal name is required.";
        }
        if (goalName.trim().length() > 50) {
            return "Goal name cannot be longer than 50 characters.";
        }
        if (targetAmount == null || targetAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Target amount must be greater than zero.";
        }
        if (targetDate == null || !targetDate.isAfter(LocalDate.now())) {
            return "Target date must be a future date.";
        }
        if (savedAmount == null) {
            savedAmount = BigDecimal.ZERO; // saved amount is optional
        }
        if (savedAmount.compareTo(BigDecimal.ZERO) < 0) {
            return "Saved amount cannot be negative.";
        }
        if (savedAmount.compareTo(targetAmount) > 0) {
            return "Saved amount cannot be more than the target amount.";
        }

        try {
            SavingsGoal g = new SavingsGoal(0, Session.getUserId(), goalName.trim(),
                                            targetAmount, targetDate, savedAmount);
            dao.addGoal(g); // saves and fills in the new id
            last = g;
            return null; // saved

        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    // All goals of the logged-in user (for the display screen)
    public List<SavingsGoal> getGoals() {
        try {
            return dao.getByUser(Session.getUserId());
        } catch (SQLException e) {
            System.err.println("Could not load savings goals: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public int getCount()          { return getGoals().size(); }
    public SavingsGoal getLast()   { return last; }
}
