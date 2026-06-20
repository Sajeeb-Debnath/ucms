import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AdvisorForm extends JPanel {

    private JTextField txtAdvisorId;
    private JTextField txtName;
    private JTextField txtDesignation;
    private JTextField txtDepartment;
    private JTextField txtEmail;
    private JTextField txtPhone;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public AdvisorForm() {

        setLayout(null);
        setBounds(0, 0, 900, 550);

        JLabel title = new JLabel("Advisor Management");
        title.setBounds(340, 10, 200, 30);
        add(title);

        JLabel lblAdvisorId = new JLabel("Advisor ID");
        lblAdvisorId.setBounds(20, 60, 100, 25);
        add(lblAdvisorId);

        txtAdvisorId = new JTextField();
        txtAdvisorId.setBounds(120, 60, 150, 25);
        add(txtAdvisorId);

        JLabel lblName = new JLabel("Advisor Name");
        lblName.setBounds(320, 60, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(420, 60, 180, 25);
        add(txtName);

        JLabel lblDesignation = new JLabel("Designation");
        lblDesignation.setBounds(20, 100, 100, 25);
        add(lblDesignation);

        txtDesignation = new JTextField();
        txtDesignation.setBounds(120, 100, 150, 25);
        add(txtDesignation);

        JLabel lblDepartment = new JLabel("Department");
        lblDepartment.setBounds(320, 100, 100, 25);
        add(lblDepartment);

        txtDepartment = new JTextField();
        txtDepartment.setBounds(420, 100, 180, 25);
        add(txtDepartment);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(20, 140, 100, 25);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(120, 140, 220, 25);
        add(txtEmail);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(380, 140, 100, 25);
        add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(440, 140, 160, 25);
        add(txtPhone);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 200, 100, 35);
        add(btnAdd);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(140, 200, 100, 35);
        add(btnDelete);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(260, 200, 100, 35);
        add(btnSearch);

        model = new DefaultTableModel();

        model.addColumn("Advisor ID");
        model.addColumn("Advisor Name");
        model.addColumn("Designation");
        model.addColumn("Department");
        model.addColumn("Email");
        model.addColumn("Phone");

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                20,
                260,
                840,
                220
        );

        add(scrollPane);

        btnAdd.addActionListener(
                e -> addAdvisor()
        );

        btnDelete.addActionListener(
                e -> deleteAdvisor()
        );

        btnSearch.addActionListener(
                e -> searchAdvisor()
        );

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row = table.getSelectedRow();

                    if(row >= 0) {

                        txtAdvisorId.setText(
                                model.getValueAt(row,0).toString());

                        txtName.setText(
                                model.getValueAt(row,1).toString());

                        txtDesignation.setText(
                                model.getValueAt(row,2).toString());

                        txtDepartment.setText(
                                model.getValueAt(row,3).toString());

                        txtEmail.setText(
                                model.getValueAt(row,4).toString());

                        txtPhone.setText(
                                model.getValueAt(row,5).toString());
                    }
                });

        loadAdvisors();
    }

    private void addAdvisor() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "INSERT INTO advisor VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtAdvisorId.getText()));

            ps.setString(2,
                    txtName.getText());

            ps.setString(3,
                    txtDesignation.getText());

            ps.setString(4,
                    txtDepartment.getText());

            ps.setString(5,
                    txtEmail.getText());

            ps.setString(6,
                    txtPhone.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Advisor Added Successfully");

            loadAdvisors();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void deleteAdvisor() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "DELETE FROM advisor WHERE Advisor_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtAdvisorId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Advisor Deleted Successfully");

            loadAdvisors();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void searchAdvisor() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "SELECT * FROM advisor WHERE Advisor_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtAdvisorId.getText()));

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                txtName.setText(
                        rs.getString("Advisor_Name"));

                txtDesignation.setText(
                        rs.getString("Designation"));

                txtDepartment.setText(
                        rs.getString("Department"));

                txtEmail.setText(
                        rs.getString("Email"));

                txtPhone.setText(
                        rs.getString("Phone"));
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Advisor Not Found");
            }

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void loadAdvisors() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnector.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM advisor");

            while(rs.next()) {

                model.addRow(
                        new Object[] {

                                rs.getInt("Advisor_ID"),
                                rs.getString("Advisor_Name"),
                                rs.getString("Designation"),
                                rs.getString("Department"),
                                rs.getString("Email"),
                                rs.getString("Phone")
                        });
            }

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }
}