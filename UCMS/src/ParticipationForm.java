import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ParticipationForm extends JPanel {

    private JTextField txtStudentId;
    private JTextField txtEventId;
    private JTextField txtDate;
    private JTextField txtRole;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public ParticipationForm() {

        setLayout(null);
        setBounds(0,0,900,550);

        JLabel title =
                new JLabel("Participation Management");

        title.setBounds(320,10,250,30);

        add(title);

        JLabel lblStudentId =
                new JLabel("Student ID");

        lblStudentId.setBounds(20,60,100,25);

        add(lblStudentId);

        txtStudentId =
                new JTextField();

        txtStudentId.setBounds(120,60,150,25);

        add(txtStudentId);

        JLabel lblEventId =
                new JLabel("Event ID");

        lblEventId.setBounds(320,60,100,25);

        add(lblEventId);

        txtEventId =
                new JTextField();

        txtEventId.setBounds(420,60,150,25);

        add(txtEventId);

        JLabel lblDate =
                new JLabel("Participation Date");

        lblDate.setBounds(20,100,120,25);

        add(lblDate);

        txtDate =
                new JTextField();

        txtDate.setBounds(140,100,150,25);

        txtDate.setToolTipText("YYYY-MM-DD");

        add(txtDate);

        JLabel lblRole =
                new JLabel("Role");

        lblRole.setBounds(320,100,100,25);

        add(lblRole);

        txtRole =
                new JTextField();

        txtRole.setBounds(420,100,150,25);

        add(txtRole);

        btnAdd =
                new JButton("Add");

        btnAdd.setBounds(20,170,100,35);

        add(btnAdd);

        btnDelete =
                new JButton("Delete");

        btnDelete.setBounds(140,170,100,35);

        add(btnDelete);

        btnSearch =
                new JButton("Search");

        btnSearch.setBounds(260,170,100,35);

        add(btnSearch);

        model =
                new DefaultTableModel();

        model.addColumn("Student ID");
        model.addColumn("Event ID");
        model.addColumn("Participation Date");
        model.addColumn("Role");

        table =
                new JTable(model);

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
                e -> addParticipation()
        );

        btnDelete.addActionListener(
                e -> deleteParticipation()
        );

        btnSearch.addActionListener(
                e -> searchParticipation()
        );

        table.getSelectionModel()
                .addListSelectionListener(e -> {

                    int row =
                            table.getSelectedRow();

                    if(row >= 0) {

                        txtStudentId.setText(
                                model.getValueAt(row,0).toString());

                        txtEventId.setText(
                                model.getValueAt(row,1).toString());

                        txtDate.setText(
                                model.getValueAt(row,2).toString());

                        txtRole.setText(
                                model.getValueAt(row,3).toString());
                    }
                });

        loadParticipations();
    }

    private void addParticipation() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "INSERT INTO participation VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtStudentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(txtEventId.getText()));

            ps.setDate(3,
                    Date.valueOf(txtDate.getText()));

            ps.setString(4,
                    txtRole.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Participation Added Successfully");

            loadParticipations();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void deleteParticipation() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "DELETE FROM participation " +
                    "WHERE Student_ID=? AND Event_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtStudentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(txtEventId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Participation Deleted Successfully");

            loadParticipations();

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void searchParticipation() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "SELECT * FROM participation " +
                    "WHERE Student_ID=? AND Event_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtStudentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(txtEventId.getText()));

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                txtDate.setText(
                        rs.getDate(
                                "Participation_Date").toString());

                txtRole.setText(
                        rs.getString("Role"));
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Participation Not Found");
            }

            con.close();

        }
        catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void loadParticipations() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnector.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM participation");

            while(rs.next()) {

                model.addRow(
                        new Object[] {

                                rs.getInt("Student_ID"),
                                rs.getInt("Event_ID"),
                                rs.getDate("Participation_Date"),
                                rs.getString("Role")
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
