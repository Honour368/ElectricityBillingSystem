package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateInformation extends JFrame implements ActionListener {

    String meter_no;
    JTextField tfAddress, tfCity, tfState, tfEmail, tfPhone;
    JButton update, cancel;

    UpdateInformation(String meter_no) {
        this.meter_no = meter_no;
        setBounds(300, 150, 1050, 450);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Update Customer Information");
        heading.setBounds(110, 0, 400, 30);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(heading);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(30, 70, 200, 20);
        add(lblName);

        JLabel name = new JLabel("");
        name.setBounds(230, 70, 200, 20);
        add(name);

        JLabel lblMeterNo = new JLabel("Meter No");
        lblMeterNo.setBounds(30, 110, 100, 20);
        add(lblMeterNo);

        JLabel meterNo = new JLabel("");
        meterNo.setBounds(230, 110, 100, 20);
        add(meterNo);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(30, 150, 100, 20);
        add(lblAddress);

        tfAddress = new JTextField();
        tfAddress.setBounds(230, 150, 200, 20);
        add(tfAddress);

        JLabel lblCity = new JLabel("City");
        lblCity.setBounds(30, 190, 100, 20);
        add(lblCity);

        tfCity = new JTextField();
        tfCity.setBounds(230, 190, 200, 20);
        add(tfCity);

        JLabel lblState = new JLabel("State");
        lblState.setBounds(30, 230, 100, 20);
        add(lblState);

        tfState = new JTextField();
        tfState.setBounds(230, 230, 200, 20);
        add(tfState);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(30, 270, 100, 20);
        add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(230, 270, 200, 20);
        add(tfEmail);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(30, 310, 100, 20);
        add(lblPhone);

        tfPhone = new JTextField();
        tfPhone.setBounds(230, 310, 200, 20);
        add(tfPhone);

        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery(String.format("select * from customer where meter_no = '%s'", meter_no));
            while (res.next()) {
                name.setText(res.getString("name"));
                tfAddress.setText(res.getString("address"));
                tfState.setText(res.getString("state"));
                tfCity.setText(res.getString("city"));
                tfEmail.setText(res.getString("email"));
                tfPhone.setText(res.getString("phone"));
                meterNo.setText(meter_no);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        update = new JButton("Update");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setBounds(70, 360, 100, 25);
        update.addActionListener(this);
        add(update);

        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(230, 360, 100, 25);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/update.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(550, 50, 400, 300);
        add(image);

        setVisible(true);
    }

    public void actionPerformed (ActionEvent ae) {
        if (ae.getSource() == update) {
            String address = tfAddress.getText();
            String city = tfCity.getText();
            String state = tfState.getText();
            String email = tfEmail.getText();
            String phone = tfPhone.getText();

            try {
                Conn c = new Conn();
                String query = String.format("update customer set address = '%s', city = '%s', state = '%s', email = '%s', phone = '%s' where meter_no = '%s'",
                        address, city, state, email, phone, meter_no);
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Customer Information Updated Successfully");
                this.dispose();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel ) {
            this.dispose();
        }
    }

    static void main(String[] args) {
        new UpdateInformation("952820");
    }
}
