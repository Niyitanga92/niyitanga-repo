import java.awt.*;
import java.awt.event.*;

public class LoginPage extends Frame {

    public LoginPage() {
        setTitle("Login Page");
        setSize(350, 250);
        setLayout(new BorderLayout());

        // Top panel with title and close button
        Panel topPanel = new Panel(new BorderLayout());
        Label titleLabel = new Label("Login page", Label.LEFT);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(titleLabel, BorderLayout.WEST);

        Button closeButton = new Button("X");
        closeButton.setForeground(Color.RED);
        closeButton.setBackground(Color.WHITE);
        closeButton.addActionListener(e -> System.exit(0));
        topPanel.add(closeButton, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Center panel with form fields
        Panel formPanel = new Panel(new GridLayout(2, 2, 10, 10));
        Label userLabel = new Label("USERNAME");
        TextField userField = new TextField(20);
        Label passLabel = new Label("PASSWORD");
        TextField passField = new TextField(20);
        passField.setEchoChar('*');

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        add(formPanel, BorderLayout.CENTER);

        // Bottom panel with Login button
        Panel bottomPanel = new Panel();
        Button loginButton = new Button("LOGIN");
        loginButton.setBackground(Color.LIGHT_GRAY);
        loginButton.setFont(new Font("Arial", Font.BOLD, 12));
        bottomPanel.add(loginButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    public static void main(String[] args) {
        LoginPage frame = new LoginPage();
        frame.setVisible(true);
    }
}