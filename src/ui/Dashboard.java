package ui;

import controller.AuthController;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Finance Tracking System - Dashboard");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(241, 244, 249));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(24, 49, 83));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel heading = new JLabel("Finance Tracking System");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 23));
        heading.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(new Color(24, 49, 83));
        logoutButton.setFocusPainted(false);

        logoutButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                new AuthController().logout();
                new Login();
                dispose();
            }
        });

        header.add(heading, BorderLayout.WEST);
        header.add(logoutButton, BorderLayout.EAST);

        JPanel content = new JPanel(new GridLayout(2, 3, 20, 20));
        content.setBackground(new Color(241, 244, 249));
        content.setBorder(BorderFactory.createEmptyBorder(50, 60, 50, 60));

        String[] modules = {
                "Add Transaction",
                "Transaction History",
                "Add Category",
                "Financial Reports",
                "View Graph",
                "Add Savings"
        };

        for (String module : modules) {
            JButton button = new JButton(module);
            button.setFont(new Font("Segoe UI", Font.BOLD, 17));
            button.setForeground(new Color(24, 49, 83));
            button.setBackground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createLineBorder(
                    new Color(210, 218, 230), 1));

            button.addActionListener(e -> {
                if (module.equals("Add Transaction")) {
                    new AddTransaction();
                } else if (module.equals("Transaction History")) {
                    new ManageTransactions();
                } else if (module.equals("Add Category")) {
                    new AddCategory();
                } else if (module.equals("Financial Reports")) {
                    new ViewReports();
                } else if (module.equals("View Graph")) {
                    new ViewGraph();
                } else if (module.equals("Add Savings")) {
                    new AddSavings();
                }
            });

            content.add(button);
        }

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }
}