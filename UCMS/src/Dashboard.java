import javax.swing.*;

public class Dashboard extends JFrame {

    JButton btnStudent;
    JButton btnClub;
    JButton btnAdvisor;
    JButton btnEvent;
    JButton btnMembership;
    JButton btnPayment;
    JButton btnExit;

    JPanel contentPanel;

    public Dashboard() {

        setTitle("University Club Management System");
        setSize(1200,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        JLabel title = new JLabel(
                "UNIVERSITY CLUB MANAGEMENT SYSTEM"
        );

        title.setBounds(350,20,500,40);
        title.setFont(
                new java.awt.Font("Arial",
                java.awt.Font.BOLD,
                24)
        );

        add(title);

        btnStudent = new JButton("Student Management");
        btnStudent.setBounds(20,100,220,50);
        add(btnStudent);

        btnClub = new JButton("Club Management");
        btnClub.setBounds(20,170,220,50);
        add(btnClub);

        btnAdvisor = new JButton("Advisor Management");
        btnAdvisor.setBounds(20,240,220,50);
        add(btnAdvisor);

        btnEvent = new JButton("Event Management");
        btnEvent.setBounds(20,310,220,50);
        add(btnEvent);

        btnMembership = new JButton("Membership Management");
        btnMembership.setBounds(20,380,220,50);
        add(btnMembership);

        btnPayment = new JButton("Payment Management");
        btnPayment.setBounds(20,450,220,50);
        add(btnPayment);

        btnExit = new JButton("Exit");
        btnExit.setBounds(20,520,220,50);
        add(btnExit);

        contentPanel = new JPanel();

        contentPanel.setLayout(null);

        contentPanel.setBounds(
                270,
                100,
                900,
                520
        );

        add(contentPanel);

        btnStudent.addActionListener(
                e -> showStudentPanel()
        );

        btnClub.addActionListener(
                e -> showClubPanel()
        );

        btnAdvisor.addActionListener(
                e -> showAdvisorPanel()
        );

        btnEvent.addActionListener(
                e -> showEventPanel()
        );

        btnMembership.addActionListener(
                e -> showMembershipPanel()
        );

        btnPayment.addActionListener(
                e -> showPaymentPanel()
        );

        btnExit.addActionListener(
                e -> System.exit(0)
        );

        setVisible(true);
    }

    private void clearPanel() {

        contentPanel.removeAll();

        contentPanel.repaint();

        contentPanel.revalidate();
    }

    private void showStudentPanel() {

        contentPanel.removeAll();

        StudentForm studentForm = new StudentForm();

        studentForm.setBounds(0,0,900,550);

        contentPanel.add(studentForm);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void showClubPanel() {

        clearPanel();

        contentPanel.add(
                new ClubForm()
        );

        contentPanel.repaint();
    }

    private void showAdvisorPanel() {

        clearPanel();

        contentPanel.add(
                new AdvisorForm()
        );

        contentPanel.repaint();
    }

    private void showEventPanel() {

        clearPanel();

        contentPanel.add(
                new EventForm()
        );

        contentPanel.repaint();
    }

    private void showMembershipPanel() {

        clearPanel();

        contentPanel.add(
                new MembershipForm()
        );

        contentPanel.repaint();
    }

    private void showPaymentPanel() {

        clearPanel();

        contentPanel.add(
                new PaymentForm()
        );

        contentPanel.repaint();
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}