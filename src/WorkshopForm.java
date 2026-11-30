import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class WorkshopForm extends JFrame implements ActionListener {

    JTextField txtName;
    JComboBox<String> cmbWorkshop;
    JRadioButton rbMorning, rbAfternoon;
    ButtonGroup group;
    JCheckBox chkKit;
    JLabel lblTotal, lblWarning;
    JTextArea txtSummary;
    JButton btnConfirm, btnClear;

    public WorkshopForm() {
        setTitle("Workshop registration");
        setSize(700, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Participant name");
        l1.setBounds(20, 20, 150, 20);
        add(l1);

        txtName = new JTextField();
        txtName.setBounds(20, 45, 180, 25);
        add(txtName);

        JLabel l2 = new JLabel("Workshop");
        l2.setBounds(20, 80, 150, 20);
        add(l2);

        String[] workshops = {"Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        cmbWorkshop = new JComboBox<>(workshops);
        cmbWorkshop.setSelectedIndex(-1);
        cmbWorkshop.setBounds(20, 105, 180, 25);
        add(cmbWorkshop);

        JLabel l3 = new JLabel("Session");
        l3.setBounds(240, 20, 150, 20);
        add(l3);

        rbMorning = new JRadioButton("Morning");
        rbMorning.setBounds(240, 45, 90, 25);
        add(rbMorning);

        rbAfternoon = new JRadioButton("Afternoon");
        rbAfternoon.setBounds(330, 45, 100, 25);
        add(rbAfternoon);

        group = new ButtonGroup();
        group.add(rbMorning);
        group.add(rbAfternoon);

        JLabel l4 = new JLabel("Optional materials");
        l4.setBounds(240, 80, 150, 20);
        add(l4);

        chkKit = new JCheckBox("Materials kit (+30 TL)");
        chkKit.setBounds(240, 105, 180, 25);
        add(chkKit);

        JLabel l5 = new JLabel("Total fee");
        l5.setBounds(240, 140, 70, 25);
        add(l5);

        lblTotal = new JLabel("0 TL");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setBounds(320, 140, 100, 25);
        add(lblTotal);

        btnConfirm = new JButton("Confirm");
        btnConfirm.setBounds(240, 175, 90, 25);
        add(btnConfirm);

        btnClear = new JButton("Clear");
        btnClear.setBounds(340, 175, 80, 25);
        add(btnClear);

        JLabel l6 = new JLabel("Registration summary");
        l6.setBounds(460, 20, 200, 20);
        add(l6);

        txtSummary = new JTextArea();
        txtSummary.setEditable(false);
        txtSummary.setBounds(460, 45, 200, 155);
        add(txtSummary);

        lblWarning = new JLabel("");
        lblWarning.setForeground(Color.RED);
        lblWarning.setBounds(20, 220, 400, 25);
        add(lblWarning);

        cmbWorkshop.addActionListener(this);
        chkKit.addActionListener(this);
        btnConfirm.addActionListener(this);
        btnClear.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cmbWorkshop || e.getSource() == chkKit) {
            lblTotal.setText(getTotal() + " TL");
        }

        if (e.getSource() == btnConfirm) {
            String name = txtName.getText().trim();

            if (name.equals("")) {
                lblWarning.setText("Enter the participant name.");
            } else if (cmbWorkshop.getSelectedIndex() == -1) {
                lblWarning.setText("Select a workshop.");
            } else if (!rbMorning.isSelected() && !rbAfternoon.isSelected()) {
                lblWarning.setText("Select a session.");
            } else {
                lblWarning.setText("");

                String workshop = "";
                if (cmbWorkshop.getSelectedIndex() == 0) {
                    workshop = "Robotics";
                } else if (cmbWorkshop.getSelectedIndex() == 1) {
                    workshop = "Design";
                } else {
                    workshop = "Coding";
                }

                String session = "Afternoon";
                if (rbMorning.isSelected()) {
                    session = "Morning";
                }

                String kit = "No";
                if (chkKit.isSelected()) {
                    kit = "Yes";
                }

                txtSummary.setText("Name: " + name + "\n"
                        + "Workshop: " + workshop + "\n"
                        + "Session: " + session + "\n"
                        + "Materials kit: " + kit + "\n"
                        + "Total fee: " + getTotal() + " TL");
            }
        }

        if (e.getSource() == btnClear) {
            txtName.setText("");
            cmbWorkshop.setSelectedIndex(-1);
            group.clearSelection();
            chkKit.setSelected(false);
            lblWarning.setText("");
            txtSummary.setText("");
            lblTotal.setText("0 TL");
        }
    }

    int getTotal() {
        int total = 0;

        if (cmbWorkshop.getSelectedIndex() == 0) {
            total = 150;
        } else if (cmbWorkshop.getSelectedIndex() == 1) {
            total = 100;
        } else if (cmbWorkshop.getSelectedIndex() == 2) {
            total = 120;
        } else {
            return 0;
        }

        if (chkKit.isSelected()) {
            total = total + 30;
        }
        return total;
    }

    public static void main(String[] args) {
        new WorkshopForm().setVisible(true);
    }
}
