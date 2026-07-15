package electricityBillingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public class BillDetails extends JFrame implements ActionListener {

    String meterNo;

    BillDetails (String meterNo) {
        this.meterNo = meterNo;
        setSize(700, 650);
        setLocation(400, 150);

        getContentPane().setBackground(Color.WHITE);

        JTable table = new JTable();

        try {
            Conn c = new Conn();
            String query = String.format("select * from bill where meter_no = '%s'", meterNo);
            ResultSet res = c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(res));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(0, 0, 700, 650);
        add(sp);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

    }

    static void main(String[] args) {
        new BillDetails("454021");
    }
}
