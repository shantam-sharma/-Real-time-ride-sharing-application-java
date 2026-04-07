package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            // MySQL Driver load
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database connect
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rideshare",
                "root",
                "shantam"   // ⚠️ yahan apna MySQL password daalna
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
