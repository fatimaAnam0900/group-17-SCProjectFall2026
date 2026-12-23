package ui;

import controller.SavingsController;
import controller.TransactionController;
import model.SavingsGoal;
import model.Transaction;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class ViewGraph extends JFrame {

    private final TransactionController txController = new TransactionController();
    private final SavingsController savingsController = new SavingsController();

    private final JComboBox<String> periodCombo;
    private final JLabel incomeLabel;
    private final JLabel expenseLabel;
    private final JLabel savingsSummaryLabel;
    private final ChartPanel chartPanel;

    public ViewGraph() {
        setTitle("Finance Tracking System - View Graph");
        setSize(980, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.BG);

        setJMenuBar(createMenuBar());

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UITheme.NAVY);
        topPanel.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));
        JLabel title = new JLabel("Financial Graphs (Income, Expenses & Savings Progress)");
        title.setFont(UITheme.HEADER_FONT);
        title.setForeground(Color.WHITE);
        topPanel.add(title, BorderLayout.WEST);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        filterPanel.setBackground(UITheme.NAVY);
        JLabel periodLabel = new JLabel("Select Period: ");
        periodLabel.setFont(UITheme.LABEL_FONT);
        periodLabel.setForeground(Color.WHITE);
        filterPanel.add(periodLabel);
        periodCombo = new JComboBox<>(new String[]{"All Time", "Monthly", "Weekly"});
        periodCombo.setFont(UITheme.INPUT_FONT);
        periodCombo.addActionListener(e -> refreshData());
        filterPanel.add(periodCombo);
        topPanel.add(filterPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerContainer = new JPanel(new BorderLayout(12, 12));
        centerContainer.setBackground(UITheme.BG);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(12, 20, 10, 20));

        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        summaryPanel.setBackground(UITheme.BG);
        incomeLabel = createSummaryCard("Total Income", "Rs. 0.00", new Color(34, 139, 34));
        expenseLabel = createSummaryCard("Total Expenses", "Rs. 0.00", UITheme.DANGER);
        savingsSummaryLabel = createSummaryCard("Savings Goals Progress", "0%", UITheme.BLUE);
        summaryPanel.add(incomeLabel);
        summaryPanel.add(expenseLabel);
        summaryPanel.add(savingsSummaryLabel);
        centerContainer.add(summaryPanel, BorderLayout.NORTH);

        chartPanel = new ChartPanel();
        centerContainer.add(chartPanel, BorderLayout.CENTER);
        add(centerContainer, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 15));
        bottomPanel.setBackground(UITheme.BG);
        JButton refreshBtn = new JButton("Refresh Graph");
        JButton historyBtn = new JButton("View Transaction History");
        JButton modifyGoalBtn = new JButton("Modify Savings Goal");
        JButton backBtn = new JButton("Back to Dashboard");

        UITheme.stylePrimaryButton(refreshBtn);
        UITheme.styleSecondaryButton(historyBtn);
        UITheme.styleSecondaryButton(modifyGoalBtn);
        UITheme.styleSecondaryButton(backBtn);

        refreshBtn.addActionListener(e -> refreshData());
        historyBtn.addActionListener(e -> { new ManageTransactions(); dispose(); });
        modifyGoalBtn.addActionListener(e -> { new ModifySavingsGoal(); dispose(); });
        backBtn.addActionListener(e -> goBack());

        bottomPanel.add(refreshBtn);
        bottomPanel.add(historyBtn);
        bottomPanel.add(modifyGoalBtn);
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        refreshData();
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem backItem = new JMenuItem("Back to Dashboard");
        JMenuItem refreshItem = new JMenuItem("Refresh Graph");
        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(backItem);
        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu navigateMenu = new JMenu("Navigate");
        JMenuItem historyItem = new JMenuItem("View Transaction History");
        JMenuItem modifyGoalItem = new JMenuItem("Modify Savings Goal");
        navigateMenu.add(historyItem);
        navigateMenu.add(modifyGoalItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(navigateMenu);
        menuBar.add(helpMenu);

        backItem.addActionListener(e -> goBack());
        refreshItem.addActionListener(e -> refreshData());
        exitItem.addActionListener(e -> System.exit(0));
        historyItem.addActionListener(e -> { new ManageTransactions(); dispose(); });
        modifyGoalItem.addActionListener(e -> { new ModifySavingsGoal(); dispose(); });
        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Finance Tracking System - Financial & Savings Graphs"));

        return menuBar;
    }

    private JLabel createSummaryCard(String heading, String value, Color accent) {
        JLabel label = new JLabel(
            "<html><div style='text-align:center;'>" + heading
            + "<br><span style='font-size:17px;'>" + value + "</span></div></html>",
            SwingConstants.CENTER
        );
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(accent);
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        return label;
    }

    private void refreshData() {
        String period = (String) periodCombo.getSelectedItem();
        List<Transaction> transactions = txController.getTransactionsByPeriod(period);

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;

        for (Transaction t : transactions) {
            if ("Income".equalsIgnoreCase(t.getType())) {
                totalIncome = totalIncome.add(t.getAmount());
            } else if ("Expense".equalsIgnoreCase(t.getType())) {
                totalExpense = totalExpense.add(t.getAmount());
            }
        }

        List<SavingsGoal> goals = savingsController.getGoals();
        BigDecimal totalTarget = BigDecimal.ZERO;
        BigDecimal totalSaved = BigDecimal.ZERO;
        for (SavingsGoal g : goals) {
            totalTarget = totalTarget.add(g.getTargetAmount());
            totalSaved = totalSaved.add(g.getSavedAmount());
        }
        BigDecimal savingsPct = totalTarget.compareTo(BigDecimal.ZERO) > 0
                ? totalSaved.multiply(new BigDecimal("100")).divide(totalTarget, 1, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        incomeLabel.setText("<html><div style='text-align:center;'>Total Income<br><span style='font-size:17px;'>Rs. "
                + totalIncome.setScale(2, RoundingMode.HALF_UP) + "</span></div></html>");
        expenseLabel.setText("<html><div style='text-align:center;'>Total Expenses<br><span style='font-size:17px;'>Rs. "
                + totalExpense.setScale(2, RoundingMode.HALF_UP) + "</span></div></html>");
        savingsSummaryLabel.setText("<html><div style='text-align:center;'>Savings Goals (" + goals.size()
                + ")<br><span style='font-size:17px;'>" + savingsPct + "% Achieved</span></div></html>");

        chartPanel.setData(totalIncome.doubleValue(), totalExpense.doubleValue(), transactions.isEmpty(), goals);
    }

    private void goBack() {
        dispose();
    }

    private static class ChartPanel extends JPanel {
        private double income = 0;
        private double expense = 0;
        private boolean isEmpty = true;
        private List<SavingsGoal> goals;

        public void setData(double income, double expense, boolean isEmpty, List<SavingsGoal> goals) {
            this.income = income;
            this.expense = expense;
            this.isEmpty = isEmpty;
            this.goals = goals;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            g2.setColor(Color.WHITE);
            g2.fillRect(0, 0, width, height);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawRect(0, 0, width - 1, height - 1);

            int leftHalfWidth = width / 2;
            g2.setColor(Color.DARK_GRAY);
            g2.setFont(new Font("Arial", Font.BOLD, 14));
            g2.drawString("Income vs. Expenses", 30, 30);

            if (isEmpty) {
                g2.setColor(Color.GRAY);
                g2.setFont(new Font("Arial", Font.ITALIC, 14));
                g2.drawString("No transactions for this period.", 40, height / 2);
            } else {
                double maxVal = Math.max(income, expense);
                if (maxVal == 0) maxVal = 1;

                int chartBottom = height - 55;
                int maxBarHeight = height - 120;
                int barWidth = 80;

                int incomeBarHeight = (int) ((income / maxVal) * maxBarHeight);
                int expenseBarHeight = (int) ((expense / maxVal) * maxBarHeight);

                int incomeX = (leftHalfWidth / 3) - (barWidth / 2);
                int expenseX = (2 * leftHalfWidth / 3) - (barWidth / 2);

                g2.setColor(Color.DARK_GRAY);
                g2.drawLine(30, chartBottom, leftHalfWidth - 20, chartBottom);

                g2.setColor(new Color(46, 139, 87));
                g2.fillRect(incomeX, chartBottom - incomeBarHeight, barWidth, incomeBarHeight);
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.PLAIN, 12));
                g2.drawString("Income", incomeX + 18, chartBottom + 20);
                g2.drawString("Rs. " + String.format("%.0f", income), incomeX + 8, chartBottom - incomeBarHeight - 8);

                g2.setColor(new Color(205, 92, 92));
                g2.fillRect(expenseX, chartBottom - expenseBarHeight, barWidth, expenseBarHeight);
                g2.setColor(Color.BLACK);
                g2.drawString("Expenses", expenseX + 12, chartBottom + 20);
                g2.drawString("Rs. " + String.format("%.0f", expense), expenseX + 8, chartBottom - expenseBarHeight - 8);
            }

            g2.setColor(new Color(220, 220, 220));
            g2.drawLine(leftHalfWidth, 20, leftHalfWidth, height - 20);

            int rightStart = leftHalfWidth + 25;
            int barMaxW = Math.max(150, leftHalfWidth - 110);
            g2.setColor(Color.DARK_GRAY);
            g2.setFont(new Font("Arial", Font.BOLD, 14));
            g2.drawString("Savings Goals Progress", rightStart, 30);

            if (goals == null || goals.isEmpty()) {
                g2.setColor(Color.GRAY);
                g2.setFont(new Font("Arial", Font.ITALIC, 14));
                g2.drawString("No savings goals found.", rightStart, height / 2);
                return;
            }

            int y = 65;
            for (SavingsGoal goal : goals) {
                int rawPct = goal.getProgress().intValue();
                int pct = Math.max(0, Math.min(100, rawPct));
                int filledW = barMaxW * pct / 100;

                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.BOLD, 13));
                g2.drawString(goal.getGoalName(), rightStart, y);

                g2.setColor(new Color(225, 230, 238));
                g2.fillRoundRect(rightStart, y + 8, barMaxW, 20, 10, 10);

                g2.setColor(new Color(36, 99, 166));
                g2.fillRoundRect(rightStart, y + 8, filledW, 20, 10, 10);

                g2.setColor(Color.BLACK);
                g2.drawString(rawPct + "%", rightStart + barMaxW + 10, y + 23);

                g2.setFont(new Font("Arial", Font.PLAIN, 11));
                g2.drawString("Saved: Rs. " + goal.getSavedAmount() + " / Rs. " + goal.getTargetAmount()
                        + " (By " + goal.getTargetDate() + ")", rightStart, y + 43);

                y += 75;
            }
        }
    }
}
