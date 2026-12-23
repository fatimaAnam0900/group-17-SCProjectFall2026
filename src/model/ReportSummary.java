package model;

import java.math.BigDecimal;

public class ReportSummary {

    private final boolean hasData;
    private final BigDecimal totalIncome;
    private final BigDecimal totalExpense;

    public ReportSummary(boolean hasData, BigDecimal totalIncome, BigDecimal totalExpense) {
        this.hasData = hasData;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
    }

    public boolean hasData() { return hasData; }
    public BigDecimal getTotalIncome() { return totalIncome; }
    public BigDecimal getTotalExpense() { return totalExpense; }
    public BigDecimal getSavings() { return totalIncome.subtract(totalExpense); }
}
