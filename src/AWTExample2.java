import java.awt.*;
import java.awt.event.*;

public class AWTExample2 implements ActionListener {

    Frame f;
    Label lblTitle, lblEmpId, lblName, lblDept;
    TextField txtEmpId, txtName, txtDept;
    Button btnSubmit;

    AWTExample2() {
        // Create frame
        f = new Frame("Employee Information");
        f.setSize(450, 350);
        f.setLayout(null);
        f.setBackground(Color.LIGHT_GRAY);

        // Title Label
        lblTitle = new Label("Employee Registration Form", Label.CENTER);
        lblTitle.setBounds(50, 30, 350, 40);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(Color.BLUE);
        f.add(lblTitle);

        // Employee ID
        lblEmpId = new Label("Employee ID:");
        lblEmpId.setBounds(50, 100, 100, 25);
        lblEmpId.setFont(new Font("Arial", Font.PLAIN, 14));
        f.add(lblEmpId);

        txtEmpId = new TextField();
        txtEmpId.setBounds(160, 100, 200, 25);
        f.add(txtEmpId);

        // Name
        lblName = new Label("Name:");
        lblName.setBounds(50, 140, 100, 25);
        lblName.setFont(new Font("Arial", Font.PLAIN, 14));
        f.add(lblName);

        txtName = new TextField();
        txtName.setBounds(160, 140, 200, 25);
        f.add(txtName);

        // Department
        lblDept = new Label("Department:");
        lblDept.setBounds(50, 180, 100, 25);
        lblDept.setFont(new Font("Arial", Font.PLAIN, 14));
        f.add(lblDept);

        txtDept = new TextField();
        txtDept.setBounds(160, 180, 200, 25);
        f.add(txtDept);

        // Submit Button
        btnSubmit = new Button("Submit");
        btnSubmit.setBounds(160, 230, 100, 30);
        btnSubmit.setBackground(Color.BLUE);
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 14));
        btnSubmit.addActionListener(this);
        f.add(btnSubmit);

        // Window closing event
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });

        f.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String empId = txtEmpId.getText().trim();
        String name = txtName.getText().trim();
        String dept = txtDept.getText().trim();

        if (empId.isEmpty() || name.isEmpty() || dept.isEmpty()) {
            showDialog("Please fill all fields!");
        } else {
            showDialog("Employee Registered!\nID: " + empId + "\nName: " + name + "\nDepartment: " + dept);
            // Clear fields after submission
            txtEmpId.setText("");
            txtName.setText("");
            txtDept.setText("");
        }
    }

    private void showDialog(String message) {
        Dialog d = new Dialog(f, "Message", true);
        d.setLayout(new FlowLayout());
        Label l = new Label(message);
        Button b = new Button("OK");
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                d.setVisible(false);
            }
        });
        d.add(l);
        d.add(b);
        d.setSize(300, 150);
        d.setLocationRelativeTo(f);
        d.setVisible(true);
    }

    public static void main(String[] args) {
        new AWTExample2();
    }
}
