https://github.com/Niyitanga92/mama.git
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class VehicleRegistrationForm extends Frame implements ActionListener {

    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/gvei_db";
    private static final String USER = "root";     // replace with your MySQL username
    private static final String PASSWORD = "";     // replace with your MySQL password

    // Form components
    Label lblOwnerId = new Label("Owner ID:");
    Label lblPlate = new Label("Plate No:");
    Label lblType = new Label("Vehicle Type:");
    Label lblFuel = new Label("Fuel Type:");
    Label lblYear = new Label("Manufacture Year:");
    Label lblMileage = new Label("Mileage:");
    Label lblMessage = new Label("");

    TextField txtOwnerId = new TextField(20);
    TextField txtPlate = new TextField(20);
    TextField txtType = new TextField(20);
    Choice fuelChoice = new Choice();
    TextField txtYear = new TextField(20);
    TextField txtMileage = new TextField(20);
    Button btnRegister = new Button("Register Vehicle");

    public VehicleRegistrationForm() {
        setTitle("GVEI - Vehicle Registration");
        setLayout(new GridLayout(8, 2, 10, 10));

        fuelChoice.add("Petrol");
        fuelChoice.add("Diesel");
        fuelChoice.add("Electric");
        fuelChoice.add("Hybrid");

        add(lblOwnerId); add(txtOwnerId);
        add(lblPlate); add(txtPlate);
        add(lblType); add(txtType);
        add(lblFuel); add(fuelChoice);
        add(lblYear); add(txtYear);
        add(lblMileage); add(txtMileage);
        add(new Label("")); add(btnRegister);
        add(lblMessage);

        btnRegister.addActionListener(this);

        setSize(400, 350);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String ownerIdStr = txtOwnerId.getText().trim();
        String plate = txtPlate.getText().trim();
        String type = txtType.getText().trim();
        String fuel = fuelChoice.getSelectedItem();
        String yearStr = txtYear.getText().trim();
        String mileageStr = txtMileage.getText().trim();

        if (ownerIdStr.isEmpty() || plate.isEmpty() || type.isEmpty() || yearStr.isEmpty() || mileageStr.isEmpty()) {
            lblMessage.setText("Please fill all fields!");
            lblMessage.setForeground(Color.RED);
            return;
        }

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO vehicles (owner_id, plate_no, vehicle_type, fuel_type, year, mileage) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(ownerIdStr));
            ps.setString(2, plate);
            ps.setString(3, type);
            ps.setString(4, fuel);
            ps.setInt(5, Integer.parseInt(yearStr));
            ps.setInt(6, Integer.parseInt(mileageStr));

            int result = ps.executeUpdate();
            if (result > 0) {
                lblMessage.setText("Vehicle Registered Successfully!");
                lblMessage.setForeground(Color.GREEN);
                txtOwnerId.setText(""); txtPlate.setText(""); txtType.setText("");
                txtYear.setText(""); txtMileage.setText("");
            } else {
                lblMessage.setText("Registration Failed!");
                lblMessage.setForeground(Color.RED);
            }

        } catch (SQLException ex) {
            lblMessage.setText("Database Error: " + ex.getMessage());
            lblMessage.setForeground(Color.RED);
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new VehicleRegistrationForm();
    }
}
