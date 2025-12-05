package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class SupplierDialog extends JDialog {

    public SupplierDialog(JFrame parent) {
        super(parent, "Add Supplier", true);
        setSize(520, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        // ---------- TOP PANEL (Aligned using GridBagLayout) ----------
        JPanel top = new JPanel(new GridBagLayout());
        top.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLbl = new JLabel("Supplier Name:");
        JLabel contactLbl = new JLabel("Contact:");

        JTextField nameField = new JTextField(20);
        JTextField contactField = new JTextField(20);

        gbc.gridx = 0;
        gbc.gridy = 0;
        top.add(nameLbl, gbc);

        gbc.gridx = 1;
        top.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        top.add(contactLbl, gbc);

        gbc.gridx = 1;
        top.add(contactField, gbc);

        add(top, BorderLayout.NORTH);

        // ---------- CENTER PANEL (Medicines List) ----------
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        ArrayList<JCheckBox> medBoxes = new ArrayList<>();

        JPanel medPanel = new JPanel();
        medPanel.setLayout(new BoxLayout(medPanel, BoxLayout.Y_AXIS));
        medPanel.setBorder(BorderFactory.createTitledBorder("Select Medicines for this Supplier"));

        try (Connection con = Conn.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name FROM medicines")) {

            while (rs.next()) {
                JCheckBox cb = new JCheckBox(rs.getInt("id") + " - " + rs.getString("name"));
                cb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                cb.setAlignmentX(Component.LEFT_ALIGNMENT);
                medBoxes.add(cb);
                medPanel.add(cb);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading medicines: " + ex.getMessage());
        }

        JScrollPane scroll = new JScrollPane(medPanel);
        scroll.setPreferredSize(new Dimension(450, 220));
        add(scroll, BorderLayout.CENTER);

        // ---------- SAVE BUTTON (Centered) ----------
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));

        JButton saveBtn = new JButton("Save Supplier");
        saveBtn.setPreferredSize(new Dimension(150, 35));
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        bottom.add(saveBtn);
        add(bottom, BorderLayout.SOUTH);

        // ---------- SAVE ACTION ----------
        saveBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String contact = contactField.getText().trim();

            if (name.isEmpty() || contact.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all details!");
                return;
            }

            try (Connection con = Conn.connect()) {

                // Insert supplier
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO suppliers (name, contact) VALUES (?, ?)",
                        Statement.RETURN_GENERATED_KEYS
                );

                ps.setString(1, name);
                ps.setString(2, contact);
                ps.executeUpdate();

                ResultSet keys = ps.getGeneratedKeys();
                int supplierId = 0;
                if (keys.next()) supplierId = keys.getInt(1);

                // Link medicines
                for (JCheckBox cb : medBoxes) {
                    if (cb.isSelected()) {
                        int medId = Integer.parseInt(cb.getText().split(" - ")[0]);

                        PreparedStatement upd = con.prepareStatement(
                                "UPDATE medicines SET supplier_id=? WHERE id=?");
                        upd.setInt(1, supplierId);
                        upd.setInt(2, medId);
                        upd.executeUpdate();
                    }
                }

                JOptionPane.showMessageDialog(this, "Supplier saved successfully!");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        });
    }
}
