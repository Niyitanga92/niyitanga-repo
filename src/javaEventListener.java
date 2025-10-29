import java.awt.*;
import java.awt.event.*;

public class javaEventListener extends Frame implements ActionListener {

    Button b1;
    Label l1, l2, l3;
    TextField t1, t2;

    javaEventListener() {
        // Create frame
        setTitle("Addition Form");
        setSize(400, 250);
        setLayout(null);
        setVisible(true);

        // Labels
        l2 = new Label("First value:");
        l3 = new Label("Second value:");
        l1 = new Label("Result:");

        // TextFields
        t1 = new TextField();
        t2 = new TextField();

        // Button
        b1 = new Button("Add");

        // Set bounds
        l2.setBounds(30, 30, 150, 30);
        t1.setBounds(200, 30, 150, 30);
        l3.setBounds(30, 80, 150, 30);
        t2.setBounds(200, 80, 150, 30);
        b1.setBounds(30, 130, 60, 30);
        l1.setBounds(200, 130, 150, 30);
        l1.setBackground(Color.pink);

        // Add components
        add(l2); add(t1);
        add(l3); add(t2);
        add(b1); add(l1);

        // Add listeners
        b1.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(t1.getText());
            double num2 = Double.parseDouble(t2.getText());
            double total = num1 + num2;
            l1.setText(String.valueOf(total));
        } catch (NumberFormatException ex) {
            l1.setText("Invalid input!");
        }
    }

    public static void main(String[] args) {
        new javaEventListener();
    }
}
