import javax.swing.*; // GUI components
import java.awt.*;   // Layouts and spacing
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

// AddTransaction creates the Add Transaction window (UC-2)
// Step 1: input checks (validation), menu and linkage between screens.
// Step 3 (later): the data will be sent to the controller / FinanceFacade.
public class AddTransaction extends JFrame {

    // Components are fields so that the methods below can read them
    private JRadioButton incomeButton;
    private JRadioButton expenseButton;
    private JTextField amountField;
    private JComboBox<String> categoryBox;
    private JTextField dateField;

    public AddTransaction() {

        setTitle("Add Transaction Screen");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setJMenuBar(createMenuBar()); // Menu bar at the top
        add(createFormPanel(), BorderLayout.CENTER);

        setVisible(true);
    }

    // ---------------------------------------------------------------
    // MENU: File (Back to Main Menu, Clear, Exit) and Help (About)
    // ---------------------------------------------------------------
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

        // LINKAGE: go back to the screen shown after login
        backOption.addActionListener(e -> goBack());
        clearOption.addActionListener(e -> clearForm());
        exitOption.addActionListener(e -> System.exit(0));
        aboutOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Finance Tracking System - Add Transaction (UC-2)"));

        return menuBar;
    }

    // ---------------------------------------------------------------
    // FORM
    // ---------------------------------------------------------------
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: transaction type
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Transaction Type:"), gbc);

        JPanel typePanel = new JPanel();
        incomeButton = new JRadioButton("Income");
        expenseButton = new JRadioButton("Expense");
        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(incomeButton);
        typeGroup.add(expenseButton);
        typePanel.add(incomeButton);
        typePanel.add(expenseButton);
        gbc.gridx = 1;
        formPanel.add(typePanel, gbc);

        // Row 1: amount
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Amount:"), gbc);
        amountField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);

        // Row 2: category
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Category:"), gbc);
        categoryBox = new JComboBox<>(new String[] {
            "-- Select Category --", "Food", "Bills", "Rent", "Transport", "Salary", "Other"
        });
        gbc.gridx = 1;
        formPanel.add(categoryBox, gbc);

        // Row 3: date (pre-filled with today to help the user)
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Date (yyyy-mm-dd):"), gbc);
        dateField = new JTextField(LocalDate.now().toString(), 20);
        gbc.gridx = 1;
        formPanel.add(dateField, gbc);

        // Row 4: buttons
        JPanel buttonPanel = new JPanel();
        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");
        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        submitButton.addActionListener(e -> onSubmit());
        backButton.addActionListener(e -> goBack());

        return formPanel;
    }

    // ---------------------------------------------------------------
    // SUBMIT: check the input, show an error or accept the data
    // ---------------------------------------------------------------
    private void onSubmit() {
        String error = validateInput(); // null means everything is valid

        if (error != null) {
            JOptionPane.showMessageDialog(this, error,
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Valid data. In Step 3 this is where the controller will be called.
        String type = incomeButton.isSelected() ? "Income" : "Expense";
        BigDecimal amount = new BigDecimal(amountField.getText().trim());
        String category = (String) categoryBox.getSelectedItem();
        LocalDate date = LocalDate.parse(dateField.getText().trim());

        JOptionPane.showMessageDialog(this,
            "Transaction accepted:\n" + type + " | " + amount + " | "
            + category + " | " + date);
    }

    // Returns an error message, or null if the input is valid.
    // Each check matches an alternative flow of UC-2 in the SRS.
    private String validateInput() {

        // A4: transaction type must be chosen
        if (!incomeButton.isSelected() && !expenseButton.isSelected()) {
            return "Please select the transaction type (Income or Expense).";
        }

        // A1: amount must be a valid number greater than zero
        String amountText = amountField.getText().trim();
        if (amountText.isEmpty()) {
            return "Please enter the amount.";
        }
        try {
            BigDecimal amount = new BigDecimal(amountText);
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                return "Amount must be greater than zero.";
            }
            if (amount.scale() > 2) {
                return "Amount can have at most 2 digits after the decimal point.";
            }
        } catch (NumberFormatException ex) {
            return "Invalid amount. Please enter numbers only (e.g. 1500 or 250.50).";
        }

        // A2: a category must be selected (index 0 is the placeholder)
        if (categoryBox.getSelectedIndex() == 0) {
            return "Please select a category.";
        }

        // A3: date must be present and in yyyy-mm-dd format
        String dateText = dateField.getText().trim();
        if (dateText.isEmpty()) {
            return "Please enter the date.";
        }
        try {
            LocalDate date = LocalDate.parse(dateText);
            if (date.isAfter(LocalDate.now())) {
                return "Date cannot be in the future.";
            }
        } catch (DateTimeParseException ex) {
            return "Invalid date. Please use the format yyyy-mm-dd (e.g. 2026-11-24).";
        }

        return null; // all checks passed
    }

    // Resets every field
    private void clearForm() {
        incomeButton.setSelected(false);
        expenseButton.setSelected(false);
        amountField.setText("");
        categoryBox.setSelectedIndex(0);
        dateField.setText(LocalDate.now().toString());
    }

    // LINKAGE: closes this screen and opens the screen shown after login
    private void goBack() {
        new Login();
        dispose();
    }
}
