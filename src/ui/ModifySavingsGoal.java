package ui;

import controller.SavingsController;
import model.SavingsGoal;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ModifySavingsGoal extends JFrame {

    private final SavingsController controller = new SavingsController();
    private final JComboBox<String> goalSelector;
    private final JTextField nameField;
    private final JTextField targetAmountField;
    private final JTextField savedAmountField;
    private final JTextField targetDateField;
    private final JProgressBar progressBar;
    private final JButton updateBtn;
    private final JButton deleteBtn;

    public ModifySavingsGoal() {
        setTitle("Finance Tracking System - Modify Savings Goal");
        setSize(860, 620);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(UITheme.BG);

        setJMenuBar(createMenuBar());

        add(UITheme.createHeader("Modify / Delete Savings Goal", "Update or remove your existing savings targets"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 14, 15));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER, 1),
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        ));

        formPanel.add(UITheme.styledLabel("Select Existing Goal:"));
        goalSelector = new JComboBox<>();
        UITheme.styleInput(goalSelector);
        goalSelector.addActionListener(e -> populateSelectedGoal());
        formPanel.add(goalSelector);

        formPanel.add(UITheme.styledLabel("Goal Name:"));
        nameField = new JTextField();
        UITheme.styleInput(nameField);
        formPanel.add(nameField);

        formPanel.add(UITheme.styledLabel("Target Amount (Rs.):"));
        targetAmountField = new JTextField();
        UITheme.styleInput(targetAmountField);
        formPanel.add(targetAmountField);

        formPanel.add(UITheme.styledLabel("Saved Amount (0 or +ve Rs.):"));
        savedAmountField = new JTextField();
        UITheme.styleInput(savedAmountField);
        formPanel.add(savedAmountField);

        formPanel.add(UITheme.styledLabel("Target Date (YYYY-MM-DD):"));
        targetDateField = new JTextField();
        UITheme.styleInput(targetDateField);
        formPanel.add(targetDateField);

        formPanel.add(UITheme.styledLabel("Current Progress:"));
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setFont(UITheme.BUTTON_FONT);
        progressBar.setForeground(UITheme.BLUE);
        formPanel.add(progressBar);

        JPanel centerWrap = new JPanel(new BorderLayout());
        centerWrap.setBackground(UITheme.BG);
        centerWrap.setBorder(BorderFactory.createEmptyBorder(20, 45, 10, 45));
        centerWrap.add(formPanel, BorderLayout.CENTER);
        add(centerWrap, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 15));
        buttonPanel.setBackground(UITheme.BG);
        updateBtn = new JButton("Update Goal");
        deleteBtn = new JButton("Delete Goal");
        JButton viewGraphBtn = new JButton("View Progress Graph");
        JButton backBtn = new JButton("Back to Dashboard");

        UITheme.stylePrimaryButton(updateBtn);
        UITheme.styleDangerButton(deleteBtn);
        UITheme.styleSecondaryButton(viewGraphBtn);
        UITheme.styleSecondaryButton(backBtn);

        updateBtn.addActionListener(e -> handleUpdateGoal());
        deleteBtn.addActionListener(e -> handleDeleteGoal());
        viewGraphBtn.addActionListener(e -> { new ViewGraph(); dispose(); });
        backBtn.addActionListener(e -> goBack());

        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(viewGraphBtn);
        buttonPanel.add(backBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        loadGoalsIntoDropdown();
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem backItem = new JMenuItem("Back to Dashboard");
        JMenuItem refreshItem = new JMenuItem("Refresh Goals");
        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(backItem);
        fileMenu.add(refreshItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu navigateMenu = new JMenu("Navigate");
        JMenuItem graphItem = new JMenuItem("View Graph");
        JMenuItem historyItem = new JMenuItem("View Transaction History");
        navigateMenu.add(graphItem);
        navigateMenu.add(historyItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(navigateMenu);
        menuBar.add(helpMenu);

        backItem.addActionListener(e -> goBack());
        refreshItem.addActionListener(e -> loadGoalsIntoDropdown());
        exitItem.addActionListener(e -> System.exit(0));
        graphItem.addActionListener(e -> { new ViewGraph(); dispose(); });
        historyItem.addActionListener(e -> { new ManageTransactions(); dispose(); });
        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Finance Tracking System - Modify / Delete Savings Goal"));

        return menuBar;
    }

    private void loadGoalsIntoDropdown() {
        goalSelector.removeAllItems();
        List<SavingsGoal> goals = controller.getGoals();
        if (goals.isEmpty()) {
            goalSelector.addItem("No goals available");
            nameField.setText("");
            targetAmountField.setText("");
            savedAmountField.setText("");
            targetDateField.setText("");
            progressBar.setValue(0);
            progressBar.setString("0%");
            setFormEnabled(false);
            return;
        }
        setFormEnabled(true);
        for (SavingsGoal g : goals) {
            goalSelector.addItem(g.getGoalName());
        }
        populateSelectedGoal();
    }

    private void populateSelectedGoal() {
        int index = goalSelector.getSelectedIndex();
        List<SavingsGoal> goals = controller.getGoals();
        if (index < 0 || index >= goals.size()) return;

        SavingsGoal selected = goals.get(index);
        nameField.setText(selected.getGoalName());
        targetAmountField.setText(selected.getTargetAmount().toPlainString());
        savedAmountField.setText(selected.getSavedAmount().toPlainString());
        targetDateField.setText(selected.getTargetDate().toString());
        updateProgressBar(selected.getSavedAmount(), selected.getTargetAmount());
    }

    private void handleUpdateGoal() {
        int index = goalSelector.getSelectedIndex();
        List<SavingsGoal> goals = controller.getGoals();
        if (index < 0 || index >= goals.size()) {
            JOptionPane.showMessageDialog(this, "No valid goal selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String updatedName = nameField.getText().trim();
        String targetText = targetAmountField.getText().trim();
        String savedText = savedAmountField.getText().trim();
        String dateText = targetDateField.getText().trim();

        BigDecimal target;
        BigDecimal saved;
        LocalDate date;

        try {
            target = new BigDecimal(targetText);
            saved = new BigDecimal(savedText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values for amounts (e.g. 50000, 0, or -500).", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            date = LocalDate.parse(dateText);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Please enter date in YYYY-MM-DD format.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String controllerError = controller.updateGoal(index, updatedName, target, date, saved);
        if (controllerError != null) {
            JOptionPane.showMessageDialog(this, controllerError, "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        updateProgressBar(saved, target);
        JOptionPane.showMessageDialog(this, "Savings goal updated in MySQL database!", "Success", JOptionPane.INFORMATION_MESSAGE);
        loadGoalsIntoDropdown();
        goalSelector.setSelectedIndex(index);
    }

    private void handleDeleteGoal() {
        int index = goalSelector.getSelectedIndex();
        List<SavingsGoal> goals = controller.getGoals();
        if (index < 0 || index >= goals.size()) {
            JOptionPane.showMessageDialog(this, "No valid goal selected to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        SavingsGoal selected = goals.get(index);
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete savings goal '" + selected.getGoalName() + "' from the database?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String error = controller.deleteGoal(index);
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Delete Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Savings goal deleted from MySQL database!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        loadGoalsIntoDropdown();
    }

    private void updateProgressBar(BigDecimal saved, BigDecimal target) {
        if (target.compareTo(BigDecimal.ZERO) <= 0) {
            progressBar.setValue(0);
            progressBar.setString("0%");
            return;
        }
        int rawPct = saved.multiply(new BigDecimal("100"))
                          .divide(target, 0, RoundingMode.HALF_UP)
                          .intValue();
        int clamped = Math.max(0, Math.min(100, rawPct));
        progressBar.setValue(clamped);
        progressBar.setString(rawPct + "%");
    }

    private void setFormEnabled(boolean enabled) {
        nameField.setEnabled(enabled);
        targetAmountField.setEnabled(enabled);
        savedAmountField.setEnabled(enabled);
        targetDateField.setEnabled(enabled);
        updateBtn.setEnabled(enabled);
        deleteBtn.setEnabled(enabled);
    }

    private void goBack() {
        dispose();
    }
}
