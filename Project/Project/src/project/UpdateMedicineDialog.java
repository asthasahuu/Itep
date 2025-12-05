package Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class UpdateMedicineDialog extends JDialog {
    private JTextField nameF, priceF;
    private int medId;
    private Dashboard parent;

    public UpdateMedicineDialog(Dashboard parent, int medId){
        super(parent, "Update Medicine", true);
        this.parent = parent;
        this.medId = medId;
        setSize(360,180);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3,2,8,8));

        add(new JLabel("Name:"));
        nameF = new JTextField(); add(nameF);
        add(new JLabel("Price:"));
        priceF = new JTextField(); add(priceF);

        // load data
        try(Connection con = Conn.connect();
            PreparedStatement ps = con.prepareStatement("SELECT name, price FROM medicines WHERE id=?")) {
            ps.setInt(1, medId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                nameF.setText(rs.getString(1));
                priceF.setText(String.valueOf(rs.getDouble(2)));
            }
        } catch(Exception ex){ ex.printStackTrace(); }

        JButton save = new JButton("Save");
        save.addActionListener(e -> {
            try(Connection con = Conn.connect();
                PreparedStatement ps = con.prepareStatement("UPDATE medicines SET name=?, price=? WHERE id=?")) {
                ps.setString(1, nameF.getText().trim());
                ps.setDouble(2, Double.parseDouble(priceF.getText().trim()));
                ps.setInt(3, medId);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this,"Updated");
                parent.refreshTable();
                dispose();
            } catch(Exception ex){ ex.printStackTrace(); JOptionPane.showMessageDialog(this,"Update error: "+ex.getMessage()); }
        });

        add(new JLabel()); add(save);
    }
}
