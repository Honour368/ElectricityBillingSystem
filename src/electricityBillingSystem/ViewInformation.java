package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ViewInformation extends JFrame implements ActionListener {

    JButton cancel;
    String meter_no;

    ViewInformation(String meter_no) {
        this.meter_no = meter_no;

        setBounds(350, 150,850, 650);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("View Customer Information");
        heading.setBounds(250, 0, 500, 40);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 20));
        add(heading);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(70, 80, 100, 20);
        add(lblName);

        JLabel name = new JLabel("");
        name.setBounds(250, 80, 100, 20);
        add(name);

        JLabel lblMeterNo = new JLabel("Meter No");
        lblMeterNo.setBounds(70, 140, 100, 20);
        add(lblMeterNo);

        JLabel meterNo = new JLabel("");
        meterNo.setBounds(250, 140, 100, 20);
        add(meterNo);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setBounds(70, 200, 100, 20);
        add(lblAddress);

        JLabel address = new JLabel("");
        address.setBounds(250, 200, 100, 20);
        add(address);

        JLabel lblCity = new JLabel("City");
        lblCity.setBounds(70, 260, 100, 20);
        add(lblCity);

        JLabel city = new JLabel("");
        city.setBounds(250, 260, 100, 20);
        add(city);

        JLabel lblState = new JLabel("State");
        lblState.setBounds(500, 80, 100, 20);
        add(lblState);

        JLabel state = new JLabel("");
        state.setBounds(650, 80, 100, 20);
        add(state);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(500, 140, 100, 20);
        add(lblEmail);

        JLabel email = new JLabel("");
        email.setBounds(650, 140, 100, 20);
        add(email);

        JLabel lblPhone = new JLabel("Phone");
        lblPhone.setBounds(500, 200, 100, 20);
        add(lblPhone);

        JLabel phone = new JLabel("");
        phone.setBounds(650, 200, 100, 20);
        add(phone);

        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(350, 340, 100, 25);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/viewcustomer.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(20, 350, 600, 300);
        add(image);

        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery(String.format("select * from customer where meter_no = '%s'", meter_no));
            while (res.next()) {
                name.setText(res.getString("name"));
                address.setText(res.getString("address"));
                state.setText(res.getString("state"));
                city.setText(res.getString("city"));
                email.setText(res.getString("email"));
                phone.setText(res.getString("phone"));
                meterNo.setText(meter_no);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
//        setVisible(false);
        this.dispose();
    }

    static void main() {
        new ViewInformation("952820");
    }
}
