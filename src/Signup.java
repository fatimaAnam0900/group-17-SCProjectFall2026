
import javax.swing.*; // Provides GUI components like buttons, labels, and text fields
import java.awt.*;   // Provides layouts, spacing, and positioning tools

// Signup class creates the Signup window
public class Signup extends JFrame {

    // Constructor runs when a Signup object is created
    public Signup() {

        setTitle("Signup Screen"); // Sets the window title
        setSize(1000, 700); // Sets the window width and height
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Closes the application when this window closes
        setLocationRelativeTo(null); // Centers the window on the screen
        setLayout(new BorderLayout()); // Divides the window into regions

        // Creates a panel to hold all signup form components
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout()); // Arranges components in rows and columns

        // Controls the position and spacing of components in the form
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); // Adds 10 pixels of space around components
        gbc.fill = GridBagConstraints.HORIZONTAL; // Allows components to expand horizontally

        // Name label
        JLabel nameLabel = new JLabel("Name:");
        gbc.gridx = 0; // Places the label in column 0
        gbc.gridy = 0; // Places the label in row 0
        formPanel.add(nameLabel, gbc); // Adds the label to the form

        // Text field where the user enters their name
        JTextField nameField = new JTextField(20);
        gbc.gridx = 1; // Places the text field in column 1
        formPanel.add(nameField, gbc);

        // Father Name label
        JLabel fatherNameLabel = new JLabel("Father Name:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(fatherNameLabel, gbc);

        // Text field for father's name
        JTextField fatherNameField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(fatherNameField, gbc);

        // Email label
        JLabel emailLabel = new JLabel("Email:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(emailLabel, gbc);

        // Text field for email
        JTextField emailField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);

        // Phone number label
        JLabel phoneLabel = new JLabel("Phone Number:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(phoneLabel, gbc);

        // Text field for phone number
        JTextField phoneField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);

        // Address label
        JLabel addressLabel = new JLabel("Address:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(addressLabel, gbc);

        // Creates a larger text area for entering an address
        JTextArea addressField = new JTextArea(4, 20);
        addressField.setLineWrap(true); // Moves text to the next line automatically
        addressField.setWrapStyleWord(true); // Wraps text at word boundaries

        // Adds scrollbars if the address text area needs them
        JScrollPane scrollPane = new JScrollPane(addressField);
        gbc.gridx = 1;
        formPanel.add(scrollPane, gbc);

        // Gender label
        JLabel genderLabel = new JLabel("Gender:");
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(genderLabel, gbc);

        // Panel to hold the gender radio buttons
        JPanel genderPanel = new JPanel();

        // Creates two radio buttons
        JRadioButton maleButton = new JRadioButton("Male");
        JRadioButton femaleButton = new JRadioButton("Female");

        // Groups the radio buttons so only one can be selected
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);

        // Adds the radio buttons to their panel
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);

        gbc.gridx = 1;
        formPanel.add(genderPanel, gbc);

        // Creates the Submit button
        JButton submitButton = new JButton("Submit");
        gbc.gridx = 1; // Places the button in column 1
        gbc.gridy = 6; // Places the button in row 6
        gbc.anchor = GridBagConstraints.CENTER; // Aligns the component toward the center

        formPanel.add(submitButton, gbc); // Adds the button to the form

        // Runs when the Submit button is clicked
        submitButton.addActionListener(e -> {

            // Checks whether the name field is empty
            if (nameField.getText().trim().isEmpty()) {

                // Shows a warning if the user has not entered a name
                JOptionPane.showMessageDialog(
                    this, "Please enter your name"
                );

            } else {

                // Shows a confirmation message containing the entered name
                JOptionPane.showMessageDialog(
                    this, "Signup submitted for " + nameField.getText()
                );

                // LINKAGE (auto login): after signup, go straight to the main screen
                new Login(); // Opens the main screen shown after login
                dispose();   // Closes the Signup window
            }
        });

        // Adds the complete signup form to the center of the window
        add(formPanel, BorderLayout.CENTER);

        setVisible(true); // Displays the Signup window
    }
}