
package ui;

import controller.AuthController;
import controller.SignupController;

import javax.swing.*;
import java.awt.*;

public class Signup extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private final SignupController controller = new SignupController();

    public Signup() {

        setTitle("Finance Tracking System - Create Account");
        setSize(1100, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(241, 244, 249));

        JPanel brandPanel = createBrandPanel();
        brandPanel.setPreferredSize(new Dimension(400, 800));

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(new Color(241, 244, 249));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createEmptyBorder(35, 50, 35, 50)
        );
        card.setPreferredSize(new Dimension(520, 700));

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(new Color(24, 49, 83));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Enter your details to get started."
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(25));

        card.add(createLabel("Full Name"));
        card.add(Box.createVerticalStrut(7));

        nameField = new JTextField();
        styleField(nameField);
        card.add(nameField);

        card.add(Box.createVerticalStrut(15));

        card.add(createLabel("Email Address"));
        card.add(Box.createVerticalStrut(7));

        emailField = new JTextField();
        styleField(emailField);
        card.add(emailField);

        card.add(Box.createVerticalStrut(15));

        card.add(createLabel("Password"));
        card.add(Box.createVerticalStrut(7));

        passwordField = new JPasswordField();
        styleField(passwordField);
        card.add(passwordField);

        card.add(Box.createVerticalStrut(15));

        card.add(createLabel("Confirm Password"));
        card.add(Box.createVerticalStrut(7));

        confirmPasswordField = new JPasswordField();
        styleField(confirmPasswordField);
        card.add(confirmPasswordField);

        card.add(Box.createVerticalStrut(25));

        JButton signupButton = createButton("Create Account");
        signupButton.addActionListener(e -> registerUser());
        card.add(signupButton);

        card.add(Box.createVerticalStrut(20));

        JLabel loginText = new JLabel(
            "Already have an account? Login"
        );

        loginText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loginText.setForeground(new Color(36, 99, 166));
        loginText.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginText.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginText.addMouseListener(
            new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    new Login();
                    dispose();
                }
            }
        );

        card.add(loginText);

        rightPanel.add(card);

        background.add(brandPanel, BorderLayout.WEST);
        background.add(rightPanel, BorderLayout.CENTER);

        add(background);
        setVisible(true);
    }

    private JPanel createBrandPanel() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(24, 49, 83));
        panel.setBorder(
            BorderFactory.createEmptyBorder(100, 40, 80, 30)
        );

        JLabel icon = new JLabel("◆");
        icon.setFont(new Font("Segoe UI", Font.BOLD, 55));
        icon.setForeground(Color.WHITE);
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel(
            "<html>Finance<br>Tracking System</html>"
        );
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
            "<html>Manage your money with<br>confidence.</html>"
        );
        description.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        description.setForeground(new Color(220, 230, 245));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel features = new JLabel(
            "<html>Track Income<br><br>" +
            "Track Expenses<br><br>" +
            "Manage Savings</html>"
        );
        features.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        features.setForeground(Color.WHITE);
        features.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(Box.createVerticalGlue());
        panel.add(icon);
        panel.add(Box.createVerticalStrut(25));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        panel.add(description);
        panel.add(Box.createVerticalStrut(35));
        panel.add(features);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(new Color(45, 55, 72));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private void styleField(JTextField field) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(420, 45));
        field.setPreferredSize(new Dimension(420, 45));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(200, 210, 225)
                ),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
            )
        );
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(36, 99, 166));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setMaximumSize(new Dimension(420, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        return button;
    }

    private void registerUser() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();

        String password =
            new String(passwordField.getPassword());

        String confirmPassword =
            new String(confirmPasswordField.getPassword());

        String result = controller.register(
            name, email, password, confirmPassword
        );

        if (!result.equals(AuthController.REGISTERED)) {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Validation Error",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        JOptionPane.showMessageDialog(this, result);

        new Login();
        dispose();
    }

    // Main method to run Signup window
    public static void main(String[] args) {
        new Signup();
    }
}
