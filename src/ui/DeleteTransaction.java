package ui;

import controller.TransactionController;

import javax.swing.*;
import java.awt.*;

public class DeleteTransaction extends JDialog {

    private final TransactionController controller = new TransactionController();

    public DeleteTransaction(ManageTransactions parent, int id) {
        super(parent, "Delete Transaction", true);

        setSize(430, 230);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(Color.WHITE);
        main.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel heading = new JLabel("Confirm Deletion");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(new Color(24, 49, 83));

        JLabel message = new JLabel(
            "<html>Are you sure you want to delete this transaction?<br>"
            + "This action cannot be undone.</html>"
        );
        message.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JButton yesButton = new JButton("Yes, Delete");
        JButton noButton = new JButton("Cancel");

        styleButton(yesButton, new Color(190, 55, 55));
        styleButton(noButton, new Color(24, 49, 83));

        yesButton.addActionListener(e -> {
            String result = controller.deleteTransaction(id);

            JOptionPane.showMessageDialog(parent, result);

            parent.refresh();
            dispose();
        });

        noButton.addActionListener(e -> dispose());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setBackground(Color.WHITE);
        buttons.add(noButton);
        buttons.add(yesButton);

        main.add(heading, BorderLayout.NORTH);
        main.add(message, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(125, 38));
    }
}