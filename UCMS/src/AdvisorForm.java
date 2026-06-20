import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class AdvisorForm extends JFrame {

    JTable table;
    DefaultTableModel model;

    public AdvisorForm() {

        setTitle("Advisor Management");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();

        model.addColumn("Advisor ID");
        model.addColumn("Advisor Name");
        model.addColumn("Designation");
        model.addColumn("Department");
        model.addColumn("Email");
        model.addColumn("Phone");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        loadAdvisors();

        setVisible(true);
    }

    private void loadAdvisors() {

        try {

            Connection con = DBConnector.getConnection();

            String sql = "SELECT * FROM Advisor";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()) {

                model.addRow(new Object[] {

                    rs.getInt("Advisor_ID"),
                    rs.getString("Advisor_Name"),
                    rs.getString("Designation"),
                    rs.getString("Department"),
                    rs.getString("Email"),
                    rs.getString("Phone")

                });
            }

            con.close();

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}
