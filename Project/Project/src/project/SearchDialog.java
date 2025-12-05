package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SearchDialog extends JDialog {

    public SearchDialog(JFrame parent) {
        super(parent, "Search Medicine", true);
        setSize(420, 200);
        setLocationRelativeTo(parent);

        // Using GridBagLayout for better alignment
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Search by name:");
        JTextField nameF = new JTextField(20);

        JLabel batchLabel = new JLabel("Or by batch:");
        JTextField batchF = new JTextField(20);

        JButton searchBtn = new JButton("Search");

        // ----- FIXED ALIGNMENT BELOW -----

        // Name Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(nameLabel, gbc);

        // Name Field
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(nameF, gbc);

        // Batch Label
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(batchLabel, gbc);

        // Batch Field
        gbc.gridx = 1;
        gbc.gridy = 1;
        add(batchF, gbc);

        // Search Button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(searchBtn, gbc);

        // ----------------------------------

        // Search button action
        searchBtn.addActionListener(e -> {
            String name = nameF.getText().trim();
            String batch = batchF.getText().trim();

            if (name.isEmpty() && batch.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter Name or Batch to search.");
                return;
            }

            try (Connection con = Conn.connect()) {
                PreparedStatement ps;
                if (!name.isEmpty()) {
                    ps = con.prepareStatement("SELECT id, name, qty FROM medicines WHERE name LIKE ?");
                    ps.setString(1, "%" + name + "%");
                } else {
                    ps = con.prepareStatement("SELECT id, name, qty FROM medicines WHERE batch LIKE ?");
                    ps.setString(1, "%" + batch + "%");
                }

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this,
                            "Medicine Found!\nID: " + rs.getInt("id") +
                                    "\nName: " + rs.getString("name") +
                                    "\nQuantity: " + rs.getInt("qty"));
                } else {
                    JOptionPane.showMessageDialog(this, "Medicine not found in stock.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Search Error: " + ex.getMessage());
            }
        });
    }
}
