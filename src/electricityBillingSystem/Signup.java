package electricityBillingSystem;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Signup extends JFrame implements ActionListener{
    Choice accountType;
    JTextField username, name, meter;
    JPasswordField password;
    JButton create, back;

    Signup() {
        super("Sign up");
        setLayout(null);
        setBounds(450, 150, 700, 400);
        getContentPane().setBackground(Color.WHITE);

        JPanel panel = new JPanel();
        panel.setBounds(30, 30, 650, 300);
        panel.setBorder(new TitledBorder(new LineBorder(new Color(173,216,230), 2), "Create Account",
                TitledBorder.LEADING, TitledBorder.TOP, null, new Color(172, 216, 230)));
        panel.setBackground(Color.WHITE);
        panel.setLayout(null);
        panel.setForeground(new Color(34, 139, 34));
        add(panel);

        JLabel heading = new JLabel("Create Account As");
        heading.setBounds(100, 50, 140, 20);
        heading.setForeground(Color.GRAY);
        heading.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(heading);

        accountType = new Choice();
        accountType.add("Admin");
        accountType.add("Customer");
        accountType.setBounds(260, 50, 150, 20);
        panel.add(accountType);

        JLabel lblMeter = new JLabel("Meter Number");
        lblMeter.setBounds(100, 90, 140, 20);
        lblMeter.setForeground(Color.GRAY);
        lblMeter.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblMeter.setVisible(false);
        panel.add(lblMeter);

        meter = new JTextField();
        meter.setBounds(260, 90, 150, 20);
        meter.setVisible(false);
        panel.add(meter);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(100, 130, 140, 20);
        lblUsername.setForeground(Color.GRAY);
        lblUsername.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblUsername);

        username = new JTextField();
        username.setBounds(260, 130, 150, 20);
        panel.add(username);

        JLabel lblName = new JLabel("Name");
        lblName.setBounds(100, 170, 140, 20);
        lblName.setForeground(Color.GRAY);
        lblName.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblName);

        name = new JTextField();
        name.setBounds(260, 170, 150, 20);
        panel.add(name);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(100, 210, 140, 20);
        lblPassword.setForeground(Color.GRAY);
        lblPassword.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(lblPassword);

        password = new JPasswordField();
        password.setBounds(260, 210, 150, 20);
        panel.add(password);

        accountType.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent ae) {
                String user = accountType.getSelectedItem();
                if (user.equals("Customer")) {
                    lblMeter.setVisible(true);
                    meter.setVisible(true);
                    name.setEditable(false);
                } else {
                    lblMeter.setVisible(false);
                    meter.setVisible(false);
                    name.setEditable(true);
                }
            }
        });

        meter.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent fe) {

            }

            @Override
            public void focusLost(FocusEvent fe) {
                try{
                    Conn c = new Conn();
                    ResultSet res = c.s.executeQuery(String.format("select * from login where meter_no = '%s'", meter.getText()));
                    while (res.next()){
                        name.setText(res.getString("name"));
                        username.setText(res.getString("username"));
                    }
                } catch (Exception e){
                    e.printStackTrace();
                }
            }
        });

        create = new JButton("Create");
        create.setBounds(140, 260, 120, 25);
        create.setBackground(Color.BLACK);
        create.setForeground(Color.WHITE);
        create.addActionListener(this);
        panel.add(create);

        back = new JButton("Back");
        back.setBounds(300, 260, 120, 25);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/signupImage.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(415, 30, 250, 250);
        panel.add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == create) {
            String aType = accountType.getSelectedItem();
            String sUsername = username.getText();
            String sName = name.getText();
            String sPassword = String.valueOf(password.getPassword());
            String sMeter = meter.getText();
            try {
                Conn c = new Conn();
                String query = null;
                if (aType.equals("Admin")) {
                    query = String.format("INSERT INTO login VALUES ('%s', '%s', '%s', '%s', '%s')",
                            sMeter, sUsername, sName, sPassword, aType);
                } else if (aType.equals("Customer")) {
                    query = String.format("update login set username = '%s', password = '%s', user = '%s' where meter_no = '%s'",
                            sUsername, sPassword, aType, sMeter);
                }
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Account Created Successfully");
                setVisible(false);
                new Login();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Login();
        }
    }

    static void main(String[] args) {
        new Signup();
    }
}
