package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class DepositDetails extends JFrame implements ActionListener {

    Choice meterNumber, cMonth;
    JTable table;
    JButton search, print;

    DepositDetails() {
        super("Deposit Details");

        setSize(700, 700);
        setLocation(400, 100);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblMeterNumber = new JLabel("Search By Meter Number");
        lblMeterNumber.setBounds(20, 20, 150, 20);
        add(lblMeterNumber);

        meterNumber = new Choice();
        meterNumber.setBounds(180, 20, 150, 20);
        add(meterNumber);

        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery("select * from customer");
            while (res.next()) {
                meterNumber.add(res.getString("meter_no"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblMonth = new JLabel("Search By Month");
        lblMonth.setBounds(400, 20, 100, 20);
        add(lblMonth);

        cMonth = new Choice();
        cMonth.setBounds(520, 20, 150, 20);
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

        table = new JTable();

        try {
            Conn c = new Conn();
            ResultSet res = c.s.executeQuery("select * from bill");
            table.setModel(DbUtils.resultSetToTableModel(res));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0,100,700,600);
        add(sp);

        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String query = String.format("Select * from bill where meter_no = '%s' and month = '%s'",
                    meterNumber.getSelectedItem(), cMonth.getSelectedItem());
            try {
                Conn c = new Conn();
                ResultSet res = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(res));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static void main(String[] args) {
        new DepositDetails();
    }


}
