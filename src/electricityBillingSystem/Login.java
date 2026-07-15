package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField username;
    JPasswordField password;
    Choice role;
    JButton login, cancel, signup;

    Login() {
        super("Login Page");
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(300, 20, 100, 20);
        add(lblUsername);

        username = new JTextField();
        username.setBounds(400, 20, 150, 20);
        add(username);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(300, 60, 100, 20);
        add(lblPassword);

        password = new JPasswordField();
        password.setBounds(400, 60, 150, 20);
        add(password);

        JLabel lblRole = new JLabel("Login as");
        lblRole.setBounds(300, 100, 100, 20);
        add(lblRole);

        role = new Choice();
        role.add("Admin");
        role.add("Customer");
        role.setBounds(400, 100, 150, 20);
        add(role);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
        Image i2 = i1.getImage().getScaledInstance(16,16, Image.SCALE_DEFAULT);
        login = new JButton("Login", new ImageIcon(i2));
        login.setBounds(330, 160, 100, 20);
        login.addActionListener(this);
        add(login);

        ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("icon/cancel.jpg"));
        Image i4 = i3.getImage().getScaledInstance(16,16, Image.SCALE_DEFAULT);
        cancel = new JButton("Cancel", new ImageIcon(i4));
        cancel.setBounds(450, 160, 100, 20);
        cancel.addActionListener(this);
        add(cancel);

        ImageIcon i5 = new ImageIcon(ClassLoader.getSystemResource("icon/signup.png"));
        Image i6 = i5.getImage().getScaledInstance(16,16, Image.SCALE_DEFAULT);
        signup = new JButton("Sign up", new ImageIcon(i6));
        signup.setBounds(390, 200, 100, 20);
        signup.addActionListener(this);
        add(signup);

        ImageIcon i7 = new ImageIcon(ClassLoader.getSystemResource("icon/second.jpg"));
        Image i8 = i7.getImage().getScaledInstance(250,250, Image.SCALE_DEFAULT);
        ImageIcon i9 = new ImageIcon(i8);
        JLabel image = new JLabel(i9);
        image.setBounds(0, 0, 250, 250);
        add(image);

        setSize(640, 300);
        setLocation(400, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String sUsername = username.getText();
            String sPassword = String.valueOf(password.getPassword());
            String aType = role.getSelectedItem();

            try {
                Conn c = new Conn();
                String query = String.format("SELECT * FROM login WHERE username = '%s' AND password = '%s' AND user = '%s'",
                        sUsername, sPassword, aType);
                ResultSet res = c.s.executeQuery(query);
                if (res.next()) {
                    String meter_no = res.getString("meter_no");
                    setVisible(false);
                    new Project(aType, meter_no);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Login Details");
                    username.setText("");
                    password.setText("");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == signup) {
            setVisible(false);
            new Signup();
        } else if (ae.getSource() == cancel) {
            System.exit(0);
        }
    }

    static void main(String[] args) {
        new Login();
    }
}
