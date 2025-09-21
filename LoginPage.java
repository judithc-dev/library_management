import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage {

    public LoginPage() {
        // Create the main frame
        JFrame frame = new JFrame("Login Page");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300); // Set the size of the frame
        frame.setLocationRelativeTo(null); // Center the frame on the screen

        // Set a background color for the main frame
        frame.getContentPane().setBackground(new Color(240, 240, 240));

        // Create a panel to hold buttons with padding
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout()); // Use GridBagLayout for better control over positioning
        panel.setBackground(new Color(240, 240, 240)); // Match the background color

        // Create the "User Login" button
        JButton userLoginButton = createStyledButton("User Login");
        panel.add(userLoginButton); // Add button to panel

        // Create the "Admin Login" button
        JButton adminLoginButton = createStyledButton("Admin Login");
        panel.add(adminLoginButton); // Add button to panel

        // Add action listeners for buttons
        userLoginButton.addActionListener(e -> openUserLoginPage());
        adminLoginButton.addActionListener(e -> openAdminLoginPage());

        // Add panel to the frame
        frame.add(panel);
        frame.setVisible(true); // Make the frame visible
    }

    // Method to create styled buttons
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 50)); // Set preferred size for button
        button.setFont(new Font("Arial", Font.BOLD, 16)); // Set font for button
        button.setBackground(new Color(100, 150, 250)); // Button color
        button.setForeground(Color.WHITE); // Text color
        button.setFocusPainted(false); // Remove focus border
        button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2)); // Border
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Change cursor on hover
        return button;
    }

    // Method to open the user login page
    private void openUserLoginPage() {
        JFrame userFrame = new JFrame("User Login");
        userFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        userFrame.setSize(350, 200); // Set size of user login frame (width, height)
        userFrame.setLocationRelativeTo(null); // Center the frame
        userFrame.getContentPane().setBackground(new Color(240, 240, 240)); // Set background color

        // Create a panel for the user login form
        JPanel userPanel = new JPanel(new GridLayout(4, 2, 10, 10)); // Use GridLayout with gaps
        userPanel.setBackground(new Color(240, 240, 240)); // Match background color

        // Create labels and fields for username, user ID, and password
        userPanel.add(new JLabel("Username:"));
        JTextField usernameField = new JTextField();
        userPanel.add(usernameField);

        userPanel.add(new JLabel("User ID:"));
        JTextField userIdField = new JTextField();
        userPanel.add(userIdField);

        userPanel.add(new JLabel("Password:"));
        JPasswordField passwordField = new JPasswordField();
        userPanel.add(passwordField);

        // Create a submit button
        JButton submitButton = createStyledButton("Submit");
        userPanel.add(submitButton);

        // Add action listener for the submit button
        submitButton.addActionListener(e -> {
            String username = usernameField.getText();
            String userId = userIdField.getText();
            String password = new String(passwordField.getPassword());

            // Here you can add logic to verify the user credentials
            // For demonstration, we will just launch the LibraryManagementSystem1
            userFrame.dispose(); // Close the user login window
            SwingUtilities.invokeLater(LibraryManagementSystem1::new); // Launch the user library system
        });

        // Add user panel to the frame
        userFrame.add(userPanel);
        userFrame.setVisible(true); // Make the user login frame visible
    }

    // Method to open the admin login page
    private void openAdminLoginPage() {
        JFrame adminFrame = new JFrame("Admin Login");
        adminFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        adminFrame.setSize(350, 150); // Set size of admin login frame (width, height)
        adminFrame.setLocationRelativeTo(null); // Center the frame
        adminFrame.getContentPane().setBackground(new Color(240, 240, 240)); // Set background color

        // Create a panel for the admin login form
        JPanel adminPanel = new JPanel(new GridLayout(3, 2, 10, 10)); // Use GridLayout with gaps
        adminPanel.setBackground(new Color(240, 240, 240)); // Match background color

        // Create labels and fields for admin ID and password
        adminPanel.add(new JLabel("Admin ID:"));
        JTextField adminIdField = new JTextField();
        adminPanel.add(adminIdField);

        adminPanel.add(new JLabel("Password:"));
        JPasswordField adminPasswordField = new JPasswordField();
        adminPanel.add(adminPasswordField);

        // Create a submit button
        JButton adminSubmitButton = createStyledButton("Submit");
        adminPanel.add(adminSubmitButton);

        // Add action listener for the admin submit button
        adminSubmitButton.addActionListener(e -> {
            String adminId = adminIdField.getText();
            String adminPassword = new String(adminPasswordField.getPassword());

            // Here you can add logic to verify the admin credentials
            // For demonstration, we will just launch the LibraryManagementSystem
            adminFrame.dispose(); // Close the admin login window
            SwingUtilities.invokeLater(LibraryManagementSystem::new); // Launch the admin library system
        });

        // Add admin panel to the frame
        adminFrame.add(adminPanel);
        adminFrame.setVisible(true); // Make the admin login frame visible
    }

    public static void main(String[] args) {
        // Create an instance of the LoginPage class
        SwingUtilities.invokeLater(LoginPage::new);
    }
}