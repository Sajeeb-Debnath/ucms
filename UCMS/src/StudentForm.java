import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;

public class StudentForm extends JPanel {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtGender;
    private JTextField txtDept;
    private JTextField txtBatch;
    private JTextField txtEmail;
    private JTextField txtPhone;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public StudentForm() {

        setLayout(null);

        setBounds(0, 0, 900, 550);

        JLabel title = new JLabel("Student Management");
        title.setBounds(350, 10, 250, 30);
        add(title);

        JLabel lblId = new JLabel("Student ID");
        lblId.setBounds(20, 60, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 60, 150, 25);
        add(txtId);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(300, 60, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(400, 60, 150, 25);
        add(txtName);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setBounds(20, 100, 100, 25);
        add(lblGender);

        txtGender = new JTextField();
        txtGender.setBounds(120, 100, 150, 25);
        add(txtGender);

        JLabel lblDept = new JLabel("Department");
        lblDept.setBounds(300, 100, 100, 25);
        add(lblDept);

        txtDept = new JTextField();
        txtDept.setBounds(400, 100, 150, 25);
        add(txtDept);

        JLabel lblBatch = new JLabel("Batch");
        lblBatch.setBounds(20, 140, 100, 25);
        add(lblBatch);

        txtBatch = new JTextField();
        txtBatch.setBounds(120, 140, 150, 25);
        add(txtBatch);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(300, 140, 100, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(400, 140, 150, 25);
        add(txtEmail);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(20, 180, 100, 25);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(120, 180, 150, 25);
        add(txtPhone);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 230, 100, 35);
        add(btnAdd);
        btnAdd.addActionListener(e -> addStudent());

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(260, 230, 100, 35);
        add(btnDelete);
        btnDelete.addActionListener(
e -> deleteStudent()
);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(380, 230, 100, 35);
        add(btnSearch);
        btnSearch.addActionListener(
e -> searchStudent()
);

        model = new DefaultTableModel();

        model.addColumn("Student ID");
        model.addColumn("Name");
        model.addColumn("Gender");
        model.addColumn("Department");
        model.addColumn("Batch");
        model.addColumn("Email");
        model.addColumn("Phone");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(20, 290, 850, 220);

        add(scrollPane);

        loadStudents();
    }

    private void loadStudents() {

    try {

        model.setRowCount(0);

        Connection con =
        DBConnector.getConnection();

        String sql =
        "SELECT * FROM Student";

        Statement stmt =
        con.createStatement();

        ResultSet rs =
        stmt.executeQuery(sql);

        while(rs.next()) {

            model.addRow(new Object[] {

                rs.getInt("Student_ID"),
                rs.getString("Student_Name"),
                rs.getString("Gender"),
                rs.getString("Department"),
                rs.getInt("Batch"),
                rs.getString("Email"),
                rs.getString("Phone")

            });
        }

        con.close();

    }
    catch(Exception ex) {

        JOptionPane.showMessageDialog(
        this,
        ex.getMessage()
        );
    }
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

            ps.setString(2,
            txtName.getText());

            ps.setString(3,
            txtGender.getText());

            ps.setString(4,
            txtDept.getText());

            ps.setInt(5,
            Integer.parseInt(txtBatch.getText()));

            ps.setString(6,
            txtEmail.getText());

            ps.setString(7,
            txtPhone.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
            this,
            "Student Added Successfully"
            );

            loadStudents();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
            this,
            ex.getMessage()
            );
        }
    }

    private void deleteStudent() {

    try {

        Connection con =
        DBConnector.getConnection();

        String sql =
        "DELETE FROM Student " +
        "WHERE Student_ID=?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setInt(1,
        Integer.parseInt(txtId.getText()));

        ps.executeUpdate();

        JOptionPane.showMessageDialog(
        this,
        "Deleted Successfully"
        );

        loadStudents();

        con.close();

    }
    catch(Exception ex) {

        JOptionPane.showMessageDialog(
        this,
        ex.getMessage()
        );
    }
}

private void searchStudent() {

    try {

        Connection con =
        DBConnector.getConnection();

        String sql =
        "SELECT * FROM Student " +
        "WHERE Student_ID=?";

        PreparedStatement ps =
        con.prepareStatement(sql);

        ps.setInt(1,
        Integer.parseInt(txtId.getText()));

        ResultSet rs =
        ps.executeQuery();

        if(rs.next()) {

            txtName.setText(
            rs.getString("Student_Name"));

            txtGender.setText(
            rs.getString("Gender"));

            txtDept.setText(
            rs.getString("Department"));

            txtBatch.setText(
            String.valueOf(
            rs.getInt("Batch")));

            txtEmail.setText(
            rs.getString("Email"));

            txtPhone.setText(
            rs.getString("Phone"));
        }
        else {

            JOptionPane.showMessageDialog(
            this,
            "Student Not Found"
            );
        }

        con.close();

    }
    catch(Exception ex) {

        JOptionPane.showMessageDialog(
        this,
        ex.getMessage()
        );
    }
}
}