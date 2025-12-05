package Project;

import javax.swing.*;
import java.awt.*;
import java.awt.print.*;
import java.sql.*;

public class BillingDialog extends JDialog {
    private JTextArea area;

    public BillingDialog(JFrame parent){
        super(parent, "Billing - Preview", true);
        setSize(700, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        area = new JTextArea();
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        JButton genAll = new JButton("Generate Bill (All Medicines)");
        JButton printBtn = new JButton("Print");
        bottom.add(genAll);
        bottom.add(printBtn);
        add(bottom, BorderLayout.SOUTH);

        genAll.addActionListener(e -> generateAll());
        printBtn.addActionListener(e -> {
            try {
                boolean ok = area.print();
                if (ok)
                    JOptionPane.showMessageDialog(this, "Print job sent successfully!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Print error: " + ex.getMessage());
            }
        });
    }

    private void generateAll() {
        StringBuilder sb = new StringBuilder();
        sb.append("                 🏥 PHARMACY BILL 🏥\n\n");
        sb.append(String.format("%-5s %-20s %-20s %-6s %-8s %-10s\n",
                "ID", "MEDICINE", "SUPPLIER", "QTY", "PRICE", "TOTAL"));
        sb.append("--------------------------------------------------------------------------\n");

        double grandTotal = 0;

        try (Connection con = Conn.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT m.id, m.name, s.name AS supplier_name, m.qty, m.price " +
                     "FROM medicines m LEFT JOIN suppliers s ON m.supplier_id = s.id")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String medName = rs.getString("name");
                String suppName = rs.getString("supplier_name");
                if (suppName == null) suppName = "N/A";
                int qty = rs.getInt("qty");
                double price = rs.getDouble("price");
                double total = qty * price;

                sb.append(String.format("%-5d %-20s %-20s %-6d %-8.2f %-10.2f\n",
                        id, medName, suppName, qty, price, total));

                grandTotal += total;
            }

            sb.append("--------------------------------------------------------------------------\n");
            sb.append(String.format("%60s %-10.2f\n", "GRAND TOTAL:", grandTotal));
            sb.append("\nThank you for your purchase!\n");

            area.setText(sb.toString());

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating bill: " + ex.getMessage());
        }
    }
}
