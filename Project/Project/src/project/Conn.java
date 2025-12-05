package Project;

import java.sql.*;

public class Conn {

    // Database connection info
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "pharmacydb";
    private static final String FULL_URL = URL + DB_NAME + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root"; // change if needed

    // Establish connection (auto create DB + tables)
    public static Connection connect() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 1: Create DB if not exists
            try (Connection temp = DriverManager.getConnection(
                    URL + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC", USER, PASS)) {
                temp.createStatement().executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            }

            // Step 2: Connect to the actual DB
            conn = DriverManager.getConnection(FULL_URL, USER, PASS);

            // Step 3: Auto create all tables
            createAllTables(conn);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Database connection error: " + e.getMessage());
        }
        return conn;
    }

    // Create all tables
    private static void createAllTables(Connection conn) throws SQLException {
        Statement s = conn.createStatement();

        // ✅ USERS table
        s.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "username VARCHAR(50) UNIQUE, " +
                "password VARCHAR(50))");

       

        // ✅ SUPPLIERS table
        s.executeUpdate("CREATE TABLE IF NOT EXISTS suppliers (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "contact VARCHAR(20))");

        // ✅ MEDICINES table (linked with supplier_id)
        s.executeUpdate("CREATE TABLE IF NOT EXISTS medicines (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "batch VARCHAR(50), " +
                "company VARCHAR(100), " +
                "drugs VARCHAR(50), " +
                "qty INT, " +
                "price DOUBLE, " +
                "expiry DATE, " +
                "supplier_id INT DEFAULT NULL, " +
                "FOREIGN KEY (supplier_id) REFERENCES suppliers(id) " +
                "ON DELETE SET NULL ON UPDATE CASCADE)");

        // ✅ PURCHASES (stock-in)
        s.executeUpdate("CREATE TABLE IF NOT EXISTS purchases (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "med_id INT, " +
                "qty INT, " +
                "price DOUBLE, " +
                "date DATE, " +
                "FOREIGN KEY (med_id) REFERENCES medicines(id) ON DELETE CASCADE)");

        // ✅ SALES / BILLING (connected to medicines)
        s.executeUpdate("CREATE TABLE IF NOT EXISTS sales (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "bill_no VARCHAR(20), " +
                "med_id INT, " +
                "qty INT, " +
                "price DOUBLE, " +
                "total DOUBLE, " +
                "date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (med_id) REFERENCES medicines(id) ON DELETE CASCADE)");

        s.close();
        System.out.println("✅ All tables are ready in database: " + DB_NAME);
    }
}
