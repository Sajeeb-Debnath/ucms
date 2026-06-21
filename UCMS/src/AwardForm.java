import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AwardForm extends JPanel {

    private JTextField txtAwardId;
    private JTextField txtAwardName;
    private JTextField txtEventId;
    private JTextField txtStudentId;
    private JTextField txtPrizeMoney;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public AwardForm() {

        setLayout(null);
        setBounds(0,0,900,550);

        JLabel title =
                new JLabel("Award Management");

        title.setBounds(350,10,200,30);

        add(title);

        JLabel lblAwardId =
                new JLabel("Award ID");

        lblAwardId.setBounds(20,60,100,25);

        add(lblAwardId);

        txtAwardId =
                new JTextField();

        txtAwardId.setBounds(120,60,150,25);

        add(txtAwardId);

        JLabel lblAwardName =
                new JLabel("Award Name");

        lblAwardName.setBounds(320,60,100,25);

        add(lblAwardName);

        txtAwardName =
                new JTextField();

        txtAwardName.setBounds(420,60,180,25);

        add(txtAwardName);

        JLabel lblEventId =
                new JLabel("Event ID");

        lblEventId.setBounds(20,100,100,25);

        add(lblEventId);

        txtEventId =
                new JTextField();

        txtEventId.setBounds(120,100,150,25);

        add(txtEventId);

        JLabel lblStudentId =
                new JLabel("Student ID");

        lblStudentId.setBounds(320,100,100,25);

        add(lblStudentId);

        txtStudentId =
                new JTextField();

        txtStudentId.setBounds(420,100,150,25);

        add(txtStudentId);

        JLabel lblPrizeMoney =
                new JLabel("Prize Money");

        lblPrizeMoney.setBounds(20,140,100,25);

        add(lblPrizeMoney);

        txtPrizeMoney =
                new JTextField();

        txtPrizeMoney.setBounds(120,140,150,25);

        add(txtPrizeMoney);

        btnAdd =
                new JButton("Add");

        btnAdd.setBounds(20,200,100,35);

        add(btnAdd);

        btnDelete =
                new JButton("Delete");

        btnDelete.setBounds(140,200,100,35);

        add(btnDelete);

        btnSearch =
                new JButton("Search");

        btnSearch.setBounds(260,200,100,35);

        add(btnSearch);

        model =
                new DefaultTableModel();

        model.addColumn("Award ID");
        model.addColumn("Award Name");
        model.addColumn("Event ID");
        model.addColumn("Student ID");
        model.addColumn("Prize Money");

        table =
                new JTable(model);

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
                e -> addAward()
        );

        btnDelete.addActionListener(
                e -> deleteAward()
        );

        btnSearch.addActionListener(
                e -> searchAward()
        );

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            table.getSelectedRow();

                    if(row >= 0) {

                        txtAwardId.setText(
                                model.getValueAt(row,0).toString());

                        txtAwardName.setText(
                                model.getValueAt(row,1).toString());

                        txtEventId.setText(
                                model.getValueAt(row,2).toString());

                        txtStudentId.setText(
                                model.getValueAt(row,3).toString());

                        txtPrizeMoney.setText(
                                model.getValueAt(row,4).toString());
                    }
                });

        loadAwards();
    }

    private void addAward() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "INSERT INTO award VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtAwardId.getText()));

            ps.setString(2,
                    txtAwardName.getText());

            ps.setInt(3,
                    Integer.parseInt(txtEventId.getText()));

            ps.setInt(4,
                    Integer.parseInt(txtStudentId.getText()));

            ps.setDouble(5,
                    Double.parseDouble(txtPrizeMoney.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Award Added Successfully");

            loadAwards();

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void deleteAward() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "DELETE FROM award WHERE Award_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtAwardId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Award Deleted Successfully");

            loadAwards();

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void searchAward() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "SELECT * FROM award WHERE Award_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtAwardId.getText()));

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                txtAwardName.setText(
                        rs.getString("Award_Name"));

                txtEventId.setText(
                        String.valueOf(
                                rs.getInt("Event_ID")));

                txtStudentId.setText(
                        String.valueOf(
                                rs.getInt("Student_ID")));

                txtPrizeMoney.setText(
                        String.valueOf(
                                rs.getDouble("Prize_Money")));
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Award Not Found");
            }

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void loadAwards() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnector.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM award");

            while(rs.next()) {

                model.addRow(
                        new Object[] {

                                rs.getInt("Award_ID"),
                                rs.getString("Award_Name"),
                                rs.getInt("Event_ID"),
                                rs.getInt("Student_ID"),
                                rs.getDouble("Prize_Money")
                        });
            }

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }
}
