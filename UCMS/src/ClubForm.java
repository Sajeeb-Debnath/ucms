import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ClubForm extends JPanel {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtType;
    private JTextField txtYear;
    private JTextField txtAdvisor;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public ClubForm() {

        setLayout(null);
        setBounds(0, 0, 900, 550);

        JLabel title = new JLabel("Club Management");
        title.setBounds(350, 10, 200, 30);
        add(title);

        JLabel lblId = new JLabel("Club ID");
        lblId.setBounds(20, 60, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 60, 150, 25);
        add(txtId);

        JLabel lblName = new JLabel("Club Name");
        lblName.setBounds(320, 60, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(420, 60, 150, 25);
        add(txtName);

        JLabel lblType = new JLabel("Club Type");
        lblType.setBounds(20, 100, 100, 25);
        add(lblType);

        txtType = new JTextField();
        txtType.setBounds(120, 100, 150, 25);
        add(txtType);

        JLabel lblYear = new JLabel("Established Year");
        lblYear.setBounds(320, 100, 120, 25);
        add(lblYear);

        txtYear = new JTextField();
        txtYear.setBounds(450, 100, 120, 25);
        add(txtYear);

        JLabel lblAdvisor = new JLabel("Advisor ID");
        lblAdvisor.setBounds(20, 140, 100, 25);
        add(lblAdvisor);

        txtAdvisor = new JTextField();
        txtAdvisor.setBounds(120, 140, 150, 25);
        add(txtAdvisor);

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

        model.addColumn("Club ID");
        model.addColumn("Club Name");
        model.addColumn("Club Type");
        model.addColumn("Established Year");
        model.addColumn("Advisor ID");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 260, 840, 220);

        add(scrollPane);

        btnAdd.addActionListener(e -> addClub());
        btnDelete.addActionListener(e -> deleteClub());
        btnSearch.addActionListener(e -> searchClub());

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0) {

                txtId.setText(
                        model.getValueAt(row, 0).toString());

                txtName.setText(
                        model.getValueAt(row, 1).toString());

                txtType.setText(
                        model.getValueAt(row, 2).toString());

                txtYear.setText(
                        model.getValueAt(row, 3).toString());

                txtAdvisor.setText(
                        model.getValueAt(row, 4).toString());
            }
        });

        loadClubs();
    }

    private void addClub() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "INSERT INTO Club VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtId.getText()));

            ps.setString(2,
                    txtName.getText());

            ps.setString(3,
                    txtType.getText());

            ps.setInt(4,
                    Integer.parseInt(txtYear.getText()));

            ps.setInt(5,
                    Integer.parseInt(txtAdvisor.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Club Added Successfully");

            loadClubs();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void deleteClub() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "DELETE FROM Club WHERE Club_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Club Deleted Successfully");

            loadClubs();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void searchClub() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "SELECT * FROM Club WHERE Club_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtId.getText()));

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                txtName.setText(
                        rs.getString("Club_Name"));

                txtType.setText(
                        rs.getString("Club_Type"));

                txtYear.setText(
                        String.valueOf(
                                rs.getInt("Established_Year")));

                txtAdvisor.setText(
                        String.valueOf(
                                rs.getInt("Advisor_ID")));
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Club Not Found");
            }

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void loadClubs() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnector.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM Club");

            while(rs.next()) {

                model.addRow(new Object[] {

                        rs.getInt("Club_ID"),
                        rs.getString("Club_Name"),
                        rs.getString("Club_Type"),
                        rs.getInt("Established_Year"),
                        rs.getInt("Advisor_ID")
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