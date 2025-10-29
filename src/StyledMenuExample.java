import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StyledMenuExample extends JFrame {

    public StyledMenuExample() {
        setTitle("Styled Menu Interface");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create the menu bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(30, 144, 255)); // Dodger Blue
        menuBar.setForeground(Color.WHITE);
        menuBar.setFont(new Font("Arial", Font.BOLD, 14));

        // Create "Menu" with styled font and color
        JMenu menu = new JMenu("Menu");
        menu.setForeground(Color.WHITE);
        menu.setFont(new Font("Arial", Font.BOLD, 14));

        // Add menu items with icons and styles
        JMenuItem item1 = new JMenuItem("Item 1");
        item1.setIcon(new ImageIcon("icon1.png")); // add your icon path
        styleMenuItem(item1);

        JMenuItem item2 = new JMenuItem("Item 2");
        item2.setIcon(new ImageIcon("icon2.png")); // add your icon path
        styleMenuItem(item2);

        JMenuItem item3 = new JMenuItem("Item 3");
        item3.setIcon(new ImageIcon("icon3.png")); // add your icon path
        styleMenuItem(item3);

        // Create Sub Menu with styled items
        JMenu subMenu = new JMenu("Sub Menu");
        styleMenu(subMenu);

        JMenuItem subItem1 = new JMenuItem("Sub Item 1");
        styleMenuItem(subItem1);
        JMenuItem subItem2 = new JMenuItem("Sub Item 2");
        styleMenuItem(subItem2);

        subMenu.add(subItem1);
        subMenu.add(subItem2);

        // Assemble the menu
        menu.add(item1);
        menu.add(item2);
        menu.add(item3);
        menu.addSeparator();
        menu.add(subMenu);

        // Add menu to menu bar
        menuBar.add(menu);

        // Set the menu bar
        setJMenuBar(menuBar);

        // Optional: Add a styled label or panel for content area
        JLabel label = new JLabel("Welcome to the Styled Menu Interface", JLabel.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, 18));
        label.setForeground(new Color(70, 130, 180));
        add(label, BorderLayout.CENTER);
    }

    private void styleMenuItem(JMenuItem item) {
        item.setFont(new Font("Arial", Font.PLAIN, 14));
        item.setForeground(Color.BLACK);
        // Optional: add background color on hover
        item.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                item.setBackground(new Color(173, 216, 230));
            }

            public void mouseExited(MouseEvent e) {
                item.setBackground(UIManager.getColor("MenuItem.background"));
            }
        });
    }

    private void styleMenu(JMenu menu) {
        menu.setFont(new Font("Arial", Font.BOLD, 14));
        menu.setForeground(Color.WHITE);
        menu.setOpaque(true);
        menu.setBackground(new Color(30, 144, 255));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StyledMenuExample().setVisible(true);
        });
    }
}