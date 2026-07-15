package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.*;

public class CalculateBill extends JFrame implements ActionListener, ItemListener {
    JTextField tfUnitsConsumed;
    JButton submit, cancel;
    JLabel lblMeter, tfName, tfAddress;
    Choice meterNo, tfMonth;

    CalculateBill() {
        setSize(700, 500);
        setLocation(400, 200);

        //Create background panel
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173, 216, 230));
        add(p);

        JLabel heading = new JLabel("Calculate Electricity Bill");
        heading.setBounds(180, 10, 300, 30);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 24));
        p.add(heading);

        JLabel lblMeterNo = new JLabel("Meter No");
        lblMeterNo.setBounds(100, 80, 100, 20);
        p.add(lblMeterNo);
        
        meterNo = new Choice();
        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery("SELECT * FROM customer");
            while (res.next()){
                meterNo.add(res.getString("meter_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        meterNo.add("12345"); //add meter no to this later
        meterNo.setBounds(240, 80, 200, 20);
        p.add(meterNo);

        //Meter number
        JLabel lblName = new JLabel("Name");
        lblName.setBounds(100, 120, 100, 20);
        p.add(lblName);

        tfName = new JLabel("");
        tfName.setBounds(240, 120, 100, 20);
        p.add(tfName);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(100, 160, 100, 20);
        p.add(lblAddress);

        tfAddress = new JLabel("");
        tfAddress.setBounds(240, 160, 200, 20);
        p.add(tfAddress);

        getDetails();
        meterNo.addItemListener(this);

        JLabel lblUnitsConsumed = new JLabel("Units Consumed");
        lblUnitsConsumed.setBounds(100, 200, 100, 20);
        p.add(lblUnitsConsumed);

        tfUnitsConsumed = new JTextField();
        tfUnitsConsumed.setBounds(240, 200, 200, 20);
        p.add(tfUnitsConsumed);

        JLabel lblMonth = new JLabel("Month");
        lblMonth.setBounds(100, 240, 100, 20);
        p.add(lblMonth);

        tfMonth = new Choice();
        tfMonth.add("January");
        tfMonth.add("February");
        tfMonth.add("March");
        tfMonth.add("April");
        tfMonth.add("May");
        tfMonth.add("June");
        tfMonth.add("July");
        tfMonth.add("August");
        tfMonth.add("September");
        tfMonth.setBounds(240, 240, 200, 20);
        p.add(tfMonth);

        submit = new JButton("Submit");
        submit.setBounds(120, 390, 100, 25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        p.add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(250, 390, 100, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        p.add(cancel);

        setLayout(new BorderLayout());
        add(p, "Center");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/hicon2.jpg"));
        Image i2 = i1.getImage().getScaledInstance(150, 300, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        add(image, "West");

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
    }

    public void itemStateChanged(ItemEvent ie) {
        getDetails();
    }

    public void getDetails() {
        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery(String.format("select * from customer where meter_no = '%s'", meterNo.getSelectedItem()));
            while (res.next()) {
                tfName.setText(res.getString("name"));
                tfAddress.setText(res.getString("address"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String meter = meterNo.getSelectedItem();
            String units = tfUnitsConsumed.getText();
            String month = tfMonth.getSelectedItem();

            //costPerUnit 9, meterRent 47, serviceCharge 22, serviceTax 57, swacch_bharat_cess 6, fixedTax 18
            int totalBill = (Integer.parseInt(units) * 9) + 47 + 22 + 57 + 6 + 18;

            String query2 = String.format("INSERT INTO bill VALUES ('%s', '%s', '%s', '%s','Not Paid')", meter, month, units, totalBill);

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query2);
                JOptionPane.showMessageDialog(null,"Customer Bill Updated Successfully");
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }


    static void main(String[] args) {
        new CalculateBill();
    }
}
