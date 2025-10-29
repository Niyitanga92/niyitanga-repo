import java.awt.*;
import java.awt.event.*;

public class MultiplicationTableAWT extends Frame implements ActionListener {

    Label lblNumber, lblMessage;
    TextField txtNumber;
    Button btnDisplay;
    Panel tablePanel;

    MultiplicationTableAWT() {
        // Frame setup
        setTitle("Multiplication Table");
        setSize(400, 450);
        setLayout(null);
        setVisible(true);

        // Input components
        lblNumber = new Label("Enter a number:");
        txtNumber = new TextField();
        btnDisplay = new Button("Display");
        lblMessage = new Label("");

        lblNumber.setBounds(30, 40, 120, 30);
        txtNumber.setBounds(160, 40, 100, 30);
        btnDisplay.setBounds(280, 40, 80, 30);
        lblMessage.setBounds(30, 80, 300, 30);

        add(lblNumber);
        add(txtNumber);
        add(btnDisplay);
        add(lblMessage);

        // Panel to hold multiplication table labels
        tablePanel = new Panel();
        tablePanel.setLayout(new GridLayout(10, 1, 5, 5)); // 10 rows
        tablePanel.setBounds(30, 120, 330, 280);
        add(tablePanel);

        // Event listener
        btnDisplay.addActionListener(this);

        // Window closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        tablePanel.removeAll(); // Clear previous table
        lblMessage.setText(""); // Clear message

        try {
            int number = Integer.parseInt(txtNumber.getText().trim());

            // Generate multiplication table
            for (int i = 1; i <= 10; i++) {
                Label lbl = new Label(number + " x " + i + " = " + (number * i));
                lbl.setFont(new Font("Arial", Font.PLAIN, 14));
                tablePanel.add(lbl);
            }
            tablePanel.validate(); // Refresh panel

        } catch (NumberFormatException ex) {
            lblMessage.setText("Please enter a valid number!");
            lblMessage.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        new MultiplicationTableAWT();
    }
}
