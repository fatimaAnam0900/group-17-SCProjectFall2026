import javax.swing.*; // GUI components
import java.awt.*;   // Layouts and spacing

// AddCategory creates the Add Category window (UC-4)
// Fields come from the Category class: name and type (Income / Expense).
// Step 1: input checks, menu and linkage. Controller and database come later.
public class AddCategory extends JFrame {

    private JTextField nameField;
    private JRadioButton incomeButton;
    private JRadioButton expenseButton;

    // The controller that receives the data from this screen
    private final CategoryController controller = new CategoryController();

    public AddCategory() {

        setTitle("Add Category Screen");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setJMenuBar(createMenuBar());
        add(createFormPanel(), BorderLayout.CENTER);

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
                "Finance Tracking System - Add Category (UC-4)"));

        return menuBar;
    }

    // FORM
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Row 0: category name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Category Name:"), gbc);
        nameField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        // Row 1: category type
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Category Type:"), gbc);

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

        // Row 2: buttons
        JPanel buttonPanel = new JPanel();
        JButton submitButton = new JButton("Submit");
        JButton backButton = new JButton("Back");
        buttonPanel.add(submitButton);
        buttonPanel.add(backButton);
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonPanel, gbc);

        submitButton.addActionListener(e -> onSubmit());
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

        String name = nameField.getText().trim();
        String type = incomeButton.isSelected() ? "Income" : "Expense";

        // Valid data: send it to the controller
        String controllerError = controller.addCategory(name, type);

        if (controllerError != null) {
            JOptionPane.showMessageDialog(this, controllerError,
                "Category Rejected", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
            "Category accepted by controller:\n" + controller.getLast());
        clearForm();
    }

    // Returns an error message, or null if the input is valid
    private String validateInput() {

        // Name must not be empty
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            return "Please enter the category name.";
        }

        // Name length limit (will match the database column size)
        if (name.length() > 50) {
            return "Category name cannot be longer than 50 characters.";
        }

        // Only letters, digits and spaces are allowed
        if (!name.matches("[A-Za-z0-9 ]+")) {
            return "Category name can contain only letters, digits and spaces.";
        }

        // Type must be chosen
        if (!incomeButton.isSelected() && !expenseButton.isSelected()) {
            return "Please select the category type (Income or Expense).";
        }

        return null; // all checks passed
    }

    private void clearForm() {
        nameField.setText("");
        incomeButton.setSelected(false);
        expenseButton.setSelected(false);
    }

    // LINKAGE: closes this screen and opens the screen shown after login
    private void goBack() {
        new Login();
        dispose();
    }
}
