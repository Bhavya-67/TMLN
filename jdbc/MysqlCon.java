
import java.sql.*;

class MysqlCon {

    public static void main(String args[]) {

        try {
            // 1. Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish Database Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vikram",
                    "root",
                    "root"
            );

            System.out.println("\n\t Database Connected Successfully!");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Execute SQL Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM v");

            // 5. Fetch Records
            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + "  "
                        + rs.getString(2) + "  "
                        + rs.getString(3)
                );
            }

            // 6. Close Connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}



