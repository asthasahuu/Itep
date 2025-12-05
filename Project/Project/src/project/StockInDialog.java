package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.LinkedHashMap;

public class StockInDialog extends JDialog {

    public StockInDialog(JFrame parent) {
        super(parent, "Stock In (Purchase)", true);
        setSize(450, 350);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --------- MEDICINE DROPDOWN ---------
        JComboBox<String> medDropdown = new JComboBox<>();
        JTextField medName = new JTextField(20);
        JTextField company = new JTextField(20);

        medName.setEditable(false);
        company.setEditable(false);

        // Store ID → Name mapping
        LinkedHashMap<String, Integer> medMap = new LinkedHashMap<>();

        try (Connection con = Conn.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name FROM medicines")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                medDropdown.addItem(id + " - " + name);
                medMap.put(id + " - " + name, id);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading medicines: " + ex.getMessage());
        }

        // Fields
        JTextField qty = new JTextField(20);
        JTextField price = new JTextField(20);
        JTextField date = new JTextField(LocalDate.now().toString(), 20);

        // --------- AUTO-FILL When Medicine Selected ----------
        medDropdown.addActionListener(e -> {
            try (Connection con = Conn.connect()) {
                String selected = (String) medDropdown.getSelectedItem();
                if (selected == null) return;

                int id = medMap.get(selected);

                PreparedStatement ps = con.prepareStatement(
                        "SELECT name, company FROM medicines WHERE id=?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    medName.setText(rs.getString("name"));
                    company.setText(rs.getString("company"));
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // --------- ADD COMPONENTS ----------
        String[] labels = {"Select Medicine:", "Name:", "Company:", "Qty to Add:", "Purchase Price:", "Date (yyyy-mm-dd):"};
        JComponent[] components = {medDropdown, medName, company, qty, price, date};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            add(new JLabel(labels[i]), gbc);

            gbc.gridx = 1;
            add(components[i], gbc);
        }

        // --------- SAVE BUTTON ----------
        JButton addBtn = new JButton("Add Stock");
        gbc.gridx = 0;
        gbc.gridy = labels.length;
        gbc.gridwidth = 2;
        add(addBtn, gbc);

        // ========== BUTTON ACTION ==========
        addBtn.addActionListener(e -> {
            try (Connection con = Conn.connect()) {

                // GET ID FROM DROPDOWN
                String selected = (String) medDropdown.getSelectedItem();
                int medId = medMap.get(selected);

                // VALIDATE VALUES
                int q = Integer.parseInt(qty.getText().trim());
                if (q <= 0) {
                    JOptionPane.showMessageDialog(this, "Quantity must be greater than 0!");
                    return;
                }

                double p = Double.parseDouble(price.getText().trim());
                if (p <= 0) {
                    JOptionPane.showMessageDialog(this, "Price must be positive!");
                    return;
                }

                Date d = Date.valueOf(date.getText().trim());

                // Insert purchase entry
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO purchases (med_id,qty,price,date) VALUES(?,?,?,?)");
                ps.setInt(1, medId);
                ps.setInt(2, q);
                ps.setDouble(3, p);
                ps.setDate(4, d);
                ps.executeUpdate();

                // Update main stock table
                PreparedStatement up = con.prepareStatement(
                        "UPDATE medicines SET qty = qty + ?, price = ? WHERE id = ?");
                up.setInt(1, q);
                up.setDouble(2, p);
                up.setInt(3, medId);

                up.executeUpdate();

                JOptionPane.showMessageDialog(this, "Stock updated successfully!");

                if (parent instanceof Dashboard)
                    ((Dashboard) parent).refreshTable();

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
