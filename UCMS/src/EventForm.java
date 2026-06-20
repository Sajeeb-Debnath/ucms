import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class EventForm extends JPanel {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtDate;
    private JTextField txtVenue;
    private JTextField txtBudget;
    private JTextField txtClubId;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public EventForm() {

        setLayout(null);
        setBounds(0, 0, 900, 550);

        JLabel title = new JLabel("Event Management");
        title.setBounds(350, 10, 200, 30);
        add(title);

        JLabel lblId = new JLabel("Event ID");
        lblId.setBounds(20, 60, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 60, 150, 25);
        add(txtId);

        JLabel lblName = new JLabel("Event Name");
        lblName.setBounds(320, 60, 100, 25);
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(420, 60, 150, 25);
        add(txtName);

        JLabel lblDate = new JLabel("Event Date");
        lblDate.setBounds(20, 100, 100, 25);
        add(lblDate);

        txtDate = new JTextField();
        txtDate.setBounds(120, 100, 150, 25);
        txtDate.setToolTipText("YYYY-MM-DD");
        add(txtDate);

        JLabel lblVenue = new JLabel("Venue");
        lblVenue.setBounds(320, 100, 100, 25);
        add(lblVenue);

        txtVenue = new JTextField();
        txtVenue.setBounds(420, 100, 150, 25);
        add(txtVenue);

        JLabel lblBudget = new JLabel("Budget");
        lblBudget.setBounds(20, 140, 100, 25);
        add(lblBudget);

        txtBudget = new JTextField();
        txtBudget.setBounds(120, 140, 150, 25);
        add(txtBudget);

        JLabel lblClubId = new JLabel("Club ID");
        lblClubId.setBounds(320, 140, 100, 25);
        add(lblClubId);

        txtClubId = new JTextField();
        txtClubId.setBounds(420, 140, 150, 25);
        add(txtClubId);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 200, 100, 35);
        add(btnAdd);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(260, 200, 100, 35);
        add(btnDelete);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(380, 200, 100, 35);
        add(btnSearch);

        model = new DefaultTableModel();

        model.addColumn("Event ID");
        model.addColumn("Event Name");
        model.addColumn("Event Date");
        model.addColumn("Venue");
        model.addColumn("Budget");
        model.addColumn("Club ID");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 260, 840, 220);

        add(scrollPane);

        btnAdd.addActionListener(e -> addEvent());
        btnDelete.addActionListener(e -> deleteEvent());
        btnSearch.addActionListener(e -> searchEvent());

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if(row >= 0) {

                txtId.setText(model.getValueAt(row,0).toString());
                txtName.setText(model.getValueAt(row,1).toString());
                txtDate.setText(model.getValueAt(row,2).toString());
                txtVenue.setText(model.getValueAt(row,3).toString());
                txtBudget.setText(model.getValueAt(row,4).toString());
                txtClubId.setText(model.getValueAt(row,5).toString());
            }
        });

        loadEvents();
    }

    private void addEvent() {

        try {

            Connection con = DBConnector.getConnection();

            String sql =
            "INSERT INTO events VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1,
            Integer.parseInt(txtId.getText()));

            ps.setString(2,
            txtName.getText());

            ps.setDate(3,
            Date.valueOf(txtDate.getText()));

            ps.setString(4,
            txtVenue.getText());

            ps.setDouble(5,
            Double.parseDouble(txtBudget.getText()));

            ps.setInt(6,
            Integer.parseInt(txtClubId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
            this,
            "Event Added Successfully");

            loadEvents();

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
            this,
            ex.getMessage());
        }
    }

    private void deleteEvent() {

        try {

            Connection con = DBConnector.getConnection();

            String sql =
            "DELETE FROM events WHERE Event_ID=?";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1,
            Integer.parseInt(txtId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
            this,
            "Event Deleted Successfully");

            loadEvents();

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
            this,
            ex.getMessage());
        }
    }

    private void searchEvent() {

        try {

            Connection con = DBConnector.getConnection();

            String sql =
            "SELECT * FROM events WHERE Event_ID=?";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setInt(1,
            Integer.parseInt(txtId.getText()));

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()) {

                txtName.setText(
                rs.getString("Event_Name"));

                txtDate.setText(
                rs.getDate("Event_Date").toString());

                txtVenue.setText(
                rs.getString("Venue"));

                txtBudget.setText(
                String.valueOf(
                rs.getDouble("Budget")));

                txtClubId.setText(
                String.valueOf(
                rs.getInt("Club_ID")));

            } else {

                JOptionPane.showMessageDialog(
                this,
                "Event Not Found");
            }

            con.close();

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
            this,
            ex.getMessage());
        }
    }

    private void loadEvents() {

        try {

            model.setRowCount(0);

            Connection con =
            DBConnector.getConnection();

            Statement stmt =
            con.createStatement();

            ResultSet rs =
            stmt.executeQuery(
            "SELECT * FROM events");

            while(rs.next()) {

                model.addRow(new Object[] {

                    rs.getInt("Event_ID"),
                    rs.getString("Event_Name"),
                    rs.getDate("Event_Date"),
                    rs.getString("Venue"),
                    rs.getDouble("Budget"),
                    rs.getInt("Club_ID")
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