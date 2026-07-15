package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class MeterInfo extends JFrame implements ActionListener {
    JButton next, cancel;
    JLabel lblMeter, tfDays, tfNote;
    Choice tfMeterLocation, tfMeterType, tfPhaseCode, tfBillType;
    String meterNo;

    MeterInfo(String meterNo) {
        this.meterNo = meterNo;
        setSize(700, 500);
        setLocation(400, 200);

        //Create background panel
        JPanel p = new JPanel();
        p.setLayout(null);
        p.setBackground(new Color(173, 216, 230));
        add(p);

        JLabel heading = new JLabel("Meter Information");
        heading.setBounds(180, 10, 200, 20);
        heading.setFont(new Font("Tahoma", Font.PLAIN, 24));
        p.add(heading);

        JLabel lblMeterNo = new JLabel("Meter Number");
        lblMeterNo.setBounds(100, 80, 100, 20);
        p.add(lblMeterNo);

        lblMeter = new JLabel(meterNo);
        lblMeter.setBounds(240, 80, 100, 20);
        p.add(lblMeter);

        JLabel lblMeterLocation = new JLabel("Meter Location");
        lblMeterLocation.setBounds(100, 120, 100, 20);
        p.add(lblMeterLocation);

        tfMeterLocation = new Choice();
        tfMeterLocation.add("Outside");
        tfMeterLocation.add("Inside");
        tfMeterLocation.setBounds(240, 120, 200, 20);
        p.add(tfMeterLocation);

        JLabel lblMeterType = new JLabel("Meter Type");
        lblMeterType.setBounds(100, 160, 100, 20);
        p.add(lblMeterType);

        tfMeterType = new Choice();
        tfMeterType.add("Electric Meter");
        tfMeterType.add("Smart Meter");
        tfMeterType.add("Solar Meter");
        tfMeterType.setBounds(240, 160, 200, 20);
        p.add(tfMeterType);

        JLabel lblPhaseCode = new JLabel("Phase Code");
        lblPhaseCode.setBounds(100, 200, 100, 20);
        p.add(lblPhaseCode);

        tfPhaseCode = new Choice();
        tfPhaseCode.add("011");
        tfPhaseCode.add("022");
        tfPhaseCode.add("033");
        tfPhaseCode.add("044");
        tfPhaseCode.add("055");
        tfPhaseCode.add("066");
        tfPhaseCode.add("077");
        tfPhaseCode.add("088");
        tfPhaseCode.add("099");
        tfPhaseCode.setBounds(240, 200, 200, 20);
        p.add(tfPhaseCode);

        JLabel lblBillType = new JLabel("Bill Type");
        lblBillType.setBounds(100, 240, 100, 20);
        p.add(lblBillType);

        tfBillType = new Choice();
        tfBillType.add("Normal");
        tfBillType.add("Industrial");
        tfBillType.setBounds(240, 240, 200, 20);
        p.add(tfBillType);

        JLabel lblDays = new JLabel("Days");
        lblDays.setBounds(100, 280, 100, 20);
        p.add(lblDays);

        tfDays = new JLabel("30 Days");
        tfDays.setBounds(240, 280, 200, 20);
        p.add(tfDays);

        JLabel lblNote = new JLabel("Note");
        lblNote.setBounds(100, 320, 100, 20);
        p.add(lblNote);

        String noteText = String.format("By default, Bill is calculated for %s days only", tfDays.getText().substring(0, 2));
        tfNote = new JLabel(noteText);
        tfNote.setBounds(240, 320, 300, 20);
        p.add(tfNote);

        next = new JButton("Submit");
        next.setBounds(250, 390, 100, 25);
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        p.add(next);

//        cancel = new JButton("Cancel");
//        cancel.setBounds(250, 390, 100, 25);
//        cancel.setBackground(Color.BLACK);
//        cancel.setForeground(Color.WHITE);
//        cancel.addActionListener(this);
//        p.add(cancel);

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
            String meter = meterNo;
            String location = tfMeterLocation.getSelectedItem();
            String type = tfMeterType.getSelectedItem();
            String code = tfPhaseCode.getSelectedItem();
            String billType = tfBillType.getSelectedItem();
            String days = "30";

            String query = String.format("INSERT INTO meter_info VALUES ('%s', '%s', '%s', '%s', '%s', '%s')",
                    meter, location, type, code, billType, days);

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null,"Meter Information Added Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    static void main(String[] args) {
        new MeterInfo("123456");
    }

}
