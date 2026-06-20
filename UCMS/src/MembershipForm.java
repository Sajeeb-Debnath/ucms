import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class MembershipForm extends JPanel {

    private JTextField txtStudentId;
    private JTextField txtClubId;
    private JTextField txtJoinDate;
    private JTextField txtStatus;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public MembershipForm() {

        setLayout(null);
        setBounds(0, 0, 900, 550);

        JLabel title = new JLabel("Membership Management");
        title.setBounds(330, 10, 200, 30);
        add(title);

        JLabel lblStudentId = new JLabel("Student ID");
        lblStudentId.setBounds(20, 60, 100, 25);
        add(lblStudentId);

        txtStudentId = new JTextField();
        txtStudentId.setBounds(120, 60, 150, 25);
        add(txtStudentId);

        JLabel lblClubId = new JLabel("Club ID");
        lblClubId.setBounds(320, 60, 100, 25);
        add(lblClubId);

        txtClubId = new JTextField();
        txtClubId.setBounds(420, 60, 150, 25);
        add(txtClubId);

        JLabel lblJoinDate = new JLabel("Join Date");
        lblJoinDate.setBounds(20, 100, 100, 25);
        add(lblJoinDate);

        txtJoinDate = new JTextField();
        txtJoinDate.setBounds(120, 100, 150, 25);
        txtJoinDate.setToolTipText("YYYY-MM-DD");
        add(txtJoinDate);

        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(320, 100, 100, 25);
        add(lblStatus);

        txtStatus = new JTextField();
        txtStatus.setBounds(420, 100, 150, 25);
        add(txtStatus);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 170, 100, 35);
        add(btnAdd);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(140, 170, 100, 35);
        add(btnDelete);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(260, 170, 100, 35);
        add(btnSearch);

        model = new DefaultTableModel();

        model.addColumn("Student ID");
        model.addColumn("Club ID");
        model.addColumn("Join Date");
        model.addColumn("Status");

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                20,
                240,
                840,
                220
        );

        add(scrollPane);

        btnAdd.addActionListener(
                e -> addMembership()
        );

        btnDelete.addActionListener(
                e -> deleteMembership()
        );

        btnSearch.addActionListener(
                e -> searchMembership()
        );

        table.getSelectionModel()
        .addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0) {

                txtStudentId.setText(
                        model.getValueAt(row,0).toString());

                txtClubId.setText(
                        model.getValueAt(row,1).toString());

                txtJoinDate.setText(
                        model.getValueAt(row,2).toString());

                txtStatus.setText(
                        model.getValueAt(row,3).toString());
            }
        });

        loadMemberships();
    }

    private void addMembership() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
            "INSERT INTO membership VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(
                    txtStudentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(
                    txtClubId.getText()));

            ps.setDate(3,
                    Date.valueOf(
                    txtJoinDate.getText()));

            ps.setString(4,
                    txtStatus.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Membership Added Successfully");

            loadMemberships();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void deleteMembership() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
            "DELETE FROM membership " +
            "WHERE Student_ID=? AND Club_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(
                    txtStudentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(
                    txtClubId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Membership Deleted Successfully");

            loadMemberships();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void searchMembership() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
            "SELECT * FROM membership " +
            "WHERE Student_ID=? AND Club_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(
                    txtStudentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(
                    txtClubId.getText()));

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                txtJoinDate.setText(
                        rs.getDate(
                        "Join_Date").toString());

                txtStatus.setText(
                        rs.getString(
                        "Membership_Status"));
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Membership Not Found");
            }

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void loadMemberships() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnector.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                    "SELECT * FROM membership");

            while(rs.next()) {

                model.addRow(
                new Object[] {

                    rs.getInt("Student_ID"),
                    rs.getInt("Club_ID"),
                    rs.getDate("Join_Date"),
                    rs.getString("Membership_Status")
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