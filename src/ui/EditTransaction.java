package ui;

import controller.CategoryController;
import controller.TransactionController;
import model.Category;
import model.Transaction;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class EditTransaction extends JFrame {

    private JTextField dateField;
    private JTextField descriptionField;
    private JComboBox<String> categoryBox;
    private JTextField amountField;
    private JComboBox<String> typeBox;

    private final ManageTransactions parent;
    private final int id;
    private final TransactionController controller = new TransactionController();
    private final CategoryController categoryController = new CategoryController();
    private List<Category> shownCategories = new ArrayList<>();

    public EditTransaction(ManageTransactions parent, int id) {
        this.parent = parent;
        this.id = id;

        Transaction t = controller.getById(id);

        if (t == null) {
            JOptionPane.showMessageDialog(
                parent, "This transaction no longer exists."
            );
            parent.refresh();
            return;
        }

        setTitle("Edit Transaction");
        setSize(650, 700);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(241, 244, 249));
        main.setBorder(BorderFactory.createEmptyBorder(25, 50, 30, 50));

        JLabel heading = new JLabel("Edit Transaction");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 27));
        heading.setForeground(new Color(24, 49, 83));

        JPanel form = new JPanel(new GridLayout(5, 1, 15, 15));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        dateField = new JTextField(t.getDate().toString());
        descriptionField = new JTextField(t.getDescription() != null ? t.getDescription() : "");
        typeBox = new JComboBox<>(new String[]{"Income", "Expense"});
        typeBox.setSelectedItem(t.getType());
        categoryBox = new JComboBox<>();
        amountField = new JTextField(t.getAmount().toPlainString());

        loadCategories(t.getType(), t.getCategoryId());
        typeBox.addActionListener(e -> loadCategories((String) typeBox.getSelectedItem(), -1));

        addField(form, "Transaction Date (yyyy-MM-dd)", dateField);
        addField(form, "Description", descriptionField);
        addField(form, "Transaction Type", typeBox);
        addField(form, "Category", categoryBox);
        addField(form, "Amount", amountField);

        JButton updateButton = new JButton("Update Transaction");
        JButton cancelButton = new JButton("Cancel");

        styleButton(updateButton, new Color(36, 99, 166));
        styleButton(cancelButton, new Color(24, 49, 83));

        updateButton.addActionListener(e -> updateTransaction());
        cancelButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttons.setOpaque(false);
        buttons.add(updateButton);
        buttons.add(cancelButton);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(buttons, BorderLayout.CENTER);

        main.add(heading, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    private void loadCategories(String type, int selectedCategoryId) {
        categoryBox.removeAllItems();
        shownCategories = categoryController.getCategories(type);
        int selectedIndex = 0;
        for (int i = 0; i < shownCategories.size(); i++) {
            Category c = shownCategories.get(i);
            categoryBox.addItem(c.getName());
            if (c.getCategoryId() == selectedCategoryId) {
                selectedIndex = i;
            }
        }
        if (!shownCategories.isEmpty()) {
            categoryBox.setSelectedIndex(selectedIndex);
        }
    }

    private void addField(JPanel panel, String label, JComponent field) {
        JPanel container = new JPanel(new BorderLayout(5, 5));
        container.setBackground(Color.WHITE);

        JLabel title = new JLabel(label);
        title.setFont(new Font("Segoe UI", Font.BOLD, 14));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(300, 40));

        container.add(title, BorderLayout.NORTH);
        container.add(field, BorderLayout.CENTER);

        panel.add(container);
    }

    private void updateTransaction() {
        LocalDate date;
        try {
            date = LocalDate.parse(dateField.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid date in yyyy-MM-dd format.");
            return;
        }

        BigDecimal amount;
        try {
            amount = new BigDecimal(amountField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Amount must be a valid number.");
            return;
        }

        if (categoryBox.getSelectedIndex() < 0 || shownCategories.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a category (or add one first).");
            return;
        }

        Category selectedCategory = shownCategories.get(categoryBox.getSelectedIndex());
        String desc = descriptionField.getText().trim();
        if (desc.isEmpty()) {
            desc = null;
        }

        String result = controller.updateTransaction(
            id,
            (String) typeBox.getSelectedItem(),
            amount,
            selectedCategory.getCategoryId(),
            date,
            desc
        );

        JOptionPane.showMessageDialog(this, result);

        if (result.equals(TransactionController.UPDATED)) {
            parent.refresh();
            dispose();
        }
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(180, 42));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
