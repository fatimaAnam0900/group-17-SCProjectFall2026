
package ui;

import javax.swing.*; // Used to create GUI components like buttons and labels
import java.awt.*;   // Used for layouts, fonts, and dimensions

// MainFrame is the main window of our application
public class MainFrame extends JFrame {

    // Constructor: runs automatically when a MainFrame object is created
    public MainFrame() {

        setTitle("Welcome Screen"); // Sets the window title
        setSize(1000, 700); // Sets the window width and height
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Closes the program when the window closes
        setLocationRelativeTo(null); // Places the window in the center of the screen
        setLayout(new BorderLayout()); // Divides the window into five regions

        // Top panel for displaying the welcome message
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout()); // Sets the layout of the top panel
        topPanel.setPreferredSize(new Dimension(0, 350)); // Sets the preferred height to 350 pixels

        // Creates a label to display the welcome message in the center
        JLabel titleLabel = new JLabel(
            "Welcome to the Finance Tracking System",
            SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 22)); // Sets the font style and size
        topPanel.add(titleLabel, BorderLayout.CENTER); // Adds the label to the center of the top panel

        add(topPanel, BorderLayout.NORTH); // Places the top panel at the top of the window

        // Panel to hold the Login and Signup buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout()); // Arranges buttons in a row

        // Creates the Login button
        JButton loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(100, 30)); // Sets button width and height
        buttonPanel.add(loginButton); // Adds the Login button to the panel

        // Runs when the Login button is clicked
        loginButton.addActionListener(e -> {
            new Login(); // Opens the Login window
            dispose();   // Closes the current welcome window
        });

        // Creates the Signup button
        JButton signupButton = new JButton("Signup");
        signupButton.setPreferredSize(new Dimension(100, 30)); // Sets button width and height
        buttonPanel.add(signupButton); // Adds the Signup button to the panel

        // Runs when the Signup button is clicked
        signupButton.addActionListener(e -> {
            new Signup(); // Opens the Signup window
            dispose();    // Closes the current welcome window
        });

        add(buttonPanel, BorderLayout.CENTER); // Places the button panel in the center of the window

        setVisible(true); // Makes the window visible on the screen
    }
}
