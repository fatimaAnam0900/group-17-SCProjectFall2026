package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;


public class SavingsGoal {

    private int goalId;
    private int userId;
    private String goalName;
    private BigDecimal targetAmount;
    private LocalDate targetDate;
    private BigDecimal savedAmount;

    // Old constructor (still used by the current screens and controller)
    public SavingsGoal(String goalName, BigDecimal targetAmount,
                       LocalDate targetDate, BigDecimal savedAmount) {
        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.targetDate = targetDate;
        this.savedAmount = savedAmount;
    }

    // New constructor: used with the database
    public SavingsGoal(int goalId, int userId, String goalName, BigDecimal targetAmount,
                       LocalDate targetDate, BigDecimal savedAmount) {
        this(goalName, targetAmount, targetDate, savedAmount);
        this.goalId = goalId;
        this.userId = userId;
    }

    public int getGoalId()              { return goalId; }
    public int getUserId()              { return userId; }
    public String getGoalName()         { return goalName; }
    public BigDecimal getTargetAmount() { return targetAmount; }
    public LocalDate getTargetDate()    { return targetDate; }
    public BigDecimal getSavedAmount()  { return savedAmount; }

    public void setGoalId(int goalId)                  { this.goalId = goalId; }
    public void setGoalName(String goalName)           { this.goalName = goalName; }
    public void setTargetAmount(BigDecimal target)     { this.targetAmount = target; }
    public void setTargetDate(LocalDate targetDate)    { this.targetDate = targetDate; }
    public void setSavedAmount(BigDecimal savedAmount) { this.savedAmount = savedAmount; }

    // Progress in percent = saved / target * 100
    public BigDecimal getProgress() {
        return savedAmount.multiply(new BigDecimal("100"))
                          .divide(targetAmount, 2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return goalName + " | Target " + targetAmount + " | By " + targetDate
             + " | Saved " + savedAmount + " | Progress " + getProgress() + "%";
    }
}
