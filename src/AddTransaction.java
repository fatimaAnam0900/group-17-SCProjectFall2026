import javax.swing.*; // GUI components
import java.awt.*;   // Layouts and spacing
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;


public class AddTransaction extends JFrame {


    private JRadioButton incomeButton;
    private JRadioButton expenseButton;
    private JTextField amountField;
    private JComboBox<String> categoryBox;
    private JTextField dateField;
    private JTextField descriptionField;
    private ButtonGroup typeGroup;

    
    private final TransactionController controller = new TransactionController();
    private final CategoryController categoryController = new CategoryController();
    private List<Category> shownCategories = new ArrayList<>();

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

    // FORM
    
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
        typeGroup = new ButtonGroup();
        typeGroup.add(incomeButton);
        typeGroup.add(expenseButton);
        typePanel.add(incomeButton);
        typePanel.add(expenseButton);

        // The drop-down shows only the categories of the chosen type (from the database)
        incomeButton.addActionListener(e -> loadCategories("Income"));
        expenseButton.addActionListener(e -> loadCategories("Expense"));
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
        categoryBox = new JComboBox<>();
        loadCategories(null); 
        gbc.gridx = 1;
        formPanel.add(categoryBox, gbc);

        // Row 3: date 
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Date (yyyy-mm-dd):"), gbc);
        dateField = new JTextField(LocalDate.now().toString(), 20);
        gbc.gridx = 1;
        formPanel.add(dateField, gbc);

        // Row 4: description (optional)
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Description (optional):"), gbc);
        descriptionField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(descriptionField, gbc);

        // Row 5: buttons
        JPanel buttonPanel = new JPanel();
        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");
        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);
        gbc.gridx = 1; gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        submitButton.addActionListener(e -> onSubmit());
        backButton.addActionListener(e -> goBack());

        return formPanel;
    }

    
    // SUBMIT: check the input, show an error or accept the data
    private void onSubmit() {
        String error = validateInput(); // null means everything is valid

        if (error != null) {
            JOptionPane.showMessageDialog(this, error,
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Valid data: send it to the controller, which saves it in the database
        String type = incomeButton.isSelected() ? "Income" : "Expense";
        BigDecimal amount = new BigDecimal(amountField.getText().trim());
        Category category = shownCategories.get(categoryBox.getSelectedIndex() - 1);
        LocalDate date = LocalDate.parse(dateField.getText().trim());
        String description = descriptionField.getText().trim();
        if (description.isEmpty()) {
            description = null;
        }

        String controllerError = controller.addTransaction(
            type, amount, category.getCategoryId(), date, description);

        if (controllerError != null) {
            JOptionPane.showMessageDialog(this, controllerError,
                "Transaction Rejected", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
            "Transaction saved to the database:\n" + type + " | " + amount + " | "
            + category.getName() + " | " + date);
        clearForm();
    }

    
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
        if (categoryBox.getSelectedIndex() <= 0) {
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

        // Description is optional, but must fit the database column (255)
        if (descriptionField.getText().trim().length() > 255) {
            return "Description cannot be longer than 255 characters.";
        }

        return null; // all checks passed
    }

    
    private void loadCategories(String type) {
        categoryBox.removeAllItems();
        categoryBox.addItem("-- Select Category --");
        shownCategories = new ArrayList<>();
        if (type != null) {
            shownCategories = categoryController.getCategories(type);
            for (Category c : shownCategories) {
                categoryBox.addItem(c.getName());
            }
        }
        categoryBox.setSelectedIndex(0);
    }

    // Resets every field
    private void clearForm() {
        typeGroup.clearSelection();
        amountField.setText("");
        descriptionField.setText("");
        dateField.setText(LocalDate.now().toString());
        loadCategories(null);
    }

    // LINKAGE: closes this screen and opens the screen shown after login
    private void goBack() {
        new Login();
        dispose();
    }
}
