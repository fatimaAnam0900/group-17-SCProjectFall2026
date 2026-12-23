package ui;

import controller.SavingsController;

import javax.swing.*; 
import java.awt.*;   
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


public class AddSavings extends JFrame {

    private JTextField goalNameField;
    private JTextField targetAmountField;
    private JTextField targetDateField;
    private JTextField savedAmountField;

    // The controller that receives the data from this screen
    private final SavingsController controller = new SavingsController();

    public AddSavings() {

        setTitle("Finance Tracking System - Add Savings Goal");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BG);

        setJMenuBar(createMenuBar());
        add(UITheme.createHeader("Add Savings Goal", "Set a financial target and track your savings"), BorderLayout.NORTH);
        add(UITheme.wrapInPage(createFormPanel()), BorderLayout.CENTER);

        setVisible(true);
    }

    // MENU: File (Back to Main Menu, Clear Form, Exit) and Help (About)
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem backOption = new JMenuItem("Back to Main Menu");
        JMenuItem clearOption = new JMenuItem("Clear Form");
        JMenuItem exitOption = new JMenuItem("Exit");
        fileMenu.add(backOption);
        fileMenu.add(clearOption);
        fileMenu.addSeparator();
        fileMenu.add(exitOption);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutOption = new JMenuItem("About");
        helpMenu.add(aboutOption);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        backOption.addActionListener(e -> goBack());
        clearOption.addActionListener(e -> clearForm());
        exitOption.addActionListener(e -> System.exit(0));
        aboutOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Finance Tracking System - Add Savings Goal (UC-5)"));

        return menuBar;
    }

    // FORM
    private JPanel createFormPanel() {
        JPanel formPanel = UITheme.createCardPanel();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: goal name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(UITheme.styledLabel("Goal Name:"), gbc);
        goalNameField = new JTextField(20);
        UITheme.styleInput(goalNameField);
        gbc.gridx = 1;
        formPanel.add(goalNameField, gbc);

        // Row 1: target amount
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(UITheme.styledLabel("Target Amount:"), gbc);
        targetAmountField = new JTextField(20);
        UITheme.styleInput(targetAmountField);
        gbc.gridx = 1;
        formPanel.add(targetAmountField, gbc);

        // Row 2: target date
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(UITheme.styledLabel("Target Date (yyyy-mm-dd):"), gbc);
        targetDateField = new JTextField(20);
        UITheme.styleInput(targetDateField);
        gbc.gridx = 1;
        formPanel.add(targetDateField, gbc);

        // Row 3: saved amount (optional, starts at 0)
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(UITheme.styledLabel("Already Saved Amount:"), gbc);
        savedAmountField = new JTextField("0", 20);
        UITheme.styleInput(savedAmountField);
        gbc.gridx = 1;
        formPanel.add(savedAmountField, gbc);

        // Row 4: buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        buttonPanel.setBackground(Color.WHITE);
        JButton submitButton = new JButton("Submit");
        JButton modifyButton = new JButton("Edit / Delete Savings Goals");
        JButton backButton = new JButton("Back");
        UITheme.stylePrimaryButton(submitButton);
        UITheme.styleSecondaryButton(modifyButton);
        UITheme.styleSecondaryButton(backButton);
        buttonPanel.add(submitButton);
        buttonPanel.add(modifyButton);
        buttonPanel.add(backButton);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        submitButton.addActionListener(e -> onSubmit());
        modifyButton.addActionListener(e -> new ModifySavingsGoal());
        backButton.addActionListener(e -> goBack());

        return formPanel;
    }

    // SUBMIT: check the input, show an error or accept the data
    private void onSubmit() {
        String error = validateInput(); // null means valid

        if (error != null) {
            JOptionPane.showMessageDialog(this, error,
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String goalName = goalNameField.getText().trim();
        BigDecimal target = new BigDecimal(targetAmountField.getText().trim());
        LocalDate targetDate = LocalDate.parse(targetDateField.getText().trim());
        BigDecimal saved = readSavedAmount();

        // Valid data: send it to the controller
        String controllerError = controller.addGoal(goalName, target, targetDate, saved);

        if (controllerError != null) {
            JOptionPane.showMessageDialog(this, controllerError,
                "Savings Goal Rejected", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
            "Savings goal accepted by controller:\n" + controller.getLast());
        clearForm();
    }

    // Saved amount is optional: an empty field is treated as 0
    private BigDecimal readSavedAmount() {
        String text = savedAmountField.getText().trim();
        if (text.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(text);
    }

    // Returns an error message, or null if the input is valid
    private String validateInput() {

        // Goal name: required, max 50 chars, letters/digits/spaces only
        String name = goalNameField.getText().trim();
        if (name.isEmpty()) {
            return "Please enter the goal name.";
        }
        if (name.length() > 50) {
            return "Goal name cannot be longer than 50 characters.";
        }
        if (!name.matches("[A-Za-z0-9 ]+")) {
            return "Goal name can contain only letters, digits and spaces.";
        }

        // Target amount: required, number, greater than zero, 2 decimals max
        String targetText = targetAmountField.getText().trim();
        if (targetText.isEmpty()) {
            return "Please enter the target amount.";
        }
        BigDecimal target;
        try {
            target = new BigDecimal(targetText);
        } catch (NumberFormatException ex) {
            return "Invalid target amount. Please enter numbers only (e.g. 50000).";
        }
        if (target.compareTo(BigDecimal.ZERO) <= 0) {
            return "Target amount must be greater than zero.";
        }
        if (target.scale() > 2) {
            return "Target amount can have at most 2 digits after the decimal point.";
        }

        // Target date: required, yyyy-mm-dd, must be in the future
        String dateText = targetDateField.getText().trim();
        if (dateText.isEmpty()) {
            return "Please enter the target date.";
        }
        try {
            LocalDate date = LocalDate.parse(dateText);
            if (!date.isAfter(LocalDate.now())) {
                return "Target date must be a future date.";
            }
        } catch (DateTimeParseException ex) {
            return "Invalid date. Please use the format yyyy-mm-dd (e.g. 2027-06-30).";
        }

        // Saved amount: optional, number, not negative, not more than target
        String savedText = savedAmountField.getText().trim();
        if (!savedText.isEmpty()) {
            BigDecimal saved;
            try {
                saved = new BigDecimal(savedText);
            } catch (NumberFormatException ex) {
                return "Invalid saved amount. Please enter numbers only (e.g. 0 or 2500).";
            }
            if (saved.compareTo(BigDecimal.ZERO) < 0) {
                return "Saved amount cannot be negative.";
            }
            if (saved.scale() > 2) {
                return "Saved amount can have at most 2 digits after the decimal point.";
            }
            if (saved.compareTo(target) > 0) {
                return "Saved amount cannot be more than the target amount.";
            }
        }

        return null; // all checks passed
    }

    private void clearForm() {
        goalNameField.setText("");
        targetAmountField.setText("");
        targetDateField.setText("");
        savedAmountField.setText("0");
    }

    // LINKAGE: closes this screen and returns to the previous screen
    private void goBack() {
        dispose();
    }
}
