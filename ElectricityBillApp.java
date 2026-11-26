import javax.swing.*;
import java.awt.event.*;

// Simple OOP Class for Bill Calculation
class Bill {
    String name;
    int units;

    Bill(String n, int u) {
        name = n;
        units = u;
    }

    double calculate() {
        if (units <= 100) {
            return units * 5;
        } else {
            return (100 * 5) + ((units - 100) * 8);
        }
    }
}

// Main GUI Class
public class ElectricityBillApp extends JFrame implements ActionListener {
    JTextField tName, tUnits;
    JButton btnCalc;
    JLabel lblResult;

    ElectricityBillApp() {
        setTitle("Electricity Bill Calculator");
        setSize(350, 280);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Customer Name:");
        l1.setBounds(30, 30, 120, 25);
        add(l1);

        tName = new JTextField();
        tName.setBounds(150, 30, 140, 25);
        add(tName);

        JLabel l2 = new JLabel("Units Consumed:");
        l2.setBounds(30, 70, 120, 25);
        add(l2);

        tUnits = new JTextField();
        tUnits.setBounds(150, 70, 140, 25);
        add(tUnits);

        btnCalc = new JButton("Calculate Bill");
        btnCalc.setBounds(90, 120, 140, 30);
        btnCalc.addActionListener(this);
        add(btnCalc);

        lblResult = new JLabel("Total Bill: Rs. 0.0");
        lblResult.setBounds(30, 175, 280, 30);
        add(lblResult);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = tName.getText();
        int units = Integer.parseInt(tUnits.getText());

        Bill b = new Bill(name, units);
        double amount = b.calculate();

        lblResult.setText("Hello " + name + ", Total Bill: Rs. " + amount);
    }

    public static void main(String[] args) {
        new ElectricityBillApp();
    }
}