import java.sql.*;

public class Insert {
    // Function to insert a new record into table 'v'
    public static void insertRecord(int id, String name, String email) {
        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Database Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vikram", "root", "root");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. SQL to insert record with given values
            String sql = "INSERT INTO v (id, name, email) VALUES (" + id + ", '" + name + "', '" + email + "')";

            // 5. Execute Update
            int rows = stmt.executeUpdate(sql);

            // 6. Print result
            System.out.println("Inserted " + rows + " row(s).");

            // 7. Close Connection
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}