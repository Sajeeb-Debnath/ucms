import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddStudentForm extends JFrame {

    JTextField txtId;
    JTextField txtName;
    JTextField txtGender;
    JTextField txtDept;
    JTextField txtBatch;
    JTextField txtEmail;
    JTextField txtPhone;

    JButton btnAdd;

    public AddStudentForm() {

        setTitle("Add Student");
        setSize(400,500);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(8,2,5,5));

        txtId = new JTextField();
        txtName = new JTextField();
        txtGender = new JTextField();
        txtDept = new JTextField();
        txtBatch = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();

        btnAdd = new JButton("Add Student");

        add(new JLabel("Student ID"));
        add(txtId);

        add(new JLabel("Name"));
        add(txtName);

        add(new JLabel("Gender"));
        add(txtGender);

        add(new JLabel("Department"));
        add(txtDept);

        add(new JLabel("Batch"));
        add(txtBatch);

        add(new JLabel("Email"));
        add(txtEmail);

        add(new JLabel("Phone"));
        add(txtPhone);

        add(btnAdd);

        btnAdd.addActionListener(e -> addStudent());

        setVisible(true);
    }

    private void addStudent() {

        try {

            Connection con = DBConnector.getConnection();

            String sql =
                "INSERT INTO Student VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps =
                con.prepareStatement(sql);

            ps.setInt(1,
                Integer.parseInt(txtId.getText()));

            ps.setString(2, txtName.getText());
            ps.setString(3, txtGender.getText());
            ps.setString(4, txtDept.getText());

            ps.setInt(5,
                Integer.parseInt(txtBatch.getText()));

            ps.setString(6, txtEmail.getText());
            ps.setString(7, txtPhone.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                this,
                "Student Added Successfully!"
            );

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage()
            );
        }
    }
}