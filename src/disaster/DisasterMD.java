package disaster;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DisasterMD extends JFrame {

	JTextField txtLocation;
	JTextField txtAffected;

	JTextArea txtDescription;

	JComboBox<String> comboType;
	JComboBox<String> comboSeverity;

	JRadioButton rbPending;
	JRadioButton rbResolved;

	JButton btnAdd;
	JButton btnReset;
	JButton btnExit;
    public DisasterMD() {

        setTitle("Disaster Management Dashboard");
        setSize(500, 500);
        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitle = new JLabel("Disaster Management Dashboard");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setBounds(100, 20, 300, 30);
        add(lblTitle);

        JLabel lblLocation = new JLabel("Location:");
        lblLocation.setBounds(30, 70, 120, 25);
        add(lblLocation);

        txtLocation = new JTextField();
        txtLocation.setBounds(170, 70, 200, 25);
        add(txtLocation);

        JLabel lblAffected = new JLabel("Affected People:");
        lblAffected.setBounds(30, 110, 120, 25);
        add(lblAffected);

        txtAffected = new JTextField();
        txtAffected.setBounds(170, 110, 200, 25);
        add(txtAffected);

        JLabel lblType = new JLabel("Disaster Type:");
        lblType.setBounds(30, 150, 120, 25);
        add(lblType);

        String types[] = {
                "Select Type",
                "Flood",
                "Fire",
                "Earthquake",
                "Storm"
        };

        comboType = new JComboBox<>(types);
        comboType.setBounds(170, 150, 200, 25);
        add(comboType);

        JLabel lblSeverity = new JLabel("Severity:");
        lblSeverity.setBounds(30, 190, 120, 25);
        add(lblSeverity);

        String severity[] = {
                "Select Severity",
                "Low",
                "Medium",
                "High"
        };

        comboSeverity = new JComboBox<>(severity);
        comboSeverity.setBounds(170, 190, 200, 25);
        add(comboSeverity);

        JLabel lblStatus = new JLabel("Status:");
        lblStatus.setBounds(30, 230, 120, 25);
        add(lblStatus);

        rbPending = new JRadioButton("Pending");
        rbPending.setBounds(170, 230, 100, 25);
        add(rbPending);

        rbResolved = new JRadioButton("Resolved");
        rbResolved.setBounds(280, 230, 100, 25);
        add(rbResolved);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbPending);
        bg.add(rbResolved);

        JLabel lblDescription = new JLabel("Description:");
        lblDescription.setBounds(30, 270, 120, 25);
        add(lblDescription);

        txtDescription = new JTextArea();
        txtDescription.setBounds(170, 270, 200, 60);
        add(txtDescription);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(30, 370, 100, 30);
        add(btnAdd);

        btnReset = new JButton("Reset");
        btnReset.setBounds(180, 370, 100, 30);
        add(btnReset);

        btnExit = new JButton("Exit");
        btnExit.setBounds(330, 370, 100, 30);
        add(btnExit);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {

                    String location = txtLocation.getText().trim();
                    String affected = txtAffected.getText().trim();
                    String description = txtDescription.getText().trim();

                    if (location.isEmpty()) {
                        throw new Exception(
                                "Location field cannot be empty!");
                    }

                    if (!location.matches("[a-zA-Z ]+")) {
                        throw new Exception(
                                "Location must contain only alphabets!");
                    }

                    if (affected.isEmpty()) {
                        throw new Exception(
                                "Affected People field cannot be empty!");
                    }

                    if (!affected.matches("[0-9]+")) {
                        throw new Exception(
                                "Affected People must be numeric!");
                    }

                    int num = Integer.parseInt(affected);

                    if (num <= 0) {
                        throw new Exception(
                                "Affected People must be greater than 0!");
                    }

                    if (num > 100000) {
                        throw new Exception(
                                "Affected People value is too large!");
                    }

                    if (comboType.getSelectedIndex() == 0) {
                        throw new Exception(
                                "Please select Disaster Type!");
                    }

                    if (comboSeverity.getSelectedIndex() == 0) {
                        throw new Exception(
                                "Please select Severity!");
                    }

                    if (!rbPending.isSelected()
                            && !rbResolved.isSelected()) {

                        throw new Exception(
                                "Please select Status!");
                    }

                    if (description.isEmpty()) {
                        throw new Exception(
                                "Description field cannot be empty!");
                    }

                    if (description.length() < 5) {
                        throw new Exception(
                                "Description must contain at least 5 characters!");
                    }

                    JOptionPane.showMessageDialog(
                            null,
                            "Disaster Report Added Successfully!");

                }

                catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Affected People must be numeric!",
                            "Number Format Error",
                            JOptionPane.ERROR_MESSAGE);
                }

                catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            ex.getMessage(),
                            "Validation Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                txtLocation.setText("");
                txtAffected.setText("");
                txtDescription.setText("");

                comboType.setSelectedIndex(0);
                comboSeverity.setSelectedIndex(0);

                bg.clearSelection();
            }
        });

        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }
    public static boolean isAffectedValid(String affected) {

        if (affected == null || affected.isEmpty())
            return false;

        if (!affected.matches("[0-9]+"))
            return false;

        int num = Integer.parseInt(affected);

        return num > 0 && num <= 100000;
    }
    public static void main(String[] args) {
        new DisasterMD();
        
        
    }
}