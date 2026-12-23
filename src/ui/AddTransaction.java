package ui;

import controller.CategoryController;
import controller.TransactionController;
import model.Category;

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

        setTitle("Finance Tracking System - Add Transaction");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UITheme.BG);

        setJMenuBar(createMenuBar()); // Menu bar at the top
        add(UITheme.createHeader("Add Transaction", "Record a new income or expense entry"), BorderLayout.NORTH);
        add(UITheme.wrapInPage(createFormPanel()), BorderLayout.CENTER);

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
        JPanel formPanel = UITheme.createCardPanel();
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: transaction type
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(UITheme.styledLabel("Transaction Type:"), gbc);

        JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        typePanel.setBackground(Color.WHITE);
        incomeButton = new JRadioButton("Income");
        expenseButton = new JRadioButton("Expense");
        incomeButton.setBackground(Color.WHITE);
        expenseButton.setBackground(Color.WHITE);
        incomeButton.setFont(UITheme.INPUT_FONT);
        expenseButton.setFont(UITheme.INPUT_FONT);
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
        formPanel.add(UITheme.styledLabel("Amount:"), gbc);
        amountField = new JTextField(20);
        UITheme.styleInput(amountField);
        gbc.gridx = 1;
        formPanel.add(amountField, gbc);

        // Row 2: category + quick Add Category button
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(UITheme.styledLabel("Category:"), gbc);
        JPanel categoryPanel = new JPanel(new BorderLayout(8, 0));
        categoryPanel.setBackground(Color.WHITE);
        categoryBox = new JComboBox<>();
        UITheme.styleInput(categoryBox);
        loadCategories(null);
        JButton addCategoryBtn = new JButton("+ Add Category");
        UITheme.styleSecondaryButton(addCategoryBtn);
        addCategoryBtn.addActionListener(e -> {
            AddCategory ac = new AddCategory();
            ac.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent we) {
                    String selectedType = incomeButton.isSelected() ? "Income"
                            : (expenseButton.isSelected() ? "Expense" : null);
                    loadCategories(selectedType);
                }
            });
        });
        categoryPanel.add(categoryBox, BorderLayout.CENTER);
        categoryPanel.add(addCategoryBtn, BorderLayout.EAST);
        gbc.gridx = 1;
        formPanel.add(categoryPanel, gbc);

        // Row 3: date 
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(UITheme.styledLabel("Date (yyyy-mm-dd):"), gbc);
        dateField = new JTextField(LocalDate.now().toString(), 20);
        UITheme.styleInput(dateField);
        gbc.gridx = 1;
        formPanel.add(dateField, gbc);

        // Row 4: description (optional)
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(UITheme.styledLabel("Description (optional):"), gbc);
        descriptionField = new JTextField(20);
        UITheme.styleInput(descriptionField);
        gbc.gridx = 1;
        formPanel.add(descriptionField, gbc);

        // Row 5: buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        buttonPanel.setBackground(Color.WHITE);
        JButton submitButton = new JButton("Submit");
        JButton manageButton = new JButton("Edit / Delete Transactions");
        JButton backButton = new JButton("Back");
        UITheme.stylePrimaryButton(submitButton);
        UITheme.styleSecondaryButton(manageButton);
        UITheme.styleSecondaryButton(backButton);
        buttonPanel.add(submitButton);
        buttonPanel.add(manageButton);
        buttonPanel.add(backButton);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        submitButton.addActionListener(e -> onSubmit());
        manageButton.addActionListener(e -> new ManageTransactions());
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

    // LINKAGE: closes this screen and returns to the previous screen
    private void goBack() {
        dispose();
    }
}
