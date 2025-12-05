package Project;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Dashboard extends JFrame implements ActionListener {
    private JButton addBtn, updateBtn, deleteBtn, searchBtn, stockBtn, supplierBtn, salesBtn, billingBtn, logoutBtn;
    private DefaultTableModel model;
    private JTable table;

    public Dashboard() {
        super("Pharmacy Management System - Dashboard");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // TOP BUTTON PANEL
        JPanel top = new JPanel(new GridLayout(2, 4, 12, 12));
        top.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        addBtn = createTopButton("Add Medicine");
        updateBtn = createTopButton("Update Medicine");
        deleteBtn = createTopButton("Delete Medicine");
        searchBtn = createTopButton("Search Medicine");
        stockBtn = createTopButton("Stock In");
        supplierBtn = createTopButton("Supplier");
        salesBtn = createTopButton("Sales Report");
        billingBtn = createTopButton("Billing");

        top.add(addBtn);
        top.add(updateBtn);
        top.add(deleteBtn);
        top.add(searchBtn);
        top.add(stockBtn);
        top.add(supplierBtn);
        top.add(salesBtn);
        top.add(billingBtn);

        add(top, BorderLayout.NORTH);

        // TABLE MODEL
        String[] cols = {"ID", "Name", "Batch", "Company", "Drugs", "Qty", "Price", "Expiry"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        // CLEAN TABLE – NO RED TEXT
        table = new JTable(model) {

            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component c = super.prepareRenderer(renderer, row, col);

                // FORCE BLACK TEXT ALWAYS
                c.setForeground(Color.BLACK);
                c.setFont(c.getFont().deriveFont(Font.PLAIN));

                // STRIPED ROWS
                if (!isRowSelected(row)) {
                    c.setBackground(row % 2 == 0 ? new Color(245, 245, 245) : Color.WHITE);
                } else {
                    c.setBackground(new Color(184, 207, 229));
                }

                return c;
            }
        };

        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(220, 220, 220));

        // SCROLLBAR ALWAYS WORKS
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane, BorderLayout.CENTER);

        // BOTTOM LOGOUT BUTTON
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            dispose();
            new Login();
        });
        bottom.add(logoutBtn);
        add(bottom, BorderLayout.SOUTH);

        // BUTTON LISTENERS
        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);
        stockBtn.addActionListener(this);
        supplierBtn.addActionListener(this);
        salesBtn.addActionListener(this);
        billingBtn.addActionListener(this);

        refreshTable();
        checkExpiredMedicines();

        setVisible(true);
    }

    // MODERN BUTTON DESIGN
    private JButton createTopButton(String text) {
        JButton b = new JButton(text);
        b.setPreferredSize(new Dimension(0, 55));
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setBackground(new Color(70, 130, 180));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // LOAD TABLE DATA
    public void refreshTable() {
        model.setRowCount(0);

        try (Connection con = Conn.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM medicines ORDER BY id")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("batch"),
                        rs.getString("company"),
                        rs.getString("drugs"),
                        rs.getInt("qty"),
                        rs.getDouble("price"),
                        rs.getDate("expiry")
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    // ALERT FOR EXPIRED MEDICINES
    private void checkExpiredMedicines() {
        try (Connection con = Conn.connect();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT name FROM medicines WHERE expiry < CURDATE()")) {

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(
                        this,
                        "⚠ Some medicines are expired!\nCheck your stock.",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // BUTTON ACTION HANDLING
    @Override
    public void actionPerformed(ActionEvent e) {
        Object s = e.getSource();

        if (s == addBtn) {
            new AddMedicineDialog(this).setVisible(true);
            refreshTable();

        } else if (s == updateBtn) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row to update");
                return;
            }
            int id = (int) model.getValueAt(row, 0);
            new UpdateMedicineDialog(this, id).setVisible(true);
            refreshTable();

        } else if (s == deleteBtn) {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row to delete");
                return;
            }

            int id = (int) model.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try (Connection con = Conn.connect();
                     PreparedStatement ps = con.prepareStatement("DELETE FROM medicines WHERE id=?")) {

                    ps.setInt(1, id);
                    ps.executeUpdate();
                    refreshTable();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Delete Error: " + ex.getMessage());
                }
            }

        } else if (s == searchBtn) {
            new SearchDialog(this).setVisible(true);

        } else if (s == stockBtn) {
            new StockInDialog(this).setVisible(true);
            refreshTable();

        } else if (s == supplierBtn) {
            new SupplierDialog(this).setVisible(true);

        } else if (s == billingBtn) {
            new BillingDialog(this).setVisible(true);

        } else if (s == salesBtn) {
            try (Connection con = Conn.connect();
                 Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT COUNT(*) cnt FROM medicines")) {

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this,
                            "Total Medicines: " + rs.getInt("cnt"));
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        Conn.connect();
        SwingUtilities.invokeLater(Dashboard::new);
    }
}  