package ui;

import controller.AuthController;
import controller.LoginController;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    private final LoginController controller = new LoginController();

    public Login() {

        setTitle("Finance Tracking System - Login");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(241, 244, 249));

        JPanel brandPanel = createBrandPanel();
        brandPanel.setPreferredSize(new Dimension(400, 750));

        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(new Color(241, 244, 249));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createEmptyBorder(45, 50, 45, 50)
        );
        card.setPreferredSize(new Dimension(520, 530));

        JLabel title = new JLabel("Welcome Back!");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(24, 49, 83));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "Login to access your finance dashboard."
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(12));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(45));

        card.add(createLabel("Email Address"));
        card.add(Box.createVerticalStrut(8));

        emailField = new JTextField();
        styleField(emailField);
        card.add(emailField);

        card.add(Box.createVerticalStrut(25));

        card.add(createLabel("Password"));
        card.add(Box.createVerticalStrut(8));

        passwordField = new JPasswordField();
        styleField(passwordField);
        card.add(passwordField);

        card.add(Box.createVerticalStrut(35));

        JButton loginButton = createButton("Login");
        loginButton.addActionListener(e -> loginUser());
        card.add(loginButton);

        card.add(Box.createVerticalStrut(25));

        JLabel signupText = new JLabel(
            "Don't have an account? Create Account"
        );

        signupText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        signupText.setForeground(new Color(36, 99, 166));
        signupText.setCursor(new Cursor(Cursor.HAND_CURSOR));
        signupText.setAlignmentX(Component.CENTER_ALIGNMENT);

        signupText.addMouseListener(
            new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    new Signup();
                    dispose();
                }
            }
        );

        card.add(signupText);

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
        field.setMaximumSize(new Dimension(420, 48));
        field.setPreferredSize(new Dimension(420, 48));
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

    private void loginUser() {

        String email = emailField.getText().trim();

        String password =
            new String(passwordField.getPassword());//email pass to controller

        String result = controller.login(email, password);

        if (!result.equals(AuthController.LOGGED_IN)) {

            JOptionPane.showMessageDialog(
                this,
                result,
                "Login Error",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        new Dashboard();
        dispose();
    }
}