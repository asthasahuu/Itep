package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class AddMedicineDialog extends JDialog {

    private JTextField idF, nameF, batchF, companyF, drugsF, qtyF, priceF, expiryF;
    private Dashboard parent;

    public AddMedicineDialog(Dashboard parent) {
        super(parent, "Add Medicine", true);
        this.parent = parent;

        setSize(450, 450);
        setLocationRelativeTo(parent);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        idF = new JTextField();
        nameF = new JTextField();
        batchF = new JTextField();
        companyF = new JTextField();
        drugsF = new JTextField();
        qtyF = new JTextField();
        priceF = new JTextField();
        expiryF = new JTextField("yyyy-mm-dd");

        JTextField[] fields = {idF, nameF, batchF, companyF, drugsF, qtyF, priceF, expiryF};
        Dimension size = new Dimension(200, 28);

        for (JTextField f : fields) f.setPreferredSize(size);

        String[] labels = {"ID", "Name", "Batch", "Company", "Drugs (mg)", "Qty", "Price", "Expiry (yyyy-mm-dd)"};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            add(new JLabel(labels[i] + ":"), gbc);

            gbc.gridx = 1;
            add(fields[i], gbc);
        }

        JButton save = new JButton("Save");
        save.addActionListener(e -> saveMedicine());

        gbc.gridx = 0;
        gbc.gridy = labels.length;
        gbc.gridwidth = 2;
        add(save, gbc);
    }


    // =============== SAVE BUTTON WITH VALIDATION YOU REQUESTED ==================
    private void saveMedicine() {
        try {

            String idTxt = idF.getText().trim();
            String name = nameF.getText().trim();
            String batch = batchF.getText().trim();
            String company = companyF.getText().trim();
            String drugs = drugsF.getText().trim();
            String qtyTxt = qtyF.getText().trim();
            String priceTxt = priceF.getText().trim();
            String expiry = expiryF.getText().trim();

            // ---------- EMPTY FIELD CHECK ----------
            if (name.isEmpty() || batch.isEmpty() || company.isEmpty() ||
                drugs.isEmpty() || qtyTxt.isEmpty() ||
                priceTxt.isEmpty() || expiry.isEmpty()) {

                JOptionPane.showMessageDialog(this, "All fields except ID are mandatory!");
                return;
            }

            // ---------- QUANTITY VALIDATION ----------
            int qty;
            try {
                qty = Integer.parseInt(qtyTxt);
                if (qty <= 0) {
                    JOptionPane.showMessageDialog(this, "Quantity must be greater than 0!");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantity must be a number!");
                return;
            }

            // ---------- PRICE VALIDATION ----------
            double price;
            try {
                price = Double.parseDouble(priceTxt);
                if (price <= 0) {
                    JOptionPane.showMessageDialog(this, "Price must be positive!");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Price must be numeric!");
                return;
            }

            // ---------- BATCH FORMAT VALIDATION ----------
            if (!batch.matches("[A-Za-z0-9]+")) {
                JOptionPane.showMessageDialog(this,
                        "Batch must be alphanumeric only (ex: B2X10)");
                return;
            }

            // ---------- DRUGS FORMAT VALIDATION ----------
            if (!drugs.matches("[0-9]+mg")) {
                JOptionPane.showMessageDialog(this,
                        "Drugs must be in correct format (ex: 30mg, 500mg)");
                return;
            }

            // ---------- EXPIRY DATE VALIDATION ----------
            LocalDate expDate;
            try {
                expDate = LocalDate.parse(expiry);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid expiry date! Use yyyy-mm-dd");
                return;
            }

            if (!expDate.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(this,
                        "Expiry date must be a FUTURE date!");
                return;
            }

            // ---------- DATABASE INSERT ----------
            try (Connection con = Conn.connect()) {

                // UNIQUE BATCH CHECK
                PreparedStatement batchCheck = con.prepareStatement(
                        "SELECT id FROM medicines WHERE batch=?");
                batchCheck.setString(1, batch);
                ResultSet brs = batchCheck.executeQuery();

                if (brs.next()) {
                    JOptionPane.showMessageDialog(this, "Batch number already exists!");
                    return;
                }

                // UNIQUE ID CHECK
                if (!idTxt.isEmpty()) {
                    PreparedStatement idCheck = con.prepareStatement(
                            "SELECT id FROM medicines WHERE id=?");
                    idCheck.setInt(1, Integer.parseInt(idTxt));
                    ResultSet irs = idCheck.executeQuery();
                    if (irs.next()) {
                        JOptionPane.showMessageDialog(this,
                                "ID already exists! Leave blank to auto-generate.");
                        return;
                    }
                }

                // INSERT QUERY
                PreparedStatement ps;
                if (idTxt.isEmpty()) {
                    ps = con.prepareStatement(
                            "INSERT INTO medicines (name,batch,company,drugs,qty,price,expiry) VALUES (?,?,?,?,?,?,?)");

                    ps.setString(1, name);
                    ps.setString(2, batch);
                    ps.setString(3, company);
                    ps.setString(4, drugs);
                    ps.setInt(5, qty);
                    ps.setDouble(6, price);
                    ps.setDate(7, java.sql.Date.valueOf(expiry));

                } else {
                    ps = con.prepareStatement(
                            "INSERT INTO medicines (id,name,batch,company,drugs,qty,price,expiry) VALUES (?,?,?,?,?,?,?,?)");

                    ps.setInt(1, Integer.parseInt(idTxt));
                    ps.setString(2, name);
                    ps.setString(3, batch);
                    ps.setString(4, company);
                    ps.setString(5, drugs);
                    ps.setInt(6, qty);
                    ps.setDouble(7, price);
                    ps.setDate(8, java.sql.Date.valueOf(expiry));
                }

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Medicine added successfully!");
                parent.refreshTable();
                dispose();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
