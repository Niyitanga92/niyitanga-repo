import java.awt.*;
import java.awt.event.*;

public class MyAWTApp extends Frame {

    private Panel displayPanel;
    private MenuItem loginItem, studentItem, logoutItem;

    public MyAWTApp() {
        setTitle("AWT Menu Practice");
        setSize(600, 400);
        setLayout(new BorderLayout());

        // Create Menu Bar
        MenuBar menuBar = new MenuBar();

        // Pages Menu
        Menu pagesMenu = new Menu("Pages");
        loginItem = new MenuItem("Login");
        studentItem = new MenuItem("Student");
        logoutItem = new MenuItem("Logout");
        logoutItem.setEnabled(false); // Initially disabled

        pagesMenu.add(loginItem);
        pagesMenu.add(studentItem);
        pagesMenu.add(logoutItem);
        menuBar.add(pagesMenu);

        // Edit Menu
        Menu editMenu = new Menu("Edit");
        menuBar.add(editMenu); // Add items as needed

        // Help Menu
        Menu helpMenu = new Menu("Help");
        menuBar.add(helpMenu); // Add items as needed

        setMenuBar(menuBar);

        // Panel to display pages
        displayPanel = new Panel();
        add(displayPanel, BorderLayout.CENTER);

        // Action listeners for menu items
        loginItem.addActionListener(e -> showLoginPage());
        studentItem.addActionListener(e -> showStudentPage());
        logoutItem.addActionListener(e -> showWelcomePage());

        // Show default page
        showWelcomePage();

        // Window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    private void showWelcomePage() {
        displayPanel.removeAll();
        displayPanel.setLayout(new BorderLayout());
        Label welcomeLabel = new Label("Welcome! Please select a page from the menu.", Label.CENTER);
        displayPanel.add(welcomeLabel, BorderLayout.CENTER);
        displayPanel.revalidate();
        displayPanel.repaint();

        // Disable Logout, enable Login and Student
        logoutItem.setEnabled(false);
        loginItem.setEnabled(true);
        studentItem.setEnabled(true);
    }

    private void showLoginPage() {
        displayPanel.removeAll();
        displayPanel.setLayout(new GridLayout(3, 2, 10, 10));

        Label userLabel = new Label("Username:");
        TextField userField = new TextField();

        Label passLabel = new Label("Password:");
        TextField passField = new TextField();
        passField.setEchoChar('*');

        Button loginButton = new Button("LOGIN");

        displayPanel.add(userLabel);
        displayPanel.add(userField);
        displayPanel.add(passLabel);
        displayPanel.add(passField);
        displayPanel.add(new Label()); // empty cell
        displayPanel.add(loginButton);

        loginButton.addActionListener(e -> {
            // You can add login validation here
            showStudentPage();
        });

        displayPanel.revalidate();
        displayPanel.repaint();

        // Enable Login, disable Logout
        logoutItem.setEnabled(false);
        loginItem.setEnabled(false);
        studentItem.setEnabled(true);
    }

    private void showStudentPage() {
        displayPanel.removeAll();
        Label studentLabel = new Label("Student Page Content", Label.CENTER);
        displayPanel.add(studentLabel);
        displayPanel.revalidate();
        displayPanel.repaint();

        // Enable Logout, disable Login and Student
        logoutItem.setEnabled(true);
        loginItem.setEnabled(false);
        studentItem.setEnabled(false);
    }

    public static void main(String[] args) {
        MyAWTApp frame = new MyAWTApp();
        frame.setVisible(true);
    }
}