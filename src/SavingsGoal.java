import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

// SavingsGoal is the MODEL class (MVC). It only holds data.
// Fields follow the Week 8 SavingsGoal class.
// progress is calculated from savedAmount and targetAmount, not stored.
public class SavingsGoal {

    private String goalName;
    private BigDecimal targetAmount;
    private LocalDate targetDate;
    private BigDecimal savedAmount;

    public SavingsGoal(String goalName, BigDecimal targetAmount,
                       LocalDate targetDate, BigDecimal savedAmount) {
        this.goalName = goalName;
        this.targetAmount = targetAmount;
        this.targetDate = targetDate;
        this.savedAmount = savedAmount;
    }

    public String getGoalName()         { return goalName; }
    public BigDecimal getTargetAmount() { return targetAmount; }
    public LocalDate getTargetDate()    { return targetDate; }
    public BigDecimal getSavedAmount()  { return savedAmount; }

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
