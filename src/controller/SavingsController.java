package controller;

import dao.SavingsDAO;
import model.SavingsGoal;
import model.Session;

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

    public String updateGoal(int index, String goalName, BigDecimal targetAmount,
                             LocalDate targetDate, BigDecimal savedAmount) {
        List<SavingsGoal> currentGoals = getGoals();
        if (index < 0 || index >= currentGoals.size()) {
            return "Please select a valid savings goal.";
        }
        if (goalName == null || goalName.trim().isEmpty()) {
            return "Goal name is required.";
        }
        if (goalName.trim().length() > 50) {
            return "Goal name cannot be longer than 50 characters.";
        }
        if (!goalName.trim().matches("[A-Za-z0-9 ]+")) {
            return "Goal name can contain only letters, digits and spaces.";
        }
        if (targetAmount == null || targetAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return "Target amount must be greater than zero.";
        }
        if (targetAmount.scale() > 2) {
            return "Target amount can have at most 2 decimal places.";
        }
        if (targetDate == null) {
            return "Target date is required.";
        }
        if (targetDate.isBefore(LocalDate.of(1900, 1, 1)) || targetDate.isAfter(LocalDate.of(2100, 12, 31))) {
            return "Target date must be between 1900-01-01 and 2100-12-31.";
        }
        if (savedAmount == null) {
            return "Saved amount is required.";
        }
        if (savedAmount.compareTo(BigDecimal.ZERO) < 0) {
            return "Saved amount cannot be negative.";
        }
        if (savedAmount.scale() > 2) {
            return "Saved amount can have at most 2 decimal places.";
        }
        if (savedAmount.compareTo(targetAmount) > 0) {
            return "Saved amount cannot exceed target amount.";
        }

        SavingsGoal existing = currentGoals.get(index);
        existing.setGoalName(goalName.trim());
        existing.setTargetAmount(targetAmount);
        existing.setTargetDate(targetDate);
        existing.setSavedAmount(savedAmount);

        try {
            boolean updated = dao.updateGoal(existing);
            return updated ? null : "Database error: Failed to update savings goal in MySQL.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public String deleteGoal(int index) {
        List<SavingsGoal> currentGoals = getGoals();
        if (index < 0 || index >= currentGoals.size()) {
            return "Please select a valid savings goal to delete.";
        }
        int goalId = currentGoals.get(index).getGoalId();
        try {
            boolean deleted = dao.deleteGoal(Session.getUserId(), goalId);
            return deleted ? null : "Database error: Failed to delete savings goal from MySQL.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public int getCount()          { return getGoals().size(); }
    public SavingsGoal getLast()   { return last; }
}
