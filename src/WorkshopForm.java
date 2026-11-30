import java.awt.*;
import javax.swing.*;

public class WorkshopForm extends JFrame {

    JTextField txtName;
    JComboBox<String> cmbWorkshop;
    JRadioButton rbMorning, rbAfternoon;
    ButtonGroup sessionGroup;
    JCheckBox chkKit;
    JLabel lblTotal, lblWarning;
    JTextArea txtSummary;
    JButton btnConfirm, btnClear;

    public WorkshopForm() {
        setTitle("Workshop registration");
        setSize(720, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // sol taraf - isim ve workshop
        JPanel leftPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        txtName = new JTextField();
        String[] items = {"Robotics - 150 TL", "Design - 100 TL", "Coding - 120 TL"};
        cmbWorkshop = new JComboBox<>(items);
        cmbWorkshop.setSelectedIndex(-1); // baslangicta secili olmasin

        leftPanel.add(new JLabel("Participant name"));
        leftPanel.add(txtName);
        leftPanel.add(new JLabel("Workshop"));
        leftPanel.add(cmbWorkshop);

        // orta - session, kit, toplam ucret, butonlar
        JPanel midPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        rbMorning = new JRadioButton("Morning");
        rbAfternoon = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(rbMorning);
        sessionGroup.add(rbAfternoon);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        radioPanel.add(rbMorning);
        radioPanel.add(rbAfternoon);

        chkKit = new JCheckBox("Materials kit (+30 TL)");

        lblTotal = new JLabel("0 TL");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        totalPanel.add(new JLabel("Total fee"));
        totalPanel.add(lblTotal);

        btnConfirm = new JButton("Confirm");
        btnClear = new JButton("Clear");
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnPanel.add(btnConfirm);
        btnPanel.add(btnClear);

        midPanel.add(new JLabel("Session"));
        midPanel.add(radioPanel);
        midPanel.add(new JLabel("Optional materials"));
        midPanel.add(chkKit);
        midPanel.add(totalPanel);
        midPanel.add(btnPanel);

        // sag - ozet
        JPanel rightPanel = new JPanel(new BorderLayout());
        txtSummary = new JTextArea();
        txtSummary.setEditable(false);
        rightPanel.add(new JLabel("Registration summary"), BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(txtSummary), BorderLayout.CENTER);

        JPanel center = new JPanel(new GridLayout(1, 3, 15, 0));
        center.add(leftPanel);
        center.add(midPanel);
        center.add(rightPanel);

        // uyari labeli en altta
        lblWarning = new JLabel(" ");
        lblWarning.setForeground(Color.RED);

        add(center, BorderLayout.CENTER);
        add(lblWarning, BorderLayout.SOUTH);

        // eventler
        cmbWorkshop.addActionListener(e -> updateTotal());
        chkKit.addActionListener(e -> updateTotal());
        btnConfirm.addActionListener(e -> confirm());
        btnClear.addActionListener(e -> clear());
    }

    int getPrice() {
        int index = cmbWorkshop.getSelectedIndex();
        int price = 0;

        if (index == 0) {
            price = 150;
        } else if (index == 1) {
            price = 100;
        } else if (index == 2) {
            price = 120;
        } else {
            return 0; // workshop secilmediyse 0
        }

        if (chkKit.isSelected()) {
            price = price + 30;
        }
        return price;
    }

    void updateTotal() {
        lblTotal.setText(getPrice() + " TL");
    }

    void confirm() {
        String name = txtName.getText().trim();

        if (name.equals("")) {
            lblWarning.setText("Enter the participant name.");
            return;
        }
        if (cmbWorkshop.getSelectedIndex() == -1) {
            lblWarning.setText("Select a workshop.");
            return;
        }
        if (!rbMorning.isSelected() && !rbAfternoon.isSelected()) {
            lblWarning.setText("Select a session.");
            return;
        }

        lblWarning.setText(" ");

        String workshop = "";
        if (cmbWorkshop.getSelectedIndex() == 0) workshop = "Robotics";
        else if (cmbWorkshop.getSelectedIndex() == 1) workshop = "Design";
        else workshop = "Coding";

        String session;
        if (rbMorning.isSelected()) {
            session = "Morning";
        } else {
            session = "Afternoon";
        }

        String kit = chkKit.isSelected() ? "Yes" : "No";

        txtSummary.setText("Name: " + name
                + "\nWorkshop: " + workshop
                + "\nSession: " + session
                + "\nMaterials kit: " + kit
                + "\nTotal fee: " + getPrice() + " TL");
    }

    void clear() {
        txtName.setText("");
        cmbWorkshop.setSelectedIndex(-1);
        sessionGroup.clearSelection();
        chkKit.setSelected(false);
        lblWarning.setText(" ");
        txtSummary.setText("");
        lblTotal.setText("0 TL");
    }

    public static void main(String[] args) {
        new WorkshopForm().setVisible(true);
    }
}
