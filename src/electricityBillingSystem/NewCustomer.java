package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class NewCustomer extends JFrame implements ActionListener {

    JTextField tfname, tfAddress, tfState, tfCity, tfEmail, tfPhone;
    JButton next, cancel;
    JLabel lblMeter;

    NewCustomer() {
        setSize(700, 500);
        setLocation(400, 200);

        //Create background panel
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173, 216, 230));
        add(p);

        JLabel heading = new JLabel("New Customer");
        heading.setBounds(180, 10, 200, 20);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 24));
        p.add(heading);

        JLabel lblName = new JLabel("Customer Name");
        lblName.setBounds(100, 80, 100, 20);
        p.add(lblName);

        tfname = new JTextField();
        tfname.setBounds(240, 80, 200, 20);
        p.add(tfname);

        //Meter number
        JLabel lblMeterNo = new JLabel("Meter Number");
        lblMeterNo.setBounds(100, 120, 100, 20);
        p.add(lblMeterNo);

        lblMeter = new JLabel("");
        lblMeter.setBounds(240, 120, 100, 20);
        p.add(lblMeter);

        Random ran = new Random();
        long number = ran.nextLong() % 1000000;
        lblMeter.setText(String.valueOf(Math.abs(number)));

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(100, 160, 100, 20);
        p.add(lblAddress);

        tfAddress = new JTextField();
        tfAddress.setBounds(240, 160, 200, 20);
        p.add(tfAddress);

        JLabel lblState = new JLabel("State");
        lblState.setBounds(100, 200, 100, 20);
        p.add(lblState);

        tfState = new JTextField();
        tfState.setBounds(240, 200, 200, 20);
        p.add(tfState);

        JLabel lblCity = new JLabel("City");
        lblCity.setBounds(100, 240, 100, 20);
        p.add(lblCity);

        tfCity = new JTextField();
        tfCity.setBounds(240, 240, 200, 20);
        p.add(tfCity);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(100, 280, 100, 20);
        p.add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(240, 280, 200, 20);
        p.add(tfEmail);

        JLabel lblPhone = new JLabel("Phone Number");
        lblPhone.setBounds(100, 320, 100, 20);
        p.add(lblPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(240, 320, 200, 20);
        p.add(tfPhone);

        next = new JButton("Next");
        next.setBounds(120, 390, 100, 25);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        p.add(next);

        cancel = new JButton("Cancel");
        cancel.setBounds(250, 390, 100, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        p.add(cancel);

        setLayout(new BorderLayout());
        add(p, "Center");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/hicon1.jpg"));
        Image i2 = i1.getImage().getScaledInstance(150, 300, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        add(image, "West");

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            String name = tfname.getText();
            String meter = lblMeter.getText();
            String address = tfAddress.getText();
            String city = tfCity.getText();
            String state = tfState.getText();
            String email = tfEmail.getText();
            String phone = tfPhone.getText();

            String query1 = String.format("INSERT INTO customer VALUES ('%s', '%s', '%s', '%s', '%s', '%s', '%s')", name, meter, address, city, state, email, phone);
            String query2 = String.format("INSERT INTO login VALUES ('%s', '', '%s', '', '')", meter, name);

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null,"Customer Details Added Successfully");
                setVisible(false);
                new MeterInfo(meter);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    static void main(String[] args) {
        new NewCustomer();
    }
}
