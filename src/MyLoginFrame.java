import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MyLoginFrame extends JFrame {

    public MyLoginFrame() {
        // Frame settings
        setTitle("Styled Login Page");
        setSize(400, 300);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();

        // Create menus
        JMenu menu = new JMenu("File");
        JMenuItem item1 = new JMenuItem("Item 1");
        JMenuItem item2 = new JMenuItem("Item 2");
        JMenuItem item3 = new JMenuItem("Item 3");
        menu.add(item1);
        menu.add(item2);
        menu.add(item3);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Main panel with custom background
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Draw background color
                g.setColor(new Color(70, 130, 180)); // Steel Blue
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(null);
        add(panel);

        // Title label
        JLabel titleLabel = new JLabel("Welcome, Please Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(80, 20, 250, 30);
        panel.add(titleLabel);

        // Username label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(50, 70, 80, 25);
        panel.add(userLabel);

        // Username text field
        JTextField userText = new JTextField();
        userText.setBounds(150, 70, 180, 25);
        panel.add(userText);

        // Password label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(50, 110, 80, 25);
        panel.add(passLabel);

        // Password field
        JPasswordField passText = new JPasswordField();
        passText.setBounds(150, 110, 180, 25);
        panel.add(passText);

        // Login button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBackground(new Color(255, 255, 255));
        loginButton.setForeground(new Color(70, 130, 180));
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBounds(150, 160, 100, 30);
        panel.add(loginButton);

        // Action for login button
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userText.getText();
                String password = new String(passText.getPassword());

                // Debug output
                System.out.println("Username entered: " + username);
                System.out.println("Password entered: " + password);

                if (username.equals("admin") && password.equals("admin")) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Credentials");
                }
            }
        });

        // Make the frame visible
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyLoginFrame());
    }
}