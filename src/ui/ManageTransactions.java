package ui;

import controller.TransactionController;
import model.Transaction;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ManageTransactions extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private final TransactionController controller = new TransactionController();

    public ManageTransactions() {
        setTitle("Manage Transactions");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(new Color(241, 244, 249));
        main.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JLabel heading = new JLabel("Manage Transactions");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(new Color(24, 49, 83));

        JLabel subtitle = new JLabel("View, edit and delete your transactions");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JPanel top = new JPanel(new GridLayout(2, 1, 5, 5));
        top.setOpaque(false);
        top.add(heading);
        top.add(subtitle);

        String[] columns = {
            "ID", "Date", "Description", "Category", "Type", "Amount"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(42);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );
        table.getTableHeader().setBackground(new Color(24, 49, 83));
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton backButton = new JButton("Back to Dashboard");

        styleButton(editButton, new Color(36, 99, 166));
        styleButton(deleteButton, new Color(190, 55, 55));
        styleButton(backButton, new Color(24, 49, 83));

        editButton.addActionListener(e -> editTransaction());
        deleteButton.addActionListener(e -> deleteTransaction());
        backButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        buttons.setOpaque(false);
        buttons.add(backButton);
        buttons.add(editButton);
        buttons.add(deleteButton);

        main.add(top, BorderLayout.NORTH);
        main.add(scroll, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);

        add(main);
        refresh();
        setVisible(true);
    }

    public void refresh() {
        model.setRowCount(0);

        try {
        for (Transaction t : controller.getTransactions()) {
            model.addRow(new Object[]{
                t.getTransactionId(),
                t.getDate().toString(),
                t.getDescription() != null ? t.getDescription() : "",
                t.getCategory(),
                t.getType(),
                "Rs. " + t.getAmount().toPlainString()
            });
        }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editTransaction() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a transaction to edit."
            );
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        new EditTransaction(this, id);
    }

    private void deleteTransaction() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a transaction to delete."
            );
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        new DeleteTransaction(this, id);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(175, 42));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}