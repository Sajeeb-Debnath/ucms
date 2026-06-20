import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class PaymentForm extends JPanel {

    private JTextField txtPaymentId;
    private JTextField txtStudentId;
    private JTextField txtAmount;
    private JTextField txtPaymentDate;
    private JTextField txtStatus;

    private JButton btnAdd;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel model;

    public PaymentForm() {

        setLayout(null);
        setBounds(0, 0, 900, 550);

        JLabel title = new JLabel("Payment Management");
        title.setBounds(340, 10, 200, 30);
        add(title);

        JLabel lblPaymentId = new JLabel("Payment ID");
        lblPaymentId.setBounds(20, 60, 100, 25);
        add(lblPaymentId);

        txtPaymentId = new JTextField();
        txtPaymentId.setBounds(120, 60, 150, 25);
        add(txtPaymentId);

        JLabel lblStudentId = new JLabel("Student ID");
        lblStudentId.setBounds(320, 60, 100, 25);
        add(lblStudentId);

        txtStudentId = new JTextField();
        txtStudentId.setBounds(420, 60, 150, 25);
        add(txtStudentId);

        JLabel lblAmount = new JLabel("Amount");
        lblAmount.setBounds(20, 100, 100, 25);
        add(lblAmount);

        txtAmount = new JTextField();
        txtAmount.setBounds(120, 100, 150, 25);
        add(txtAmount);

        JLabel lblDate = new JLabel("Payment Date");
        lblDate.setBounds(320, 100, 100, 25);
        add(lblDate);

        txtPaymentDate = new JTextField();
        txtPaymentDate.setBounds(420, 100, 150, 25);
        txtPaymentDate.setToolTipText("YYYY-MM-DD");
        add(txtPaymentDate);

        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(20, 140, 100, 25);
        add(lblStatus);

        txtStatus = new JTextField();
        txtStatus.setBounds(120, 140, 150, 25);
        add(txtStatus);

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

        model.addColumn("Payment ID");
        model.addColumn("Student ID");
        model.addColumn("Amount");
        model.addColumn("Payment Date");
        model.addColumn("Status");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 260, 840, 220);

        add(scrollPane);

        btnAdd.addActionListener(e -> addPayment());
        btnDelete.addActionListener(e -> deletePayment());
        btnSearch.addActionListener(e -> searchPayment());

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

                txtPaymentId.setText(
                        model.getValueAt(row, 0).toString());

                txtStudentId.setText(
                        model.getValueAt(row, 1).toString());

                txtAmount.setText(
                        model.getValueAt(row, 2).toString());

                txtPaymentDate.setText(
                        model.getValueAt(row, 3).toString());

                txtStatus.setText(
                        model.getValueAt(row, 4).toString());
            }
        });

        loadPayments();
    }

    private void addPayment() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "INSERT INTO payment VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtPaymentId.getText()));

            ps.setInt(2,
                    Integer.parseInt(txtStudentId.getText()));

            ps.setDouble(3,
                    Double.parseDouble(txtAmount.getText()));

            ps.setDate(4,
                    Date.valueOf(txtPaymentDate.getText()));

            ps.setString(5,
                    txtStatus.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Payment Added Successfully");

            loadPayments();

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void deletePayment() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "DELETE FROM payment WHERE Payment_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtPaymentId.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Payment Deleted Successfully");

            loadPayments();

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void searchPayment() {

        try {

            Connection con =
                    DBConnector.getConnection();

            String sql =
                    "SELECT * FROM payment WHERE Payment_ID=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1,
                    Integer.parseInt(txtPaymentId.getText()));

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                txtStudentId.setText(
                        String.valueOf(
                                rs.getInt("Student_ID")));

                txtAmount.setText(
                        String.valueOf(
                                rs.getDouble("Amount")));

                txtPaymentDate.setText(
                        rs.getDate(
                                "Payment_Date").toString());

                txtStatus.setText(
                        rs.getString(
                                "Payment_Status"));
            }
            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Payment Not Found");
            }

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }

    private void loadPayments() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnector.getConnection();

            Statement stmt =
                    con.createStatement();

            ResultSet rs =
                    stmt.executeQuery(
                            "SELECT * FROM payment");

            while (rs.next()) {

                model.addRow(new Object[] {

                        rs.getInt("Payment_ID"),
                        rs.getInt("Student_ID"),
                        rs.getDouble("Amount"),
                        rs.getDate("Payment_Date"),
                        rs.getString("Payment_Status")
                });
            }

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());
        }
    }
}