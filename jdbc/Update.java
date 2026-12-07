import java.sql.*;

public class Update {
    // Function to update a record in table 'v' by ID
    public static void updateById(int id, String name, String email) {
        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Database Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vikram", "root", "root");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. SQL to update record with matching ID
            String sql = "UPDATE v SET name = '" + name + "', email = '" + email + "' WHERE id = " + id;

            // 5. Execute Update
            int rows = stmt.executeUpdate(sql);

            // 6. Print result
            System.out.println("Updated " + rows + " row(s).");

            // 7. Close Connection
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}