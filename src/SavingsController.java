import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// SavingsController is the CONTROLLER class (MVC) for UC-5 Add Savings Goal.
// The screen (View) sends the entered data here. The controller checks it,
// creates a SavingsGoal (Model) and keeps it.
// Right now goals are kept in a list in memory.
// Later this class will call the database code (DAO) instead.
public class SavingsController {

    private final List<SavingsGoal> goals = new ArrayList<>();

    // Accepts the data from the screen.
    // Returns null if the goal was accepted,
    // otherwise returns an error message to show to the user.
    public String addGoal(String goalName, BigDecimal targetAmount,
                          LocalDate targetDate, BigDecimal savedAmount) {

        // The controller checks again, so wrong data is never accepted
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

        goals.add(new SavingsGoal(goalName.trim(), targetAmount, targetDate, savedAmount));
        return null; // accepted
    }

    public int getCount() {
        return goals.size();
    }

    public SavingsGoal getLast() {
        if (goals.isEmpty()) {
            return null;
        }
        return goals.get(goals.size() - 1);
    }
}
