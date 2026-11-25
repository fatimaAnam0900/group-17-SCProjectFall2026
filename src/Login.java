
import javax.swing.*; // Provides GUI components like JFrame, JLabel, and menus
import java.awt.*;   // Provides layouts, fonts, and dimensions

// Login class creates the Login Screen window
public class Login extends JFrame {

    // Constructor runs when a Login object is created
    public Login() {

        setTitle("Login Screen"); // Sets the window title
        setSize(1000, 700); // Sets the window width and height
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Closes the application when this window closes
        setLocationRelativeTo(null); // Centers the window on the screen
        setLayout(new BorderLayout()); // Arranges components in different regions

        // Creates a label to display the success message
        JLabel successMessage = new JLabel(
            "You are successfully logged in to the Application",
            SwingConstants.CENTER // Aligns the text in the center
        );

        successMessage.setFont(
            new Font("Arial", Font.BOLD, 20) // Sets font, bold style, and size
        );

        add(successMessage, BorderLayout.CENTER); // Places the message in the center

        // Creates the menu bar at the top of the window
        JMenuBar menuBar = new JMenuBar();

        // Creates the File menu
        JMenu fileMenu = new JMenu("File");

        // Creates options inside the File menu
        JMenuItem newOption = new JMenuItem("Add Transaction");
        JMenuItem categoryOption = new JMenuItem("Add Category");
        JMenuItem savingsOption = new JMenuItem("Add Savings Goal");
        JMenuItem openOption = new JMenuItem("Open");
        JMenuItem exitOption = new JMenuItem("Exit");

        fileMenu.add(newOption); // Adds New to the File menu
        fileMenu.add(categoryOption); // Adds Add Category to the File menu
        fileMenu.add(savingsOption); // Adds Add Savings Goal to the File menu
        fileMenu.add(openOption); // Adds Open to the File menu
        fileMenu.addSeparator(); // Adds a separating line
        fileMenu.add(exitOption); // Adds Exit to the File menu

        // Creates the Edit menu
        JMenu editMenu = new JMenu("Edit");

        // Creates options inside the Edit menu
        JMenuItem cutOption = new JMenuItem("Cut");
        JMenuItem copyOption = new JMenuItem("Copy");
        JMenuItem pasteOption = new JMenuItem("Paste");

        editMenu.add(cutOption); // Adds Cut to the Edit menu
        editMenu.add(copyOption); // Adds Copy to the Edit menu
        editMenu.add(pasteOption); // Adds Paste to the Edit menu

        // Creates the Help menu
        JMenu helpMenu = new JMenu("Help");

        // Creates the About option inside the Help menu
        JMenuItem aboutOption = new JMenuItem("About");
        helpMenu.add(aboutOption); // Adds About to the Help menu

        // Adds all menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar); // Displays the menu bar at the top of the window

        // Opens the Add Transaction screen when Add Transaction is clicked
        newOption.addActionListener(e -> {
            new AddTransaction();
            dispose();
        });

        // Opens the Add Category screen when Add Category is clicked
        categoryOption.addActionListener(e -> {
            new AddCategory();
            dispose();
        });

        // Opens the Add Savings Goal screen when Add Savings Goal is clicked
        savingsOption.addActionListener(e -> {
            new AddSavings();
            dispose();
        });

        // Displays a message when Open is clicked
        openOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Open selected")
        );

        // Exits the entire Java application when Exit is clicked
        exitOption.addActionListener(e -> System.exit(0));

        // Displays a message when Cut is clicked
        cutOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Cut selected")
        );

        // Displays a message when Copy is clicked
        copyOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Copy selected")
        );

        // Displays a message when Paste is clicked
        pasteOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Paste selected")
        );

        // Displays information about the application
        aboutOption.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Welcome Application")
        );

        setVisible(true); // Makes the Login window visible
    }
}