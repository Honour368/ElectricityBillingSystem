package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class PayBill extends JFrame implements ActionListener {

    Choice cMonth;
    String meterNo;
    JButton pay, back;

    PayBill(String meterNo) {
        this.meterNo = meterNo;
        setLayout(null);
        setBounds(300, 150, 900, 600);

        JLabel heading = new JLabel("Electricity Bill");
        heading.setFont(new Font("Tahoma", Font.BOLD, 24));
        heading.setBounds(120, 5, 400,30);
        add(heading);

        JLabel lblMeterNumber = new JLabel("Meter Number");
        lblMeterNumber.setBounds(35, 80, 200,20);
        add(lblMeterNumber);

        JLabel labelMeterNumber = new JLabel("");
        labelMeterNumber.setBounds(300, 80, 200,20);
        add(labelMeterNumber);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(35, 140, 200,20);
        add(lblName);

        JLabel labelName = new JLabel("");
        labelName.setBounds(300, 140, 200,20);
        add(labelName);

        JLabel lblMonth = new JLabel("Month");
        lblMonth.setBounds(35, 200, 200,20);
        add(lblMonth);

        cMonth = new Choice();
        cMonth.setBounds(300, 200, 200, 20);
        cMonth.add("January");
        cMonth.add("February");
        cMonth.add("March");
        cMonth.add("April");
        cMonth.add("May");
        cMonth.add("June");
        cMonth.add("July");
        cMonth.add("August");
        cMonth.add("September");
        add(cMonth);

        JLabel lblUnits = new JLabel("Units");
        lblUnits.setBounds(35, 260, 200,20);
        add(lblUnits);

        JLabel labelUnits = new JLabel("");
        labelUnits.setBounds(300, 260, 200,20);
        add(labelUnits);

        JLabel lblTotalBill = new JLabel("Units");
        lblTotalBill.setBounds(35, 320, 200,20);
        add(lblTotalBill);

        JLabel labelTotalBill = new JLabel("");
        labelTotalBill.setBounds(300, 320, 200,20);
        add(labelTotalBill);

        JLabel lblStatus= new JLabel("Status");
        lblStatus.setBounds(35, 380, 200,20);
        add(lblStatus);

        JLabel labelStatus = new JLabel("");
        labelStatus.setBounds(300, 380, 200,20);
        labelStatus.setForeground(Color.RED);
        add(labelStatus);

        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery(String.format("select * from customer where meter_no = '%s'", meterNo));
            while (res.next()) {
                labelName.setText(res.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        cMonth.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try {
                    Conn c  = new Conn();
                    ResultSet res = c.s.executeQuery(String.format("select * from bill where meter_no = '%s' and month = '%s'", meterNo, cMonth.getSelectedItem()));
                    while (res.next()) {
                        labelMeterNumber.setText(res.getString("meter_no"));
                        labelUnits.setText(res.getString("units"));
                        labelTotalBill.setText(res.getString("totalbill"));
                        labelStatus.setText(res.getString("status"));
                    }
                } catch (Exception ee) {
                    ee.printStackTrace();
                }
            }
        });

        pay = new JButton("Pay");
        pay.setBackground(Color.BLACK);
        pay.setForeground(Color.WHITE);
        pay.setBounds(100, 460, 100, 25);
        pay.addActionListener(this);
        add(pay);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(230, 460, 100, 25);
        back.addActionListener(this);
        add(back);

        getContentPane().setBackground(Color.WHITE);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/bill.png"));
        Image i2 = i1.getImage().getScaledInstance(600, 300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 120, 600, 300);
        add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == pay) {
            try {
                Conn c = new Conn();
                c.s.executeUpdate(String.format("update bill set status = 'Paid' where  meter_no = '%s' and month = '%s'", meterNo, cMonth.getSelectedItem()));
                JOptionPane.showMessageDialog(null, "Payment Made Successfully");
                setVisible(false);
                new Paytm(meterNo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    static void main() {
        new PayBill("454021");
    }

}
