package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class GenerateBill extends JFrame implements ActionListener {
    Choice cMonth;
    String meterNo;
    JTextArea area;

    GenerateBill(String meterNo) {
        this.meterNo = meterNo;
        setSize(500, 800);
        setLocation(550, 30);

        setLayout(new BorderLayout());

        JPanel panel = new JPanel();

        JLabel heading = new JLabel("Generate Bill");
        JLabel meterNumber = new JLabel(meterNo);

        cMonth = new Choice();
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

        area = new JTextArea(50, 15);
        area.setText("\n\n\t-------Click on the-------\n\t Generate Bill Button to get\n\tthe bill of the Selected Month");
        area.setFont(new Font("Senserif", Font.ITALIC, 18));

        JScrollPane pane = new JScrollPane(area);

        JButton bill = new JButton("Generate Bill");
        bill.addActionListener(this);

        panel.add(heading);
        panel.add(meterNumber);
        panel.add(cMonth);
        add(panel, "North");
        add(pane, "Center");
        add(bill, "South");

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            Conn c = new Conn();
            String month = cMonth.getSelectedItem();
            area.setText(String.format("\tReliance Power Limited\nElectricity Bill Generated for the Month of %s, 2026\n\n\n", month));
            ResultSet res = c.s.executeQuery(String.format("select * from customer where meter_no = '%s'", meterNo));

            if (res.next()) {
                area.append("\n     Customer Name: " + res.getString("name"));
                area.append("\n     Meter Number:       " + res.getString("meter_no"));
                area.append("\n     Address:               " + res.getString("address"));
                area.append("\n     City:                   " + res.getString("city"));
                area.append("\n     State:                  " + res.getString("state"));
                area.append("\n     Email:                  " + res.getString("email"));
                area.append("\n     Phone:                  " + res.getString("phone"));
                area.append("\n     ---------------------------------------------------------");
                area.append("\n");
            }

            res = c.s.executeQuery(String.format("select * from meter_info where meter_no = '%s'", meterNo));

            if (res.next()) {
                area.append("\n     Meter Location: " + res.getString("meter_location"));
                area.append("\n     Meter Type:         " + res.getString("meter_type"));
                area.append("\n     Phase Code:         " + res.getString("phase_code"));
                area.append("\n     Bill Type:          " + res.getString("bill_type"));
                area.append("\n     Days:               " + res.getString("days"));
                area.append("\n     ---------------------------------------------------------");
                area.append("\n");
            }

            res = c.s.executeQuery(String.format("select * from bill where meter_no = '%s' and month = '%s'", meterNo, month));

            if (res.next()) {
                area.append("\n     Current Month:      " + month);
                area.append("\n     Units Consumed:     " + res.getString("units"));
                area.append("\n     ---------------------------------------------------------");
                area.append("\n     Total Charges:          " + res.getString("totalbill"));
                area.append("\n");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void main(String[] args) {
        new GenerateBill("454021");
    }
}
